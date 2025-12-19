package h2;

import java.util.ArrayList;
//die ganzen namen und alles überprüfen nochmal das alles richtig abgeschrieben ist mit chat


public class Bus {
	
	ArrayList<Passenger> passengers;
	
	public Bus() {
		this.passengers = new ArrayList<>();
	}
	
	public void enterBus(Passenger p) {
		if(p == null) {
			return;
		}
		passengers.add(p);
	}
	private void exitBus() {
		for(int i=0;i<passengers.size();i++) {
			if(passengers.get(i).planned ==passengers.get(i).visited) {
				passengers.remove(i); // rücket das auf? // passt sich .size() imer direkt an? sonnst wird einer removed und dann kommt javba out of bounds
			i--; // weil wenn man die zb 4te stelle removed dann rückt die 5te auf die 4te aber man testet ja mit i=5 weiter also würde immer der passagier nach einem ohne ticket nicht getestet werden
			}
		}
		
	}
	public void nextStop(Passenger[] boarding) {
		
		
		for(int i=0;i<passengers.size();i++) {
			passengers.get(i).visited = passengers.get(i).visited+1;
		}
		exitBus();
		if(boarding != null) {
		for(int i=0;i<boarding.length;i++) {
			if (boarding[i] != null) {
			passengers.add(boarding[i]);
			}
		}
		}
		
	}
	public void nextStop() {
		for(int i=0;i<passengers.size();i++) {
			passengers.get(i).visited = passengers.get(i).visited+1;
		}
		exitBus();
	}
	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> entfernt = new ArrayList<>();
		for(int i=0;i<passengers.size();i++) {
		if(passengers.get(i).ticket == false) {
			entfernt.add(passengers.get(i));
			passengers.remove(i); // erst einfügen dann removen natürlich->immer logik testen
			i--;
		}
		}
		return entfernt;
	}
	
	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		if (otherBus == null || passengerNames == null) {
			return;
		}
		
		for(int i=0;i<this.passengers.size();i++) {
			for(int j=0;j<passengerNames.length;j++) {
			if(this.passengers.get(i).name.equals(passengerNames[j])) { //WICHTIG: .EQUALS STATT == WEIL DAS JA OBJEKTE MIT ATTRIBUTEN SIND UND == VERLGEICHT DIE REFERENZ-->oder p.prio == anderer.prio && p.name.equals(anderer) da
				otherBus.passengers.add(this.passengers.get(i)); // wie kommt man an die passenger von otherBus??
				this.passengers.remove(i);
				i--;
				break;
			}
			}
		}
		
	}
}
