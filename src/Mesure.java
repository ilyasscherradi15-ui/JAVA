import java.util.Scanner;


public class Mesure {
    private double mesure;
    private static int nbMesure = 0;
    private static double TotalMesure = 0;
    public Mesure(double mesure) {
        if (mesure > 100 || mesure < -100) {
            System.out.println("mesure hors intervalle");
        } else {
            this.mesure = mesure;
            TotalMesure = TotalMesure + mesure;
            nbMesure++;
        }
    }
    public void afficherMoyenne(){
        if (nbMesure == 0)
        {
            System.out.println("zéro mesures''");
        }
        else {
            System.out.println("Moyenne: " + TotalMesure/nbMesure);
        }
    }

    public double getMesure() {
        return mesure;
    }
}