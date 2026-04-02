package tp2java;
public class TestBanque {
    public static void main(String[] args) {

        Banque banque = new Banque("MarocBank", 1500);

        CompteBancaire c1 = new CompteBancaire(1, "Ali", 1000.0, 200.0);
        CompteBancaire c2 = new CompteBancaire(2, "Sara", 2000.0, 300.0);
        CompteBancaire c3 = new CompteBancaire(3, "Omar", 1500.0, 150.0);

        banque.ajouterCompte(c1);
        banque.ajouterCompte(c2);
        banque.ajouterCompte(c3);

        c1.deposer(500.0);
        c2.retirer(300.0);

        banque.afficherTous();

        // intérêts
        System.out.println("C1 avec intérêts: " + c1.calculerSoldeAvecInterets());
        System.out.println("C2 avec intérêts: " + c2.calculerSoldeAvecInterets(0.015));

        // nombre de comptes
        System.out.println("Nombre total de comptes: " + CompteBancaire.getNbComptes());
        System.out.println("taux d'intéret annuel: " + CompteBancaire.getTauxInteretAnnuel());
    }
}
