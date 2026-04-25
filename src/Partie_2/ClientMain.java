package Partie_2;

import java.util.*;

public class ClientMain {

	public static void main(String[] args) {
		 
		// 1 
		    LinkedList<Client> file = new LinkedList<>();
		    file.add(new Client(1,"amin"));
		    file.add(new Client(2,"sohib"));
		    file.add(new Client(3,"chorok"));
		    file.add(new Client(4,"sofian"));
		    file.add(new Client(5,"somiya"));
		   
		// 2 
		    System.out.println("tous la file ----------------------------------------");
		   for (Client c : file) {
			   c.affiche();
		   }
		   
		// 3 
		   System.out.println("le client servir ----------------------------------------");
		   Client servir = file.poll();
		   System.out.print("le servir c'est ");
		   servir.affiche();
		   
		// 4
		   file.add(new Client(6,"najat"));
		  
		   
	    // 5 
		   System.out.println("client en tete de file  ----------------------------------------");
		   file.getFirst().affiche();
	}
}
