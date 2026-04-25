package Partie_1;

import java.util.*;

public class Etudiant {
   private int id ; 
   private String nom ; 
   private double moyenne ;
   
    public Etudiant(int id , String nom , double moyenne) {
    	this.id = id ;
    	this.nom = nom ; 
    	this.moyenne = moyenne;
    }
    
    //getters
    public int getId() {
    	return id ;
    }
    public String getNom() {
    	return nom;
    }
    public double getMoyenne() {
    	return moyenne;
    }
    
    public void affiche() {
    	System.out.println("id :"+id+" ,nom: "+nom+" ,note: "+moyenne );
    }

	
}
