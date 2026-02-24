package TP2;

public class PaiementCarte extends Paiement {

    private double taux ;

    public PaiementCarte(String id ,double montant,double taux){
        super(id, montant);
        this.taux=taux;

    }
    public double getTaux(){return this.taux;}
    public void setTaux(double t){this.taux=t;}

    @Override
    public double CalculerMontantFinal(){
        montant+=this.taux;
        return montant;

    }
}
