//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    System.out.println("=== TEST DE LA CLASSE ETUDIANT ET GROUPEETUDIANT ===\n");

    // Création de quelques étudiants avec différents constructeurs
    System.out.println("--- Création des étudiants ---");
    Etudiant e1 = new Etudiant("Ahmed", "Benali", 12345, "Casablanca", 8.5);
    Etudiant e2 = new Etudiant("Fatima", "Alaoui", 1985, "Rabat", 10.75);
    Etudiant e3 = new Etudiant("Mohamed", "Idrissi", 20053, "Tanger", 15.9);
    Etudiant e4 = new Etudiant(); // Constructeur par défaut
    e4.setCNE(12348);
    e4.setNom("El Amrani");
    e4.setPrenom("Sara");
    e4.setMoy(17.0);
    e4.setAdrs("Marrakech");

    Etudiant e5 = new Etudiant(e1); // Constructeur par recopie (copie de e1)

    // Affichage des étudiants créés
    System.out.println("\n--- Affichage des étudiants ---");
    System.out.println(e1);
     e2.afficher();
     e3.afficher();
     e4.afficher();
     e5.afficher();

    // Affichage du nombre total d'instances Etudiant
    System.out.println("Nombre total d'instances Etudiant: " + Etudiant.NbrTotalEtudiant());

    // Création de groupes
    System.out.println("\n--- Création des groupes ---");
    GroupeEtudiant groupe1 = new GroupeEtudiant("Groupe A", "GI1", 10);
    GroupeEtudiant groupe2 = new GroupeEtudiant("Groupe B", "GI1", 10);

    // Ajout des étudiants aux groupes
    System.out.println("\n--- Ajout des étudiants au Groupe A ---");
    groupe1.ajouterEtudiant(e1);
    groupe1.ajouterEtudiant(e2);
    groupe1.ajouterEtudiant(e3);

    System.out.println("\n--- Ajout des étudiants au Groupe B ---");
    groupe2.ajouterEtudiant(e4);
    groupe2.ajouterEtudiant(e5);

    // Affichage des étudiants par groupe
    System.out.println("\n--- Affichage de tous les étudiants du Groupe A ---");
    groupe1.afficherTousEtudiants();

    System.out.println("\n--- Affichage de tous les étudiants du Groupe B ---");
    groupe2.afficherTousEtudiants();

    // Affichage des étudiants admis (moyenne >= 10)
    System.out.println("\n--- Étudiants admis dans le Groupe A ---");
    groupe1.afficherEtdAdmis();

    System.out.println("\n--- Étudiants admis dans le Groupe B ---");
    groupe2.afficherEtdAdmis();

    // Calcul du nombre d'étudiants par groupe
    System.out.println("\n--- Nombre d'étudiants par groupe ---");
    System.out.println("Groupe A: " + groupe1.getNbreEtudiants() + " étudiants");
    System.out.println("Groupe B: " + groupe2.getNbreEtudiants() + " étudiants");

    // Calcul du nombre total d'étudiants (tous groupes confondus)
    System.out.println("\n--- Nombre total d'étudiants (tous groupes) ---");
    System.out.println("Total: " + GroupeEtudiant.getNbreTotgrp() + " étudiants");
}



