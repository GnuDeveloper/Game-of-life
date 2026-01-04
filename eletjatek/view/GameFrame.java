package eletjatek.view;

import javax.swing.*;
import java.awt.*;
import javax.swing.JFrame;

import eletjatek.controller.GameController;

public class GameFrame extends JFrame {
	
		private GameController controller;
   
	    private  JLabel iterationNumber;
	    private JPanel northPanel;
	    private JPanel bottomPanel;
	    
	    public GameFrame(GameController c) {  
		    	controller =c;
		    	setLayout(new BorderLayout());
		    	setResizable(false);
		    	
		        makeNorthPanel();
		        
		        //middle part
			        controller.getPanel().setBorder(BorderFactory.createMatteBorder(0,0,2,0,Color.BLACK));
			        add(controller.getPanel(), BorderLayout.CENTER);
		        //middle part
			        
		        makeBottomPanel();
		        
		        pack();
		        setLocationRelativeTo(null);
		        setDefaultCloseOperation(EXIT_ON_CLOSE);
		        setVisible(true);
		
	    }
	    
	    public JLabel getIterationLabel() {
	        return iterationNumber;
	    }
	    public void makeNorthPanel() {
	    	
	    	 northPanel = new JPanel(new BorderLayout());
	        northPanel.setBorder(BorderFactory.createMatteBorder(0,0,1,0,Color.BLACK));
		        
		        JPanel topPanel = new JPanel(new BorderLayout());
				        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30)); // padding
			
				        JLabel title = new JLabel("Élet Játék");
				        title.setFont(new Font("Arial", Font.BOLD, 24));
			
				        JLabel author = new JLabel("Készítette: Taskovics Máté");
				        author.setFont(new Font("Arial", Font.PLAIN, 14));
				        author.setHorizontalAlignment(SwingConstants.RIGHT);
		        topPanel.add(title, BorderLayout.WEST);
		        topPanel.add(author, BorderLayout.EAST);

	        
		        JPanel midPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
		        midPanel.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50)); 
			        
			        JPanel iterBox = new JPanel(new BorderLayout());
					      
					        JLabel iterationLabel = new JLabel("Iterációk száma:");
					        iterationLabel.setHorizontalAlignment(SwingConstants.CENTER);
					        iterationNumber = new JLabel();
					        iterationNumber.setText("0");
					        iterationLabel.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
			        iterBox.add(iterationLabel, BorderLayout.WEST);
			        iterBox.add(iterationNumber, BorderLayout.CENTER);
			        
			        
			        
			        JPanel speedBox = new JPanel(new BorderLayout());
		
					        JLabel speedLabel = new JLabel("Speed");
					        speedLabel.setHorizontalAlignment(SwingConstants.CENTER);

					        JSlider speedSlider = new JSlider(JSlider.HORIZONTAL, controller.getSpeedManager().getMin(), controller.getSpeedManager().getMax(), controller.getSpeedManager().getStartSpeed());
					        speedSlider.addChangeListener(e -> {
					            controller.onSpeedChanged(speedSlider.getValue());
					        });
			        speedBox.add(speedLabel, BorderLayout.NORTH);
			        speedBox.add(speedSlider, BorderLayout.SOUTH);
			        
			        JPanel loadBox = new JPanel(new BorderLayout());
			       
			
					        JButton loadBtn = new JButton("Load");
					        loadBtn.addActionListener(e -> {
					        controller.gameStop();
					        controller.gameLoad();
					        });
				
					        loadBtn.setHorizontalAlignment(SwingConstants.CENTER);
			
			        loadBox.add(loadBtn, BorderLayout.CENTER);
		        
		        midPanel.add(iterBox);
		        midPanel.add(speedBox);
		        midPanel.add(loadBox);
	        
	        northPanel.add(topPanel, BorderLayout.NORTH);
	        northPanel.add(midPanel, BorderLayout.CENTER);
	        northPanel.setPreferredSize(new Dimension(400, 100));
	        add(northPanel,BorderLayout.NORTH);
	       
	    }
	    public void makeBottomPanel() {
	    	JButton saveBtn = new JButton("Save");
	        saveBtn.addActionListener(e -> {
	        	controller.gameStop();
	        	controller.gameSave();
	        });

	        JButton startBtn = new JButton("Start");
	        startBtn.addActionListener(e -> controller.gameStart());

	        JButton stopBtn = new JButton("Stop");
	        stopBtn.addActionListener(e -> controller.gameStop());

	        JButton clearBtn = new JButton("Clear");
	        
	        clearBtn.addActionListener(e -> controller.gameClear());
	        bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 0));
	        bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30)); // padding
	        bottomPanel.add(saveBtn);
	        bottomPanel.add(startBtn);
	        bottomPanel.add(stopBtn);
	        bottomPanel.add(clearBtn);
	        bottomPanel.setPreferredSize(new Dimension(400, 70));
	        add(bottomPanel, BorderLayout.SOUTH);
	       
	       
	    
	    }
}
