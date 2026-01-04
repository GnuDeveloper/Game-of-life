package eletjatek.controller;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.Timer;

import eletjatek.model.Config;
import eletjatek.model.GameStructure;
import eletjatek.util.File_Manager;
import eletjatek.util.SaveFile;
import eletjatek.view.GamePanel;

public class GameController {
	
	private Config settings;
	private GameStructure grid;
    private GamePanel panel;
    private Timer timer;
    
   private SpeedManager speedManager = new SpeedManager(1, 500, 250);
  
   private JLabel iterationLabel;

   public GameController(GameStructure g,GamePanel p){
	   grid = g;
       panel = p;
       settings = new Config(40,40,15,speedManager.getCurrentSpeed(),grid);
       timer = new Timer(speedManager.getCurrentSpeed(), e -> {
           grid.step();
           panel.repaint();
           settings.incrementIteration();
           if (iterationLabel != null) {
        	   iterationLabel.setText(String.valueOf(settings.getIteration()));
        	   
        	}
           if(grid.countAliveCells()<=0) {
        	   JOptionPane.showMessageDialog(null, "A sejtek kihaltak!");
        	   gameClear();
           }
       });
       
 
	   
   }
   public void setIterationLabel(JLabel label) {
	   this.iterationLabel = label;
   }
   public void onSpeedChanged(int sliderValue) {
       speedManager.setSpeedFromSlider(sliderValue);
       timer.setDelay(speedManager.getDelay());
   }
   public int getItertaionNumber() {return settings.getIteration();}
   public Config getSettings() {return settings;}
   public GameStructure getgrid() {return grid;}
   public GamePanel getPanel() {return panel;}
   public Timer getTimer() {return timer;}
   public SpeedManager getSpeedManager() {return speedManager;}
   
   public void gameStart() {
	    timer.start();
	}

	public void gameStop() {
	    timer.stop();
	}

	public void gameClear() {
		grid.clear();
    	panel.repaint();
    	timer.stop();
    	settings.setIteration(0);
        iterationLabel.setText("0");
	}

	public void gameLoad() { 
		SaveFile sf = File_Manager.load();
	    if (sf == null) return;

	    // Grid méretének átállítása (ha változna)
	    settings.setRows(sf.rows);
	    settings.setCols(sf.cols);

	    // Iteráció visszaállítása
	    settings.setIteration(sf.iteration);

	    // MINDEN CELLÁT BETÖLTÜNK
	    for (int r = 0; r < sf.rows; r++) {
	        for (int c = 0; c < sf.cols; c++) {
	            boolean alive = sf.cells[r][c] == 1;
	            grid.getCell(r, c).setAlive(alive);
	        }
	    }

	    // Grid frissítés
	    panel.repaint();

	    // Iteráció kijelző frissítése
	    if (iterationLabel != null) {
	        iterationLabel.setText(String.valueOf(sf.iteration));
	    }

	    gameStop(); // Betöltés után biztosan álljon meg
	    JOptionPane.showMessageDialog(null, "Sikeres betöltés!");
	}
	public void gameSave() {
		 int[][] cellData = new int[grid.getRows()][grid.getCols()];

		    for (int r = 0; r < grid.getRows(); r++) {
		        for (int c = 0; c < grid.getCols(); c++) {
		            cellData[r][c] = grid.getCell(r, c).isAlive() ? 1 : 0;
		        }
		    }

		    SaveFile sf = new SaveFile(
		            grid.getRows(),
		            grid.getCols(),
		            settings.getIteration(),
		            settings.getSpeed(),
		            cellData
		    );

		    File_Manager.save(sf);
		    JOptionPane.showMessageDialog(null, "Sikeres mentés!");
	}
   
}
