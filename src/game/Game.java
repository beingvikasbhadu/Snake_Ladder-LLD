package game;

import board.Board;
import board.Dice;
import board.Jump;
import board.Player;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import static java.util.Collections.min;

public class Game {
    Dice dice;
    Board board;
    Deque<Player> players;
    Player winner=null;

    public Game(Integer diceCount, Integer numberOfPlayer, Integer size,Integer numberOfSnakes, Integer numberOfLadder)
    {
       this.dice=new Dice(diceCount);
       this.board=new Board(size);

       // add snakes
        this.addSnakes(numberOfSnakes,size);
        // add Ladder
        this.addLadder(numberOfLadder,size);

        // add Players
        this.addPlayers(numberOfPlayer);
    }

    public void addSnakes(Integer numberOfSnakes,Integer size)
    {
        while(numberOfSnakes>0)
        {
            int startPosition= ThreadLocalRandom.current().nextInt(0,size*size-1);
            int endPosition=ThreadLocalRandom.current().nextInt(0,size*size-1);
            int rStart=startPosition/size;
            int cStart=startPosition%size;
            int rEnd=endPosition/size;
            int cEnd=endPosition%size;


            // first check if this cell is empty && if it is feasible to be snake
            if(board.getCells()[rStart][cStart].getJump()==null && startPosition > endPosition)
            {
                Jump snake=new Jump(startPosition,endPosition);
                board.getCells()[rStart][cStart].setJump(snake);
                numberOfSnakes--;
            }

        }
    }

    public void addLadder(Integer numberOfLadder,Integer size)
    {
        while(numberOfLadder>0)
        {
            int startPosition= ThreadLocalRandom.current().nextInt(0,size*size-1);
            int endPosition=ThreadLocalRandom.current().nextInt(0,size*size-1);
            int rStart=startPosition/size;
            int cStart=startPosition%size;
            int rEnd=endPosition/size;
            int cEnd=endPosition%size;


            // first check if this cell is empty && if it is feasible to be snake
            if(board.getCells()[rStart][cStart].getJump()==null && startPosition < endPosition)
            {
                Jump ladder=new Jump(startPosition,endPosition);
                board.getCells()[rStart][cStart].setJump(ladder);
                numberOfLadder--;
            }

        }
    }

    public void addPlayers(Integer numberOfPlayer)
    {
        this.players=new ArrayDeque<>();
        while(numberOfPlayer>0)
        {
            Player player= new Player();
            this.players.add(player);
            numberOfPlayer--;
        }
    }

    public void start()
    {

        while(winner==null)
        {
            // turn
            Player player=whichPlayerTurn();
            System.out.println("turn:"+player);

            // roll
            Integer value=dice.rollDice();
            System.out.println("Dice Roll value:"+value);


            // move
            System.out.println("current position:"+player.getCurrentPosition());
            movePlayer(player,value);

            System.out.println("final position after move:"+player.getCurrentPosition());

            // check win or not
            if(isWin(player))
                winner=player;

        }
        System.out.println("winner:"+winner);
    }

    public Player whichPlayerTurn()
    {
        Player currentPlayer=players.getFirst();
        players.removeFirst();
        players.addLast(currentPlayer);
        return currentPlayer;
    }

    public void movePlayer(Player player, Integer value)
    {
        int size=board.getSize();

        int finalPosition=Math.min(player.getCurrentPosition()+value,99);
        int r=finalPosition/size;
        int c=finalPosition%size;

        Jump isJump=board.getCells()[r][c].getJump();

        if(isJump!=null)
        {
            System.out.println("yes here is jump:"+isJump);
            finalPosition=isJump.getEndPosition();
        }

        player.setCurrentPosition(finalPosition);

    }

    public Boolean isWin(Player player)
    {
     int position=player.getCurrentPosition();
     Integer size=board.getSize();
        return position >= size * size - 1;
    }


}
