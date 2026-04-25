package Partie_4;
import java.util.*;

public class NotesMain {
      public static void main(String[] args) {
    	  
    	  // 1
    	  HashMap<String,Double> notes = new HashMap<>();
    	  
    	  //2 
    	  notes.put("ali", 14.25);
    	  notes.put("amin", 13.75);
    	  notes.put("sara", 17.5);
    	  notes.put("sofian", 18.5);
    	  notes.put("doha", 15.25);
    	  
    	  
    	  //3 
    	  System.out.println("tous les notes ----------------------------------------");
    	  for(Map.Entry<String, Double> e : notes.entrySet()) {
    		  System.out.println(e.getKey()+' '+e.getValue());
    	  }
    	  
    	  //4
    	  System.out.println("rechercher sur une note d'un etudiant specifique ----------------------------------------");
    	  String nome = "sara";
    	  if (notes.containsKey(nome)) {
    		  System.out.println("la note de "+nome+" est : "+notes.get(nome));
    	  }
    	  
    	  //5
    	  System.out.println("modifier la note d'un etudiant ----------------------------------------");
    	  notes.put("amin", 16.00);
    	  System.out.println(notes.get("amin"));
    	  
    	  //6 
    	  notes.remove("amin");
    	  
    
    	  //7
    	  System.out.println("le moyenne generale ----------------------------------------");
    	  double somme = 0;
    	  for (double note : notes.values()) {
    		  somme += note;
    	  }
    	  somme = somme / notes.size();
    	  System.out.println(somme);
      }
}
