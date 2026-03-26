// Questa classe è il listener per gli eventi relativi alle finestre.
// Dichiaro che farà parte del package RobottinoUtils
package RobottinoUtils;

// Importo i package necessari.
import java.awt.event.*;
import RobottinoMain.*;
import RobottinoAzioni.*;

public class Listener implements WindowListener, ActionListener {

	RobottinoAzioni robottinoazioni = new RobottinoAzioni();


	// Ridefinisco i metodi dell'interfaccia WindowListener:
	// Metodo invocato quando la finestra è stata chiusa:
	public void windowClosed (WindowEvent evt) {

		// Invoco il metodo sleep(int millisecondi) per mettere il programma in uno stato di attesa
		// di durata pari ai millisecondi indicati come argomento.
		System.out.println("La finestra è stata chiusa, il programma terminarà fra 3 secondi");
		try {
			Robottino.robottino.threadMain.sleep(1000);
		} catch (Exception e) { e.printStackTrace(); }
		System.out.println("2");
		try {
			Robottino.robottino.threadMain.sleep(1000);
		} catch (Exception e) { e.printStackTrace(); }
		System.out.println("1");
		try {
			Robottino.robottino.threadMain.sleep(1000);
		} catch (Exception e) { e.printStackTrace(); }
		System.out.println("Programma terminato");
		System.exit(0);
	}

	// Metodo invocato quando la finestra è in fase di chiusura:
	public void windowClosing (WindowEvent evt) {
		System.out.println ("Chiusura finestra in corso");
		evt.getWindow().dispose();
	}

	// Metodo invocato quando una finestra viene ridotta a icona:
	public void windowIconified (WindowEvent evt) {
		System.out.println("La finestra è stata ridotta a icona");
	}

	// Metodo invocato quando una finestra ridotta a icona viene ingrandita:
	public void windowDeiconified (WindowEvent evt) {
		System.out.println("La finestra ridotta a icona è stata ingrandita");
	}

	// Metodo invocato quando una finestra viene aperta:
	public void windowOpened (WindowEvent evt) {}

	// Metodo invocato quando una finestra diventa attiva:
	public void windowActivated (WindowEvent evt) {}

	// Metodo invocato quando una finestra viene disattivata:
	public void windowDeactivated (WindowEvent evt) {}

	// Metodo invocato quando viene utilizzata la barra del menu:
	// descrive tutte le azioni da compiere per ogni evento ricevuto
	// dal menu.
	public void actionPerformed (ActionEvent e) {
		System.out.println (robottinoazioni.Azioni(e.getActionCommand(), RobottinoAzioni.nomeRobot, RobottinoAzioni.pdrA));
	}
}





