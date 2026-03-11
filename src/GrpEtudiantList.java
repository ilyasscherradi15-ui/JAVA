import java.util.ArrayList;
import java.util.List ;
public class GrpEtudiantList {
    private String nomgrp,niveau;
    private List<Etudiant> listeEtudiants;
    private int nbreEtudiant;
    private static int nbreTotgrp;

    public GrpEtudiantList(String nomgrp, String niveau) {
        this.nomgrp = nomgrp;
        this.niveau = niveau;
        this.listeEtudiants = new ArrayList<Etudiant>();
    }
    public void ajoutEtudiant(Etudiant e)
    {
        listeEtudiants.add(e);
        nbreEtudiant++;
        nbreTotgrp++;
        System.out.println("l'etudiant est ajouté avec succes ds le grp"+nomgrp);
    }
    public void afficherEtudiants() {
        System.out.println("Grp:" + nomgrp + "(niveau:" + niveau + ")==");
        if (listeEtudiants.isEmpty()) {
            System.out.println("Aucun etudiant ds ce grp.");
        } else {
            for (Etudiant e :listeEtudiants) {
                System.out.println(e);
            }

        }

    }
   public void afficherEtdAdmis()
   {
       System.out.println("Les étudiants admis!");
       boolean found = false;
      for(Etudiant etudiant:listeEtudiants)
      {
          if(etudiant.getMoy()>=10)
          {
              System.out.println(etudiant);
              found = true;
          }

      }
      if(!found)
      {
          System.out.println("Aucun etudiant a la moyenne");
      }

   }

    public static int getNbreTotgrp() {
        return nbreTotgrp;
    }

    public int getNbreEtudiant() {
        return nbreEtudiant;
    }
}
