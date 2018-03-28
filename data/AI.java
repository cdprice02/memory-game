package data;

import static helpers.Clock.delta;

import java.util.Random;

public class AI extends Player {
	private Board board;
	private Tile[] pickedTiles;
	private int[][] matches;
	public boolean active, first, matchTimeStart, wasMatch, correct;
	private String difficultyString, name;
	public float timeSinceAttemptedMatch;
	private int difficulty, ID, currentPair;

	public AI(Board board, String name, int ID, String difficulty) {
		super(board, name, ID);

		this.board = board;
		this.name = name;
		this.ID = ID;
		pickedTiles = new Tile[2];
		active = false;
		first = true;
		currentPair = 0;
		timeSinceAttemptedMatch = 0;
		correct = true;

		matches = new int[18][2];
		setUpMatches();

		difficultyString = difficulty;

		if (difficultyString.equals("e")) {
			this.difficulty = 20;
		} else if (difficultyString.equals("m")) {
			this.difficulty = 40;
		} else if (difficultyString.equals("h")) {
			this.difficulty = 60;
		} else if (difficultyString.equals("g")) {
			this.difficulty = 100;
		}
	}

	// finds every match on the board
	private void setUpMatches() {
		int count = 1;

		while (count <= 18) {
			int firstMatch = 0, secondMatch = 0;

			for (int i = 0; i < this.board.getBoard().length; i++) {
				for (int j = 0; j < this.board.getBoard()[0].length; j++) {
					if (board.getTile(i, j).getID() == count) {
						if (firstMatch == 0) {
							firstMatch = i * board.getBoard()[0].length + j;
						} else {
							secondMatch = i * board.getBoard()[0].length + j;
						}
					}
				}
			}

			matches[count - 1][0] = firstMatch;
			matches[count - 1][1] = secondMatch;

			count++;
		}
	}

	public void update() {
		// continues match time
		if (matchTimeStart) {
			timeSinceAttemptedMatch += delta();
		}

		// if the match time has finished, flip the tiles and change players if there
		// was not a match
		if (timeSinceAttemptedMatch >= 2) {
			if (!wasMatch) {
				pickedTiles[0].flip();
				pickedTiles[1].flip();

				first = true;

				Game.changeActivePlayer();
			}

			endAttemptedMatchTime();
		}

		if (first) {
			correct = true;
		}

		if (!matchTimeStart && active) {
			first = false;
			boolean moreTiles = true;

			if (correct && moreTiles) {
				takeTurn();

				moreTiles = checkForTiles();
			}

			startAttemptedMatchTime();
		}
	}

	// picks tiles and checks if they are correct
	public void takeTurn() {
		pickedTiles = pickTiles();

		System.out.println(pickedTiles[0].getID());
		System.out.println(pickedTiles[1].getID());

		correct = checkInput(pickedTiles[0], pickedTiles[1]);

		if (wasMatch) {
			Game.adjustAvailableMatches(pickedTiles[0].getID());

			score(1);
		} else {
			pickedTiles[0].flip();
			pickedTiles[1].flip();

			Game.flippedTiles.remove(Game.flippedTiles.size() - 1);
			Game.flippedTiles.remove(Game.flippedTiles.size() - 1);
		}
	}

