package Immagini;
import java.awt.*;
import java.awt.image.*;

public class ImmagineRobot {

	public Toolkit t;
	public Image robot;
	public Image raon;
	public Image raoff;
	public Image laon;
	public Image laoff;
	public Image rlon;
	public Image rloff;
	public Image llon;
	public Image lloff;
	public Image birra;

	public ImmagineRobot() {

		t = Toolkit.getDefaultToolkit();
		robot = t.getImage("./Immagini/img/robot.gif");
		raon = t.getImage("./Immagini/img/raon.gif");
		raoff = t.getImage("./Immagini/img/raoff.gif");
		laon = t.getImage("./Immagini/img/laon.gif");
		laoff = t.getImage("./Immagini/img/laoff.gif");
		rlon = t.getImage("./Immagini/img/rlon.gif");
		rloff = t.getImage("./Immagini/img/rloff.gif");
		llon = t.getImage("./Immagini/img/llon.gif");
		lloff = t.getImage("./Immagini/img/lloff.gif");
		birra = t.getImage("./Immagini/img/birra.gif");

	}

}
