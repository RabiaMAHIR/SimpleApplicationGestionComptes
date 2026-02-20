package TP1;

public class CompteBancaire {

    private String titulaire;
    private double solde;
    private double decouvertAutorise ;
    static int nbComptes =0;
    static double taux_interet=0.3;
    private  int numero=0;

    public CompteBancaire(){
        nbComptes++;
        this.numero=nbComptes;
    }

    public CompteBancaire(String titulaire,double solde,double decouvertAutorise){
        this.titulaire=titulaire;
        this.solde=solde;
        this.decouvertAutorise=decouvertAutorise;
        nbComptes++;
        this.numero=nbComptes;
    }


    public int getNumero(){return this.numero;}
    public String getTitulaire(){return this.titulaire;}
    public double getDecouvertAutorise(){return this.decouvertAutorise;}
    public double getSolde(){return this.solde;}

    public void setTitulaire(String titulaire){
        if (titulaire.isEmpty()==false) {
            this.titulaire = titulaire;
        }else
        System.out.println("nom est vide!!!!! ");  }

    public void setDecouvertAutorise(double decouvertAutorise){
        if( decouvertAutorise >= 0) {
            this.decouvertAutorise = decouvertAutorise;
        } else
        System.out.println("vous dovez saiser decouvertAutorise > 0 ");
    }
    public void setSolde(double solde){ this.solde=solde;}


    public String ToString(){return " "+this.titulaire+"   |  "+this.solde+"  |  "+this.decouvertAutorise+"             |      "+this.numero+"             |";}

    public void deposer(double montant){
        if (montant>=0) {
            this.solde += montant;
            System.out.println("Dépôt réussi : nouveau solde = " + this.solde);
        }else
            System.out.println("Échec du dépôt : montant invalide");

    }
    public void retirer(double montant){
        if (montant>=0 && montant <= this.decouvertAutorise +this.solde ){
            this.solde-=montant;
            System.out.println("Retrait réussi : nouveau solde = " + this.solde);

        }
        else
            System.out.println("Échec du retrait : montant non autorisé");
    }

    public void virementVers(CompteBancaire autre,double montant){
        if (montant>=0 && this.solde >=montant){
            this.retirer(montant);
            autre.deposer(montant);
            System.out.println("Virement réussi vers " + autre.getTitulaire());

        }
        else
            System.out.println("Échec du virement : montant non autorisé");
    }
    public void calculerSoldeAvecInterets(){
        this.solde+=this.solde*taux_interet;
    }
    public void calculerSoldeAvecInterets(double bonus){
        this.calculerSoldeAvecInterets();
        this.solde+=bonus;
    }



    public String getNbComptes(){return "le nempre de compts est :"+CompteBancaire.nbComptes;}
    public String getTaux_interet(){return "taux_interet :"+taux_interet;}
    public void setTaux_interet(double t){CompteBancaire.taux_interet=t;}
}


