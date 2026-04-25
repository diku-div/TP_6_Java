package Partie_6;

public class Livres {
   
	private int isbn ;
	private String titre ; 
	private String auteur ; 
	private int annee ;
	
	public Livres (int ISBN , String Titre , String Auteur , int annee) {
		this.isbn = ISBN ; 
		this.titre = Titre ; 
		this.auteur = Auteur ; 
		this.annee = annee;
	}
	
	
    public int getIsbn() {
    	return isbn ;
    }
    public String getTitre() {
    	return titre;
    }
    
    public String getAuteur() {
    	return auteur;
    }
    public int getAnnee() {
    	return annee;
    }
	
    public void affiche() {
    	System.out.println("ISBN  :"+isbn+" ,Titre: "+titre+" ,Auteur: "+auteur +" ,Annee: "+annee );
    }

}
 