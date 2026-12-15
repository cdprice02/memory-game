# memory-game

A card-matching (memory) game in Java using LWJGL and Slick-Util, written in
March 2018 for a programming contest (PDC). Players flip tiles to find matching
pairs; there is a single-player mode and a computer opponent (`AI.java`).

History: the four snapshot commits are saved states of the project from
2018-03-26 to 2018-03-28, dated from file modification times. The `art/` folder
holds the GIMP sources for the tiles and buttons.

Build: the LWJGL 2 and Slick-Util jars are not included. Add them to the
classpath and run `data.Main`.

Images: the picture-card sets (`animals_N`, `food_N`, `sports_N`, `m_N`, and the
`Cover*` / `sportscover` images) were taken from the internet and are not
included. The game loads them from `res/`, so supply your own images with those
names to run the card modes. The solid-colour `tile_N` images, buttons and menu
backgrounds are original work.

Licence: MIT, for the code and original art.
