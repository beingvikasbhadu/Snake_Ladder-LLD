package board;

import java.util.ArrayList;
import java.util.List;

public class Board {
    Cell[][] cells;
    int size;

    public Board(int size)
    {
        this.size=size;
        this.cells=new Cell[size][size];
       for(int i=0;i<size;i++) {

           for (int j = 0; j < size; j++) {
               Cell cell = new Cell();
               this.cells[i][j]=cell;
           }
       }
    }

    public Cell[][] getCells() {
        return cells;
    }

    public void setCells(Cell[][] cells) {
        this.cells = cells;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
