//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
void main() {
    Scanner scanner =new Scanner(System.in);
    System.out.println("SAISIE DES TROIS POINTS");

    System.out.print("Point A - x : ");
    double x1 = scanner.nextDouble();
    System.out.print("Point A - y : ");
    double y1 = scanner.nextDouble();
    Point A = new Point(x1, y1);

    System.out.print("\nPoint B - x : ");
    double x2 = scanner.nextDouble();
    System.out.print("Point B - y : ");
    double y2 = scanner.nextDouble();
    Point B = new Point(x2, y2);

    System.out.print("\nPoint C - x : ");
    double x3 = scanner.nextDouble();
    System.out.print("Point C - y : ");
    double y3 = scanner.nextDouble();
    Point C = new Point(x3, y3);


    TroisPoints tp = new TroisPoints(A, B, C);


    System.out.println("\n RÉSULTATS");
    System.out.println("Points : A" + A + ", B" + B + ", C" + C);


    double AB = A.calculerDistance(B);
    double AC = A.calculerDistance(C);
    double BC = B.calculerDistance(C);
    System.out.printf("\nDistances : AB=%.2f, AC=%.2f, BC=%.2f%n", AB, AC, BC);


    System.out.println("Milieux : AB" + A.calculerMilieu(B) +
            ", AC" + A.calculerMilieu(C) +
            ", BC" + B.calculerMilieu(C));


    System.out.println("Alignés : " + (tp.sontAlignes() ? "Oui" : "Non"));


    if (!tp.sontAlignes()) {
        System.out.println("Triangle isocèle : " + (tp.estIsocele() ? "Oui" : "Non"));
    } else {
        System.out.println("Triangle isocèle : Non (points alignés)");
    }

    scanner.close();
}







