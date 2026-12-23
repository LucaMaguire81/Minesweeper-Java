package model;

public class Mina extends Casa {
    private int bomber = 10;
    public Mina(int x, int y) {
        super(x, y);
    }

    public int getBomber() {
        return bomber;
    }
    public void setBomber(int bomber) {
        this.bomber = bomber;
    }


}
