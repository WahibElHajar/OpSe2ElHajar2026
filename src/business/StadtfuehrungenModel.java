package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Vector;

import fabrikMethode.*;
import ownUtil.ObservableWahibElHajar;
import ownUtil.ObserverWahibElHajar;

public class StadtfuehrungenModel implements ObservableWahibElHajar {
	
	 private ArrayList<Stadtfuehrung> stadtfuehrung = new ArrayList<>();
	 private ReaderCreatorElHajar creator;
	 private ReaderProductElHajar product;
	 
	 private static StadtfuehrungenModel stadtfuehrungenModel;
	 private Vector<ObserverWahibElHajar> observers = new Vector<ObserverWahibElHajar>();

	 private StadtfuehrungenModel() {
	 }
	 
	 public static StadtfuehrungenModel getInstance() {

		 if(stadtfuehrungenModel == null)
			 stadtfuehrungenModel = new StadtfuehrungenModel();
		 
		 return stadtfuehrungenModel;
	 }

	 public ArrayList<Stadtfuehrung> getStadtfuehrung() {
		 return stadtfuehrung;
	 }

	 public void addStadtfuehrung(Stadtfuehrung stadtfuehrung) {
		 this.stadtfuehrung.add(stadtfuehrung);
		 notifyObserverWahibElHajar();
	 }
	 
	 public void leseAusDatei(String typ) throws Exception{
		 
		 creator = new ConcreteReaderCreatorElHajar();
		 product = creator.factoryMethod(typ);
		 
		 String[] zeile = product.leseAusDatei();
		 this.stadtfuehrung.add(new Stadtfuehrung(zeile[0], 
			 Integer.parseInt(zeile[1]), 
			 zeile[2], 
			 Float.parseFloat(zeile[3]), 
			 zeile[4].split("_")));
			 product.schliesseDatei();
			 
		notifyObserverWahibElHajar();
	 }
	 
	 public void schreibeStadtfuehrungenInCsvDatei() throws Exception {
				
		BufferedWriter aus = new BufferedWriter(new FileWriter("StadtfuehrungenAusgabe.csv", true));
		for(Stadtfuehrung stadtfuehrung : this.stadtfuehrung)		
			aus.write(stadtfuehrung.gibStadtfuehrungZurueck(';'));
		
		aus.close();
	}

	 @Override
	 public void addObserverWahibElHajar(ObserverWahibElHajar obs) {
		this.observers.addElement(obs);
		
	 }

	 @Override
	 public void removeObserverWahibElHajar(ObservableWahibElHajar obs) {
		this.observers.removeElement(obs);
		
	 }

	 @Override
	 public void notifyObserverWahibElHajar() {
		for(int i =0; i < observers.size(); i++) {
			this.observers.elementAt(i).update();
		}
	 }
}
