// Dichiaro che questa classa farà parte del package RobottinoUtils, che verrà poi importato dalla classe Robottino.
package RobottinoUtils;

// Dichiaro la classe.
public class PartiDelRobot {

	// Creo un costruttore senza argomenti.
	// Se non lo facessi sarei obbligato a passare gli argomenti
	// del secondo costruttore ogni volta che voglio istanziare la classe.
	public PartiDelRobot() {}

	// Il secondo costruttore riceve come argomenti un booleano che passerà il valore a "statoParte"
	// e una stringa che passa il valore a "stringaParte".
	public PartiDelRobot(boolean b, String s) {
		this.stringaParte = s;
		this.statoParte = b;
	}

	// Infine le due variabili pubbliche della classe.
	public String stringaParte;
	public boolean statoParte;
}
