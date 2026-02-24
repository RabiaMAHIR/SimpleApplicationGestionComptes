package TP2;

public class PaiementCrypto extends Paiement {
    private double seuil;
    private double redaction;


    public PaiementCrypto(String id,double montant, double seuil, double redaction ){
        super(id, montant);
        this.seuil=seuil;
        this.redaction=redaction;

    }
    
    public double getSeuil(){return this.seuil;}
    public double getRedaction(){return this.redaction;}
    public void setSeuil(double m){this.montant= m;}
    public void setRedaction(double R){this.redaction= R;}

    @Override
    public double CalculerMontantFinal(){
        if (montant > this.seuil){
            return montant+=montant*redaction;
            
        }
        return montant;
    }


}
