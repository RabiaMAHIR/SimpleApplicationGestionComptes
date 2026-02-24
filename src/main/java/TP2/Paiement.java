package TP2;

public class Paiement {

    protected String id;
    protected double montant; 
    

    public Paiement(String id , double montant ) {
        this.id = id ;
        this.montant=montant;

    }

    public double getMontant(){return this.montant;}
    public String getId(){return this.id;}
    public void setMontant(double m){this.montant= m;}
    public void setId(String id){this.id= id;}


    public double  CalculerMontantFinal(){
        return this.montant;
    }


}