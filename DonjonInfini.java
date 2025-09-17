import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.lang.*;

public class DonjonInfini{

	private Controleur donjon;

	public static void main(String[] args) {
		
		Precontroleur fenetre = new Precontroleur();
		fenetre.setSize(1000, 1000);
    	fenetre.setLocation(0, 0);
    	fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fenetre.setVisible(true);
	}
}