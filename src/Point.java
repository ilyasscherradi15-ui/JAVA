public class Point {
    private double abs;
    private double ord;

    public double getAbs() {
        return abs;
    }

    public double getOrd() {
        return ord;
    }

    public void setAbs(double abs) {
        this.abs = abs;
    }

    public void setOrd(double ord) {
        this.ord = ord;
    }

    @Override
    public String toString() {
        return "Point{" +
                "abs=" + abs +
                ", ord=" + ord +
                '}';
    }

    public Point(double abs, double ord) {
        this.abs = abs;
        this.ord = ord;
    }
    public double calculerDistance(Point p) {
        double diffAbs = this.abs - p.getAbs();
        double diffOrd = this.ord - p.getOrd();
        double distance = Math.sqrt(Math.pow(diffAbs, 2) + Math.pow(diffOrd, 2));
        return distance;
    }
    public Point calculerMilieu(Point p) {
        double milieuAbs = (this.abs + p.getAbs()) / 2;
        double milieuOrd = (this.ord + p.getOrd()) / 2;
        return new Point(milieuAbs, milieuOrd);
    }
}

