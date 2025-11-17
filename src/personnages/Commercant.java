package personnages;

public class Commercant extends Humain {
 
	public Commercant(String nom, int argent) {
		super(nom, "thé" ,  argent);

	}
	
	public void recevoir(int argent) {
		argent += argent;
	}

	int seFaireExtorquer() {
		int sommeExtorque = getArgent();
		;
		
	}
}
