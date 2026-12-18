package photo;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class OknoGlowne extends JFrame {

	private static final long serialVersionUID = 1L;

	private PolaczenieGui gui = new PolaczenieGui();
	private SilnikRegul silnik = new SilnikRegul(gui);
	private Properties napisy = new Properties();

	private JLabel etykietaKomunikatu = new JLabel();
	private JLabel etykietaPytania = new JLabel();
	private JPanel panelOpcji = new JPanel();
	private JTextArea poleWynikow = new JTextArea();
	private JScrollPane przewijanie = new JScrollPane();
	private JButton przyciskDalej = new JButton();
	private JButton przyciskOdNowa = new JButton();
	private List<AbstractButton> przyciskiOpcji = new ArrayList<AbstractButton>();

	public OknoGlowne() {
		wczytajNapisy();
		setTitle(napisy.getProperty("okno.tytul"));
		przyciskDalej.setText(napisy.getProperty("przycisk.dalej"));
		przyciskOdNowa.setText(napisy.getProperty("przycisk.odNowa"));

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(650, 450);
		setLocationRelativeTo(null);

		JPanel gora = new JPanel();
		gora.setLayout(new BoxLayout(gora, BoxLayout.Y_AXIS));
		gora.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));
		gora.add(etykietaKomunikatu);
		gora.add(etykietaPytania);

		panelOpcji.setLayout(new BoxLayout(panelOpcji, BoxLayout.Y_AXIS));
		panelOpcji.setBorder(BorderFactory.createEmptyBorder(5, 25, 5, 15));

		poleWynikow.setEditable(false);
		poleWynikow.setLineWrap(true);
		poleWynikow.setWrapStyleWord(true);
		poleWynikow.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		JPanel dol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		dol.add(przyciskOdNowa);
		dol.add(przyciskDalej);

		add(gora, BorderLayout.NORTH);
		add(przewijanie, BorderLayout.CENTER);
		add(dol, BorderLayout.SOUTH);

		przyciskDalej.addActionListener(e -> kliknietoDalej());
		przyciskOdNowa.addActionListener(e -> {
		    silnik.start();
		    odswiez();
		});

		silnik.start();
		odswiez();
	}

	private void wczytajNapisy() {
		try {
			InputStreamReader czytnik = new InputStreamReader(getClass().getResourceAsStream("/gui.properties"),
					"UTF-8");
			napisy.load(czytnik);
			czytnik.close();
		} catch (Exception e) {
			System.out.println("Nie udalo sie wczytac pliku gui.properties");
			e.printStackTrace();
		}
	}

	private void kliknietoDalej() {
		List<Object> wybrane = new ArrayList<Object>();
		for (int i = 0; i < przyciskiOpcji.size(); i++) {
			if (przyciskiOpcji.get(i).isSelected()) {
				wybrane.add(przyciskiOpcji.get(i).getClientProperty("opcja"));
			}
		}
		if (wybrane.isEmpty()) {
			JOptionPane.showMessageDialog(this, napisy.getProperty("komunikat.zaznacz"));
			return;
		}
		silnik.odpowiedz(wybrane);
		odswiez();
	}

	private void odswiez() {
		if (gui.czyJestPytanie()) {
			pokazPytanie();
		} else {
			pokazWyniki();
		}
		revalidate();
		repaint();
	}

	private void pokazPytanie() {
		if (gui.getKomunikat() != null) {
			etykietaKomunikatu
					.setText("<html><body style='width:520px'><i>" + gui.getKomunikat() + "</i><br><br></body></html>");
		} else {
			etykietaKomunikatu.setText("");
		}
		etykietaPytania.setText("<html><body style='width:520px'><b>" + gui.getTresc() + "</b></body></html>");

		panelOpcji.removeAll();
		przyciskiOpcji.clear();
		ButtonGroup grupa = new ButtonGroup();
		boolean wielokrotny = gui.getTypWyboru().equals("CheckBox");

		for (int i = 0; i < gui.getTeksty().length; i++) {
			String tekst = gui.getTeksty()[i];
			AbstractButton przycisk;
			if (wielokrotny) {
				przycisk = new JCheckBox(tekst);
			} else {
				przycisk = new JRadioButton(tekst);
				grupa.add(przycisk);
			}
			przycisk.putClientProperty("opcja", gui.getOpcje()[i]);
			if (tekst.equals(gui.getDomyslna())) {
				przycisk.setSelected(true);
			}
			przyciskiOpcji.add(przycisk);
			panelOpcji.add(przycisk);
		}

		przewijanie.setViewportView(panelOpcji);
		przyciskDalej.setVisible(true);
		przyciskOdNowa.setVisible(false);
	}

	private void pokazWyniki() {
		etykietaKomunikatu.setText("");
		etykietaPytania.setText("<html><b>" + napisy.getProperty("wyniki.naglowek") + "</b></html>");

		String tekst = "";
		if (gui.getZalecenia().isEmpty()) {
			tekst = napisy.getProperty("wyniki.brak");
		}
		for (int i = 0; i < gui.getZalecenia().size(); i++) {
			tekst = tekst + "- " + gui.getZalecenia().get(i) + "\n\n";
		}
		poleWynikow.setText(tekst);
		poleWynikow.setCaretPosition(0);

		przewijanie.setViewportView(poleWynikow);
		przyciskDalej.setVisible(false);
		przyciskOdNowa.setVisible(true);
	}
}
