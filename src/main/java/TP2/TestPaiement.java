package TP2;

import java.util.Scanner;

public class TestPaiement {

    public static void main(String[] args) {
        
    
    Paiement[] p = new Paiement[4];

    p[0]= new PaiementCarte("A12",1000,1);
    p[1]= new PaiementCarte("A13",2000,1);
    p[2]= new PaiementPayPal("P10",3000,100);
    p[3]= new PaiementCrypto("C10",3000,100,20);

    double m=0;

    for(Paiement i:p){ m+=i.getMontant(); }
    System.out.println("Montant total encaissé : " + m);



        Paiement max =p[0];
    for (Paiement i :p){if (  i.CalculerMontantFinal()>max.CalculerMontantFinal()){max=i;}}

    if (max instanceof PaiementCarte){System.out.println("Paiement Carte avec le montant final le plus élevé : "+ max.getId() + " | Montant final : " + max.CalculerMontantFinal());}

    else if(max instanceof PaiementCrypto){System.out.println("Paiement Crypto  avec le montant final le plus élevé : "+ max.getId() + " | Montant final : " + max.CalculerMontantFinal());}

    else {System.out.println("Paiement PayPal  avec le montant final le plus élevé : "+ max.getId() + " | Montant final : " + max.CalculerMontantFinal());}

    int c=0;
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez le seuil : ");
        double seuil = sc.nextDouble();

    for (Paiement paiement : p) {if (paiement.CalculerMontantFinal()>seuil){c++;}}
    System.out.println("Nombre de paiements dépassant "+seuil+" : " + c);

}
}
