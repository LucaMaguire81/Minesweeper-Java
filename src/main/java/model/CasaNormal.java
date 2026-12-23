package model;

public class CasaNormal extends Casa {

        private int numMinas = 0;

        public CasaNormal(int x, int y) {
            super(x, y);
        }

        public int getNumMinas() {
            return numMinas;
        }

        public void setNumMinas(int numMinas) {
            this.numMinas = numMinas;
        }




}
