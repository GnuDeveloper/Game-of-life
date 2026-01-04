package eletjatek.model;

public class Config {
	private int rows;
	private int cols;
	private int cellSize;
	private int speed;      
	private int iteration;  
	private GameStructure grid;

    public Config(int rows, int cols, int cellSize, int speed, GameStructure g) {
        this.rows = rows;
        this.cols = cols;
        this.cellSize = cellSize;
        this.speed = speed;
        iteration = 0;
        grid=g;
    }

  
    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public int getCellSize() { return cellSize; }
    public int getSpeed() { return speed; }
    public int getIteration() { return iteration; }
    public GameStructure getGrid() {return grid;}

    public void setRows(int rows) { this.rows = rows; }
    public void setCols(int cols) { this.cols = cols; }
    public void setCellSize(int cellSize) { this.cellSize = cellSize; }
    public void setSpeed(int speed) { this.speed = speed; }
    public void setIteration(int it) { iteration = it; }

    public  void incrementIteration() {
        iteration++;
    }

    public void resetIteration() {
        iteration = 0;
    }
}
