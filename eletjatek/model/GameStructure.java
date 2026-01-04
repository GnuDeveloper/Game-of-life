package eletjatek.model;

public class GameStructure {
    private final int rows;
    private final int cols;
	private Cell[][] cells;
	private Cell[][] next;
	public GameStructure() {
		rows = 40;
		cols=40;
		cells = new Cell[rows][40];
		next = new Cell[rows][40];
		for(int j=0;j<rows;j++) {
			for(int k=0;k<cols;k++) {
				  cells[j][k] = new Cell(j, k, false);
				  next[j][k] = new Cell(j, k, false);
					
			}
		}
		
	}
	
	public Cell[][] getCells() {return cells;}
	 public int getRows() { return rows; }
	    public int getCols() { return cols; }

	    public Cell getCell(int r, int c) {
	    
	        return cells[r][c];
	    }

	    public void toggleCell(int r, int c) {
	        if (r>0&&c>0&&r<40&&c<40) {
	            cells[r][c].toggle();
	        }
	    }

	    public void clear() {
	        for (int r = 0; r < rows; r++) {
	            for (int c = 0; c < cols; c++) {
	                cells[r][c].setAlive(false);
	            }
	        }
	        
	    }

	
	public void step() {
		for (int r = 0; r < rows; r++) {
			for (int c = 0; c < cols; c++) {
				int neighbors = countNeighbors(r, c);
		
		
					if (cells[r][c].isAlive()) {
						next[r][c].setAlive( (neighbors == 2 || neighbors == 3) ? true : false);//túlnépesedés és alulnépesedés és életben marad!
					} else {
						next[r][c].setAlive((neighbors == 3) ? true : false);//születés
					}
			}
		}
		
		
		for (int r = 0; r < rows; r++) {
			for (int c = 0; c < cols; c++) {
				cells[r][c].setAlive(next[r][c].isAlive());
			}
		}

	}
	
	public int countAliveCells() {
		int counter=0;
		for (int r = 0; r < rows; r++) {
			for (int c = 0; c < cols; c++) {
				if(cells[r][c].isAlive()){
					counter++;
				}
			}
		}
		
		return counter;
		
	}
	public int countNeighbors(int r, int c) {
		int count = 0;
			for (int dr = -1; dr <= 1; dr++) {
				for (int dc = -1; dc <= 1; dc++) {
					if (dr == 0 && dc == 0) continue;
					int nr = r + dr;
					int nc = c + dc;
						if (nr >= 0 && nr < 40 && nc >= 0 && nc < 40)
						{
							if(cells[nr][nc].isAlive()) {
								count++;
							}
						}
				}
			}
		return count;
	}
	

}
