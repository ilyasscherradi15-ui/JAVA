public class Etudiant {
    private int CNE;
    private String nom, prenom,adrs;
    private double moy;
    private static int NbTotalEtudiant=0;
    public Etudiant(String prenom, String nom, int CNE, String adrs, double moy) {
        this.prenom = prenom;
        this.nom = nom;
        this.CNE = CNE;
        this.adrs = adrs;
        this.moy = moy;
        NbTotalEtudiant++;
    }


    public Etudiant() {
        this.CNE=0;
        this.nom = "";
        this.prenom = "";
        this.moy = 0.0;
        this.adrs = "";
        NbTotalEtudiant++;
    }
    public Etudiant(Etudiant e){
        this(e.prenom,e.nom,e.CNE,e.adrs,e.moy);
        NbTotalEtudiant++;
    }
    //Accesseurs(getters)

    public int getCNE() {
        return CNE;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNom() {
        return nom;
    }

    public String getAdrs() {
        return adrs;
    }

    public double getMoy() {
        return moy;
    }
    //Mutateurs (setters)


    public void setCNE(int CNE) {
        this.CNE = CNE;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setAdrs(String adrs) {
        this.adrs = adrs;
    }

    public void setMoy(double moy) {
        this.moy = moy;
    }

    @Override
    public String toString() {
        return "Etudiant{" +
                "CNE=" + CNE +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", adrs='" + adrs + '\'' +
                ", moy=" + moy +
                '}';
    }

    public void afficher() {
        System.out.println("CNE: " + CNE);
        System.out.println("Nom: " + nom);
        System.out.println("Prénom: " + prenom);
        System.out.println("Moyenne: " + moy);
        System.out.println("Adresse: " + adrs);
        System.out.println("------------------------");
    }
    public static int NbrTotalEtudiant(){
        return NbTotalEtudiant;
    }



}
