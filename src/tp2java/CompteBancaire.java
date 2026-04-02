package tp2java;
//"""""""""Partiee1 :ClasseCompteBancaire""""""""""""//
//============1.Creation d'uneClasse:  :===============:
public class CompteBancaire {
    private int num;
    private String titulaire;
    private double solde;
    private double decouvertAutorise;

    static int nbcompte = 0;
    static double tauxCommun = 0.02;

    // Constructeur par défaut
    public CompteBancaire() {
        nbcompte++;
        num = 1;
        titulaire = "safae";
        solde = 10000;
        decouvertAutorise = 10.2;
    }

    // Constructeur avec paramètres
    public CompteBancaire(int num1, String titulaire2, double solde2, double decouvertAutorise2) {
        nbcompte++;
        num = num1;
        titulaire = titulaire2;
        solde = solde2;
        decouvertAutorise = decouvertAutorise2;
    }

    // Getters
    public int getNum() {
        return num;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public double getSolde() {
        return solde;
    }

    public double getDecouvertAutorise() {
        return decouvertAutorise;
    }

    // Setters
    public void setNum(int num) {
        this.num = num;
    }

    public void setTitulaire(String titulaire) {
        if (titulaire != null && !titulaire.isEmpty()) {
            this.titulaire = titulaire;
        } else {
            System.out.println("Titulaire non valide !");
        }
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public void setDecouvertAutorise(double decouvertAutorise) {
        if (decouvertAutorise >= 0) {
            this.decouvertAutorise = decouvertAutorise;
        } else {
            System.out.println("Découvert non valide !");
        }
    }

    // Affichage
    public void afficher() {
        System.out.println("Num: " + num );
        System.out.println(" | Titulaire: " + titulaire);
        System.out.println(" | Solde: "+ solde);
        System.out.println(" | Taux: " + tauxCommun);
        System.out.println( " | Découvert: " + decouvertAutorise);
               
    }
    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
        } else {
            System.out.println("Montant de dépôt invalide.");
        }
    }

    public void retirer(double montant) {
        if (montant > 0 && solde - montant >= -decouvertAutorise) {
            solde -= montant;
        } else {
            System.out.println("Retrait refusé.");
        }
    }

    public void virementVers(CompteBancaire autre, double montant) {
        if (montant > 0 && solde - montant >= -decouvertAutorise) {
            this.retirer(montant);
            autre.deposer(montant);
        } else {
            System.out.println("Virement impossible : montant ou solde insuffisant.");
        }
    }

    // ===== intérêts =====

    public double calculerSoldeAvecInterets() {
        return solde + (solde * tauxCommun);
    }

    public double calculerSoldeAvecInterets(double bonus) {
        return solde + (solde * (tauxCommun + bonus));
    }

    // Static
    public static int getNbComptes() {
        return nbcompte;
    }

    public static double getTauxInteretAnnuel() {
        return tauxCommun;
    }

    public static void setTauxInteretAnnuel(double taux) {
        if (taux >= 0) {
            tauxCommun = taux;
        } else {
            System.out.println("Taux invalide !");
        }
    }
}



