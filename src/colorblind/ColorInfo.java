package colorblind;

public class ColorInfo {
    private int r1, g1, b1;
    private int r2, g2, b2;
    private double difference;

    public ColorInfo(int r1, int g1, int b1, int r2, int g2, int b2, double diff) {
        this.r1 = r1; this.g1 = g1; this.b1 = b1;
        this.r2 = r2; this.g2 = g2; this.b2 = b2;
        this.difference = diff;
    }

    public int getR1() { return r1; }
    public int getG1() { return g1; }
    public int getB1() { return b1; }
    public int getR2() { return r2; }
    public int getG2() { return g2; }
    public int getB2() { return b2; }
}