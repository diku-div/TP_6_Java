package Partie_5;

import java.util.*;

public class TreeMapMain {

	public  static void main (String[] args) {
		
		//1 
		TreeMap<Integer, String> etudiants = new TreeMap<>();
		
		
		// 2 
		etudiants.put(102, "amin");
		etudiants.put(30, "saaid");
		etudiants.put(23, "sohib");
		etudiants.put(50, "samah");
		etudiants.put(43, "rokiya");
		
		
		// 3 
		System.out.println(" list triee automatiquement -----------------------------------------");
		System.out.println(etudiants);
		
		
		// 4 
		System.out.println("le premier et le dernier etudiant -----------------------------------------");
		 System.out.println(etudiants.firstEntry());
		 System.out.println(etudiants.lastEntry());
		 
		 
		// 5  
		 System.out.println("Etudiants avec numero > 100  -----------------------------------------");
		 for(Map.Entry<Integer, String> e : etudiants.entrySet() ) {
			 if (e.getKey() > 100) {
				 System.out.println(e.getValue());
			 }
		 }
		 
		 
     }
	}

