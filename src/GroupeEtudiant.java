import java.util.Arrays;

public class GroupeEtudiant {
    private String nomGrp, niveau;
    private Etudiant[] tableEtudiant;
    private int nbreEtudiants;
    private static int nbreTotgrp = 0;

    public GroupeEtudiant(String nomGrp, String niveau, int n) {
        this.nomGrp = nomGrp;
        this.niveau = niveau;
        this.tableEtudiant = new Etudiant[n];
        this.nbreEtudiants = 0;
    }

    //fct ajouter un étudaint au groupe
    public void ajouterEtudiant(Etudiant etudiant) {
        if (nbreEtudiants < tableEtudiant.length) {
            tableEtudiant[nbreEtudiants] = etudiant;
            nbreEtudiants++;
            nbreTotgrp++;
            System.out.println("etudiant ajouté avec succés au grp" + nomGrp);
        } else {
            System.out.println("Impossible d'ajouter l'étudiant : grp plen!");
        }

    }

    @Override
    public String toString() {
        return "GroupeEtudiant{" +
                "tableEtudiant=" + Arrays.toString(tableEtudiant) +
                '}';
    }

    public void afficherTousEtudiants() {
        System.out.println("Grp:" + nomGrp + "(niveau:" + niveau + ")==");
        if (nbreEtudiants == 0) {
            System.out.println("Aucun etudiant ds ce grp.");
        } else {
            for (int i = 0; i < nbreEtudiants; i++) {
                System.out.println("Etudiant" + (i + 1) + ":");
                     tableEtudiant[i].afficher();
            }

        }

    }

    public void afficherEtdAdmis() {
        System.out.println("=== Étudiants admis (moyenne >= 10) du groupe " + nomGrp + " ==");
        boolean found = false;
        for (int i = 0; i < nbreEtudiants; i++) {
            if(tableEtudiant[i].getMoy()>=10){
                tableEtudiant[i].afficher();
                found=true;
            }
        }
        if(!found){
            System.out.println("Aucun etudiant admis dn ce grp");
        }
    }

    public int getNbreEtudiants() {
        return nbreEtudiants;
    }

    public static int getNbreTotgrp() {
        return nbreTotgrp;
    }

    public String getNomGrp() {
        return nomGrp;
    }

    public String getNiveau() {
        return niveau;
    }
}
