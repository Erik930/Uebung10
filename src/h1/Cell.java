package h1;

public class Cell {

	private int indexRow;
	private int indexCol;
	private boolean alive;
	private int numLivingNeighbors;
	private boolean isAliveNextGen; 
	public int getIndexRow() {
		return indexRow;
	}
	public void setIndexRow(int indexRow) {
		this.indexRow = indexRow;
	}
	public int getIndexCol() {
		return indexCol;
	}
	public void setIndexCol(int indexCol) {
		this.indexCol = indexCol;
	}
	public boolean isAlive() {
		return alive;
	}
	public void setAlive(boolean alive) {
		this.alive = alive;
	}
	public int getNumLivingNeighbors() {
		return numLivingNeighbors;
	}
	public void setNumLivingNeighbors(int numLivingNeighbors) {
		this.numLivingNeighbors = numLivingNeighbors;
	}
	public boolean isAliveNextGen() {
		return isAliveNextGen;
	}
	public void setAliveNextGen(boolean isAliveNextGen) {
		this.isAliveNextGen = isAliveNextGen;
	}
	
	public Cell(int indexRow, int indexCol, boolean alive) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.alive = alive;
		this.numLivingNeighbors = 0;
		this.isAliveNextGen = false;
	}
	public Cell(int indexRow, int indexCol) {
		this(indexRow, indexCol, false);
	}
	
	private void decideNextStatus() {
		if(alive) {
			isAliveNextGen = (numLivingNeighbors == 2 || numLivingNeighbors == 3);
		} else {
			isAliveNextGen = (numLivingNeighbors == 3);
		}
		}
	
	public void countLivingNeighbors(Cell[][] gridArray) {
		int count = 0;
		for(int r = indexRow - 1; r <= indexRow + 1; r++) {
			for(int c = indexCol - 1; c <= indexCol + 1; c++) {
				if(r < 0 || c < 0 || r >= gridArray.length || c >= gridArray[0].length) {
					continue;
				}
				if(r == indexRow && c == indexCol) {
					continue;
				}
				if(gridArray[r][c].isAlive()) {
					count++;
				}
			}
		}
		this.numLivingNeighbors = count;
		decideNextStatus();
	}
}