package model;

import java.util.Random;

public class Board {
    private final Casa[][] board = new Casa[10][10];
    private boolean minesPlaced = false;

    public Board() {
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                board[x][y] = new CasaNormal(x, y);
            }
        }
    }
    public void placeMines(int avoidX, int avoidY) {
        if (minesPlaced) return; // ensure only once
        minesPlaced = true;

        Random rand = new Random();
        int mines = 15;

        while (mines > 0) {
            int x = rand.nextInt(10);
            int y = rand.nextInt(10);

            // skip first click and its neighbors
            if (Math.abs(x - avoidX) <= 1 && Math.abs(y - avoidY) <= 1) continue;

            if (!(board[x][y] instanceof Mina)) {
                board[x][y] = new Mina(x, y);
                mines--;

                // update numbers around
                for (int i = -1; i <= 1; i++) {
                    for (int j = -1; j <= 1; j++) {
                        int nx = x + i;
                        int ny = y + j;
                        if (nx >= 0 && nx < 10 && ny >= 0 && ny < 10) {
                            if (board[nx][ny] instanceof CasaNormal normal) {
                                normal.setNumMinas(normal.getNumMinas() + 1);
                            }
                        }
                    }
                }
            }
        }
    }

    public Casa getCasa(int x, int y) {
        return board[x][y];


    }


    public void nullRecursion(CasaNormal c, int x, int y) {
        if(c.getNumMinas() == 0 && c.isDig()==true){


            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {

                    if (i == 0 && j == 0) continue;

                    int nx = x + i;
                    int ny = y + j;

                    if (nx >= 0 && nx < 10 && ny >= 0 && ny < 10) {
                        CasaNormal n = (CasaNormal) board[nx][ny];


                        if (!n.isDig()) {
                            n.setDig(true);


                            if (n.getNumMinas() == 0) {
                                nullRecursion(n, nx, ny);
                            }
                        }
                    }
                }
            }

        }}}
