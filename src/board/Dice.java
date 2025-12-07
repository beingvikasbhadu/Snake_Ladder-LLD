package board;

import java.util.concurrent.ThreadLocalRandom;

public class Dice {
    int diceCount;
    int min;
    int max;

    public Dice(int diceCount)
    {
        this.diceCount=diceCount;
        this.min=1;
        this.max=6;
    }
    public Dice(int diceCount, int min, int max)
    {
        this.min=min;
        this.max=max;
    }

    public Integer rollDice()
    {
        int total=0;

        for(int i=0;i<this.diceCount;i++)
        {
            total+=(ThreadLocalRandom.current().nextInt(this.min,this.max+1));
        }
        return total;
    }
}
