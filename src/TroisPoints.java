public class TroisPoints {
    private Point premier;
    private Point deuxieme;
    private Point troisieme;

    public Point getPremier() {
        return premier;
    }

    public Point getDeuxieme() {
        return deuxieme;
    }

    public Point getTroisieme() {
        return troisieme;
    }

    public void setPremier(Point premier) {
        this.premier = premier;
    }

    public void setDeuxieme(Point deuxieme) {
        this.deuxieme = deuxieme;
    }

    public void setTroisieme(Point troisieme) {
        this.troisieme = troisieme;
    }

    public TroisPoints(Point premier, Point deuxieme, Point troisieme) {
        this.premier = premier;
        this.deuxieme = deuxieme;
        this.troisieme = troisieme;
    }
    public boolean sontAlignes(){
        if(premier.calculerDistance(deuxieme)== deuxieme.calculerDistance(troisieme)+ premier.calculerDistance(troisieme)
        && premier.calculerDistance(troisieme)== premier.calculerDistance(deuxieme)+ deuxieme.calculerDistance(troisieme)
        && deuxieme.calculerDistance(troisieme)== premier.calculerDistance(troisieme)+ premier.calculerDistance(deuxieme))
        {
            return true;
        }
      return false;
    }
    public boolean estIsocele()
    {
        if(premier.calculerDistance(deuxieme)==premier.calculerDistance(troisieme)
        && premier.calculerDistance(deuxieme)==deuxieme.calculerDistance(troisieme)
        && deuxieme.calculerDistance(troisieme)==premier.calculerDistance(troisieme)){
            return  true;
        }
        return false;
    }
}
