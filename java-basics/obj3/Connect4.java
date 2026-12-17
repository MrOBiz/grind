package obj3;

import java.util.Scanner;

public class Connect4 {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        Game g = new Game();
        Human h = new Human(1, "Drew");
        Computer c = new Computer(2, "Alex");
        Match m = new Match(h, c, g);

        m.play();
    }
}

class Player{
    private int color;
    private String name;

    public Player(int color, String name){
        this.color = color;
        this.name = name;
    }

    public void play(Game game){}

    public int getColor(){
        return color;
    }

    public String getName(){
        return name;
    }

}

class Human extends Player{
    public Human(int color, String name){
        super(color, name);
    }

    @Override
    public void play(Game game){
        int column;

        game.printBoard();

        do {
            do {
                System.out.println(getName() + " choose a column: ");
                column = Connect4.sc.nextInt() - 1;
            } while (column < 0 || column > game.getSize() -1);
        }while(!game.playToken(column, getColor()));
    }
}

class Computer extends Player{
    public Computer(int color, String name){
        super(color, name);
    }

    @Override
    public void play(Game game){
        for(int i = 0; i < game.getSize(); i++){
            if(game.playToken(i, getColor())) break;
        }
    }
}

class Game {
    private int size = 8;
    private int[][] board;

    public Game() {
        this(8);
    }

    public Game(int size) {
        this.size = size;
        board = new int[size][size];
    }

    public int getSize(){
        return size;
    }

    public boolean playToken(int column, int color) {
        if (board[0][column] != 0) {
            System.out.println("COLUMN " + (column + 1) + " FULL!");
            return false;
        }

        for (int i = 0; i < size; i++) {
            if (board[size - 1 - i][column] == 0) {
                board[size - 1 - i][column] = color;
                break;
            }
        }
        return true;
    }

    public boolean seek4(){
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                if(board[i][j] != 0 && j < (size-3)) {
                    if (board[i][j] == board[i][j + 1]
                            && board[i][j] == board[i][j + 2]
                            && board[i][j] == board[i][j + 3]) {
                        return true;
                    }
                }
                if(board[i][j] != 0 && i < (size-3)){
                    if(board[i][j] == board[i+1][j]
                            && board[i][j] == board[i+2][j]
                            && board[i][j] == board[i+3][j]){
                        return true;
                    }
                }
                if(board[i][j] != 0 && i < (size-3) && j < (size-3)){
                    if(board[i][j] == board[i+1][j+1]
                            && board[i][j] == board[i+2][j+2]
                            && board[i][j] == board[i+3][j+3]){
                        return true;
                    }
                }
                if(board[i][j] != 0 && i < (size-3) && j >= 3){
                    if(board[i][j] == board[i+1][j-1]
                            && board[i][j] == board[i+2][j-2]
                            && board[i][j] == board[i+3][j-3]){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void printBoard(){
        for(int l = 0; l < size; l++){
            System.out.print("==");
        }

        System.out.println();

        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                if(board[i][j] == 0){
                    System.out.print("* ");
                }else if(board[i][j] == 1){
                    System.out.print("O ");
                }else if(board[i][j] == 2){
                    System.out.print("X ");
                }
            }
            System.out.println();
        }

        for(int k = 0; k < size; k++){
            System.out.print((k+1) + " ");
        }

        System.out.println();

        for(int l = 0; l < size; l++){
            System.out.print("==");
        }

        System.out.println();
    }

    public boolean isFull(){
        for(int i = 0; i < size; i++){
            if(board[0][i] == 0) return false;
        }
        return true;
    }
}

class Match{
    private Human human;
    private Computer computer;
    private Game game;

    public Match(Human human, Computer computer, Game game){
        this.human = human;
        this.computer = computer;
        this.game = game;
    }

    public void play(){
        while(true){
            computer.play(game);
            if(game.seek4()){
                System.out.println("COMPUTER WINS!");
                break;
            }
            if(game.isFull()){
                System.out.println("IT'S A DRAW!");
                break;
            }

            human.play(game);
            if(game.seek4()){
                System.out.println(human.getName() + " WINS!");
                break;
            }
            if(game.isFull()){
                System.out.println("IT'S A DRAW!");
                break;
            }
        }
    }
}
