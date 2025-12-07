package board;

import java.util.UUID;

public class Player {
    String id= UUID.randomUUID().toString();
    int currentPosition=0;


    public int getCurrentPosition() {
        return currentPosition;
    }

    public void setCurrentPosition(int currentPosition) {
        this.currentPosition = currentPosition;
    }

    @Override
    public String toString() {
        return "Player{" +
                "id='" + id + '\'' +
                ", currentPosition=" + currentPosition +
                '}';
    }
}
