package Partie_2;

public class Client {
    private int numero;
    private String nom ;
    
    public Client(int numero , String nom ) {
    	this.numero = numero ;
    	this.nom = nom ;
    }
    
    public int getNumero() {
    	return numero ;
    }
    
    public String getNom() {
    	return nom ;
    }
    
    public void affiche() {
    	System.out.println("le numero est :"+numero+" ,le nom : "+nom);
    }
}
