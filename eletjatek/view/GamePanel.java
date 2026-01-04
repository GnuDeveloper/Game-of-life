package eletjatek.view;

import javax.swing.*;

import eletjatek.model.GameStructure;

import java.awt.*;
import java.awt.event.*;


public class GamePanel extends JPanel {
	
		private GameStructure data;
		private static final int cellSize = 15;
		  public GamePanel(GameStructure grid) {
		        this.data = grid;

		        addMouseListener(new MouseAdapter() {
		            @Override
		            public void mousePressed(MouseEvent e) {
		                int r = e.getY() / cellSize;
		                int c = e.getX() / cellSize;
		                data.toggleCell(r, c);
		                repaint();
		            }
		        });
		    }
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		int rows = data.getRows();
		int cols = data.getCols();
		
		
		for (int r = 0; r < rows; r++) {
			for (int c = 0; c < cols; c++) {
				g.setColor(data.getCell(r, c).isAlive() ? Color.BLACK : Color.WHITE);
				g.fillRect(c * cellSize, r * cellSize, cellSize, cellSize);
				
				
				g.setColor(Color.GRAY);
				g.drawRect(c * cellSize, r * cellSize, cellSize, cellSize);
			}
		}
	}
	
	
	@Override
	public Dimension getPreferredSize() {
		return new Dimension(data.getRows() * cellSize, data.getCols() * cellSize);
		}


	

}