package model;

public class Casa {
    private int x;
    private int y;
    private boolean flag = false;
    private boolean dig = false;

    public Casa(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }

    public boolean isFlag() {
        return flag;
    }
    public void setFlag(boolean flag) {
        this.flag = flag;
    }

    public boolean isDig() {
        return dig;
    }
    public void setDig(boolean dig) {
        this.dig = dig;
    }

}
