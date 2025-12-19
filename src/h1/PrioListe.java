package h1;

import java.util.ArrayList;


public class PrioListe {
	public ArrayList<Patient> myList = new ArrayList<>();

	public void addPatient(Patient p) {
		if (p == null) {
			return;
		}
		
		if (myList.size() == 0) { // weil size nicht die reservierte größe sondern nur die der belegten elemente
									// gibt geht das nur
			myList.add(p);
			return;
		} //das schlau machen am anfang randfälle testen weil der code danach dann nicht ausgeführt wird ->deswegen auch breaks machen! weil der code danach geht ja garnicht eig für die randfälle!
		if (p.prio <= myList.get(0).prio) {
			myList.add(0, p);
			return;
		}
		// das checken so mit variablen und den tausenden punktoperatoren
		// gestackt/ man will schauen ob die prio vom patienten größer
		// ist als die vom lketzen aus der liste und dann wenn man den
		// letzten eintrag die prio also letzter eintrag.prio also
		// myList.size()-1 ist der letzte
		if (p.prio >= myList.get(myList.size()-1).prio) { 
			myList.add(p);
			return;
		}
		
		
		
		//bis hierhin kleiner als erste // größer als letzter // liste leer <- randfälle abgefarmt
		
		
		int i = 0;
		while (myList.get(i).prio <= p.prio) {
			if (myList.get(i + 1).prio >= p.prio) {
				myList.add(i+1, p);
				return;
			}
			i++;
		}
	}
	
	
	public Patient getNextPatient() {//man kann ja nicht zuerst return machen sonnst ist die methode zuende also erst den ersten patienten speichern nochmal woanders dann aus liste löschen dann als letztes returnen
    if(myList.size()==0) {
    	return null;
    }
		Patient erster = myList.get(0);
		myList.remove(0); // aus ArrayList ausgelesen also myList. und schauen welche sachen es zum reomven gibt
		//rückt das auf?
		return erster;
	}
	public int getPosition(Patient p) {
		if (p == null) {
			return -1; //AUFPASSEN DAS NICHT NULL ÜBERGEBEN WIRD BEI ALLEM!!!
		}
		
		if(myList.contains(p)==false) { // wieder myList. schauen was helfen könnte
			return -1;
		}
		for(int i=0;i<myList.size();i++) {
			if(p==myList.get(i)) {
				return i;
			}
		}
		return -1;
	}
	
}