	// finds if the tiles should be picked based on difficulty
	public Tile[] pickTiles() {
		Tile[] pickedTiles = new Tile[2];
		Random rand = new Random();

		if (rand.nextInt(101) <= difficulty && currentPair < 17) {
			pickedTiles[0] = determineTile(matches[currentPair][0]);
			pickedTiles[1] = determineTile(matches[currentPair][1]);

			Game.adjustAvailableMatches(currentPair);

			adjustCurrentPair();

			Game.flippedTiles.add(pickedTiles[0].getTileNum());
			Game.flippedTiles.add(pickedTiles[1].getTileNum());

			pickedTiles[0].flip();
			pickedTiles[1].flip();
		} else if (currentPair == 17) {
			pickedTiles[0] = determineTile(matches[currentPair][0]);
			pickedTiles[1] = determineTile(matches[currentPair][1]);

			Game.adjustAvailableMatches(currentPair);

			adjustCurrentPair();

			Game.flippedTiles.add(pickedTiles[0].getTileNum());
			Game.flippedTiles.add(pickedTiles[1].getTileNum());

			pickedTiles[0].flip();
			pickedTiles[1].flip();
		} else {
			int[] guess = new int[2];
			int guessNum = 0;
			boolean goodGuess = false;

			while (!goodGuess) {
				guessNum = rand.nextInt(Game.availableMatches.size());

				guess[0] = matches[Game.availableMatches.get(guessNum) - 1][rand.nextInt(2)];

				if (Game.flippedTiles.size() != 0) {
					for (int i = 0; i < Game.flippedTiles.size(); i++) {
						if (guess[0] != Game.flippedTiles.get(i)) {
							goodGuess = true;
						} else {
							goodGuess = false;
						}
					}
				} else {
					goodGuess = true;
				}
			}

			goodGuess = false;

			while (!goodGuess) {
				guessNum = rand.nextInt(Game.availableMatches.size());

				guess[1] = matches[Game.availableMatches.get(guessNum) - 1][rand.nextInt(2)];

				if (Game.flippedTiles.size() != 0) {
					for (int i = 0; i < Game.flippedTiles.size(); i++) {
						if (guess[1] != Game.flippedTiles.get(i)
								&& determineTile(guess[1]).getID() != determineTile(guess[0]).getID()) {
							goodGuess = true;
						} else {
							goodGuess = false;
						}
					}
				} else {
					goodGuess = true;
				}
			}

			int[] tile1 = Game.undetermineTileNum(guess[0]);
			int[] tile2 = Game.undetermineTileNum(guess[1]);

			pickedTiles[0] = board.getTile(tile1[0], tile1[1]);
			pickedTiles[1] = board.getTile(tile2[0], tile2[1]);

			Game.flippedTiles.add(guess[0]);
			Game.flippedTiles.add(guess[1]);
		}

		return pickedTiles;
	}

	// determines the next tile based on matches
	private Tile determineTile(int tileNum) {
		return board.getTile(tileNum / 6, tileNum % 6);
	}

	// finds if there are any tiles left on the board
	private boolean checkForTiles() {
		boolean answer = false;

		for (Tile[] tiles : board.getBoard()) {
			for (Tile t : tiles) {
				if (!t.isFlipped()) {
					answer = true;
				}
			}
		}

		return answer;
	}

	// checks if two tiles match
	private boolean checkForMatch(Tile tile1, Tile tile2) {
		if (board.isMatch(tile1, tile2)) {
			wasMatch = true;
		} else {
			wasMatch = false;

			System.out.println("Not a match");
		}

		return wasMatch;
	}

	// checks the input of tiles
	public boolean checkInput(Tile firstTile, Tile secondTile) {
		boolean isMatch = checkForMatch(firstTile, secondTile);

		if (!isMatch) {
			firstTile.setClickable(true);
			secondTile.setClickable(true);
		}

		return isMatch;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	private void startAttemptedMatchTime() {
		matchTimeStart = true;
	}

	public void endAttemptedMatchTime() {
		matchTimeStart = false;
		timeSinceAttemptedMatch = 0;
	}

	private void adjustCurrentPair()
	{
		boolean end = false;

		currentPair++;
		
		while(!end)
		{
			for(int i = 0; i < Game.availableMatches.size(); i++)
			{
				if(currentPair < 18 && currentPair == Game.availableMatches.get(i))
				{
					end = true;
					break;
				}
				else
				{
					end = false;
				}
			}
			
			currentPair++;
		}
	}

	public void reset() {
		super.reset();

		currentPair = 0;
	}
}
