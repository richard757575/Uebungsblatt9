package h1;

public class Patient {
	public String name; // müssen die private? ??????????????????
	public int prio;
	
	public Patient(String name, int prio){  //public weil der konstruktor ist ja auch eine methode
		this.name = name;
		this.prio = prio;
	}

}
