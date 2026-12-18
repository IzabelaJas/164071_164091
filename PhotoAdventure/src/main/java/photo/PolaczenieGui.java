package photo;

import java.util.ArrayList;
import java.util.List;

public class PolaczenieGui {

	private Object pytanie;
	private String tresc;
	private String[] teksty;
	private Object[] opcje;
	private List<Object> wybrane;
	private String domyslna;
	private String typWyboru;
	private String komunikat;
	private List<String> zalecenia = new ArrayList<String>();

	public void ustawPytanie(Object pytanie, String tresc, int liczbaOpcji, List<Object> wybrane, String domyslna,
			String typWyboru) {
		this.pytanie = pytanie;
		this.tresc = tresc;
		this.wybrane = wybrane;
		this.domyslna = domyslna;
		this.typWyboru = typWyboru;
		this.teksty = new String[liczbaOpcji];
		this.opcje = new Object[liczbaOpcji];
	}

	public void dodajZalecenie(String zadanie) {
		zalecenia.add(zadanie);
	}

	public void ustawKomunikat(String komunikat) {
		this.komunikat = komunikat;
	}

	public void ustawOpcje(int miejsce, Object opcja, String tekst) {
		opcje[miejsce] = opcja;
		teksty[miejsce] = tekst;
	}

	public Object[] getOpcje() {
		return opcje;
	}

	public void zapiszWybor(List<Object> wybrane) {
		this.wybrane.addAll(wybrane);
	}

	public boolean czyJestPytanie() {
		return pytanie != null;
	}

	public void wyczyscPytanie() {
		pytanie = null;
		komunikat = null;
	}

	public void wyczyscWszystko() {
		wyczyscPytanie();
		zalecenia.clear();
	}

	public Object getPytanie() {
		return pytanie;
	}

	public String getTresc() {
		return tresc;
	}

	public String[] getTeksty() {
		return teksty;
	}

	public String getDomyslna() {
		return domyslna;
	}

	public String getTypWyboru() {
		return typWyboru;
	}

	public String getKomunikat() {
		return komunikat;
	}

	public List<String> getZalecenia() {
		return zalecenia;
	}
}
