package TP2;

public class PaiementPayPal extends Paiement {
    private double fairs;

    public PaiementPayPal(String id,double montant,double fairs){
        super(id, montant);
        this.fairs=fairs;
    }

    public void setFairs(double f){this.fairs=f;}
    public double getFairs(){return this.fairs;}
    @Override
    public double CalculerMontantFinal(){
        montant+=this.fairs;
        return montant;
    }
}