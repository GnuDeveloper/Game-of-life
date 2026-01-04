package eletjatek;

import eletjatek.controller.GameController;
import eletjatek.model.GameStructure;
import eletjatek.view.GameFrame;
import eletjatek.view.GamePanel;

public class Main {

	public static void main(String[] args) {

	    GameStructure model = new GameStructure();
	    GamePanel panel = new GamePanel(model);

	    GameController controller = new GameController(model, panel);
	    GameFrame frame = new GameFrame(controller);
	    controller.setIterationLabel(frame.getIterationLabel());

	}
}
