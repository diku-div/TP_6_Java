package Partie_6;

import java.util.*;

public class Main {
 public static void main(String[] args) {
	 
	 List<Livres> livers = new ArrayList<>();
	 
	 // 1

	 livers.add(new Livres(1122,"Java guide","amin" ,2018));
	 livers.add(new Livres(1132,"python guide","amin" ,2021));
	 livers.add(new Livres(1189,"django guide","amin" ,2022));
	 livers.add(new Livres(1786,"SQl guide","amin" ,2025));
	 livers.add(new Livres(2345,"react guide","amin" ,2017));
	 
	 // 2 

	 HashSet<String> categories = new HashSet<>();
	 categories.add("programation");
	 categories.add("base de donnee");
	 categories.add("dev web");
	 
	 //3 
	
	 HashMap<String , Livres> emprunte = new HashMap<>();
	 emprunte.put("ali",livers.get(2));
	 emprunte.put("faysal",livers.get(2));
	 emprunte.put("sara",livers.get(2));
	 
	 
	 //4
	 System.out.println(" rechercher sur livre -----------------------------------------");
	 String liver_nom = "react guide";
	 int a = 0 ; 
	 for(Livres l : livers ) {
		 if(l.getTitre().equalsIgnoreCase(liver_nom)) {
			 System.out.print("le liver : " );
			 l.affiche();
			 a+=1;
		 }
	 }
	 if (a== 0 ) {
		 System.out.print("	le livre n'existe pas " );
	 }
	 
	 
	 // 5
	 livers.removeIf(l -> l.getTitre().equalsIgnoreCase("react guide"));
	   
	    
	 
	 //6
	 System.out.println("tous les livres disponibles -------------------------------------------");
	 for(Livres l : livers) {
		 l.affiche();
	 }
			 
	 // 7 
	 System.out.println("Rapport Final -----------------------------------------------");
     System.out.println("Nombre de livres : " + livers.size());
     System.out.println("Catégories : " + categories);
     System.out.println("Emprunts : " + emprunte.keySet());
 }
}
