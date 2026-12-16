package obj3;

public class Connect4 {
    public static void main(String[] args){


    }
}

class Player{
    private int color;
    private String name;

}

class Game{
    private int size = 8;
    private int[][] board;

    public Game (int size){
        this.size = size;
        board = new int[size][size];
    }

    public Game (){
        board = new int[size][size];
    }

    public boolean playToken(int column, int color){

        return true;
    }

}

class Match{

}