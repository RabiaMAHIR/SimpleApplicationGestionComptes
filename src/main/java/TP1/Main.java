package TP1;

public class Main {
    public static void main(String[] args) {

            Banque b1= new Banque("MarocBanque",15);
            CompteBancaire c1=new CompteBancaire("RIME",1000,500);
            CompteBancaire c2=new CompteBancaire("TAHA",2000,500);
            CompteBancaire c3=new CompteBancaire("SARA",3000,500);
             b1.ajouterCompt(c1);
             b1.ajouterCompt(c2);
             b1.ajouterCompt(c3);

            c1.deposer(2000);
            c1.retirer(1000);
            c2.virementVers(c2,1000);
            b1.afficherTous();
            c1.calculerSoldeAvecInterets();
            c1.calculerSoldeAvecInterets(5000);

            c1.getNbComptes();
            c1.getTaux_interet();


        }
}
