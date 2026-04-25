package Partie_3;
import java.util.*;
public class MatieresMain {
       
	public static void main(String[] args) {
		HashSet<String> matieres = new HashSet<>();
		
		// 1 
		matieres.add("Java");
		matieres.add("Math");
		matieres.add("Python");
		matieres.add("Algorithm");
		matieres.add("Java");
		
		
		 // 2 
		 //HashSet n'accepte pas les valeur doublons .
		
		// 3
		System.out.println("tous les matiers ----------------------------------------");
		 System.out.println(matieres);
		 
		// 4 
		 TreeSet<String> T = new TreeSet<>();
		 T.addAll(matieres);
		
		 //5 TreeSet a trie les valeurs automatiquement, en majuscules a minuscules, et de 'a' a 'z'.
		 System.out.println("tous les matiers triees----------------------------------------");
		 System.out.println(T);
		
	}
}
