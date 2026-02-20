package TP1;

public class Banque {
    private String nom ;
    private CompteBancaire[] comptes;
    static int nbActuels =0;

    public Banque(String nom ,int max){
        this.nom=nom;
        this.comptes = new CompteBancaire[max];

    }
    public void ajouterCompt(CompteBancaire c){
        if (nbActuels <= this.comptes.length)
        {
            this.comptes[nbActuels]=c;
            nbActuels++;
            System.out.println("Compte ajouté avec succès : " + c.getTitulaire());
        }else{
            System.out.println("Échec : capacité maximale de la banque atteinte");


        }}
    public void afficherTous(){

        System.out.println("--------------------------------------------------------------");
        System.out.println("NOM     |    Solde |  Decoverte autorisé|  numero de compte  |");

        for (int i=0; i<nbActuels;i++){
            System.out.println("-------------------------------------------------------------|");
            System.out.println(this.comptes[i].ToString());

        }
        System.out.println("--------------------------------------------------------------");
    }
}