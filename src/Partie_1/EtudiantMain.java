package Partie_1;

import java.util.*;

public class EtudiantMain {
    public static void main(String[] args) {
    	 
    	// 1 :
    	ArrayList<Etudiant> List = new ArrayList<>();
    	
    	List.add(new Etudiant(1,"amin",14.5));
    	List.add(new Etudiant(2,"tawfik",13.5));
    	List.add(new Etudiant(3,"mahdi",17.5));
    	List.add(new Etudiant(4,"sara",11.5));
    	List.add(new Etudiant(5,"jihan",18.5));
    	
    	
    	// 2 : 
    	System.out.println("tous les etudiants ----------------------------------------");
    	for(Etudiant e : List) {
    		e.affiche();
    	}
    	
    	
    	// 3
    	System.out.println("rechercher sur etudiant ----------------------------------------");
    	String nom = "sara";
    	for(Etudiant e : List) {
    		if (e.getNom().equalsIgnoreCase(nom)) {
    			System.out.println(nom+" est existe");
    	}
    	}
    	
    	
    	//4 
    	List.remove(3);
    	
    	//5 
    	List.sort(Comparator.comparingDouble(Etudiant::getMoyenne));
    	
    	
    	//6
    	System.out.println("les etudiants avec meilleure moyenne----------------------------------------");
    	for(Etudiant e : List) {
    		if (e.getMoyenne() >= 18.00) {
    			e.affiche();
    		}
    	}
 }
}
