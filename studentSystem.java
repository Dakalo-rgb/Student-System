import java.util.Scanner;

public class studentSystem{
    
    static Scanner input = new Scanner(System.in);
    static int[] marks = new int[5];
    static String[] names = new String[5];

    public static void main(String[] args){
  
        for(int i=0; i<names.length; i++){
            System.out.println("Enter your name : ");
            names[i] = input.nextLine();
        }

        for(int i=0 ; i < marks.length; i++){
            System.out.print("Enter your Marks");
            marks[i] = input.nextInt();
        }

        for(int i = 0; i < names.length; i++){
            System.out.print("Your name is :" + names[i] + " Your Marks are " + marks[i] + "\n");
        }

    }



}