import java.util.*;

public class arraysPrintpairs{
    public static void printpairs(int numbers[]){
        // for finding total pairs
        int tp = 0;

        for (int i=0; i<numbers.length; i++){
            int currentnumber = numbers[i];

            for (int j=i+1; j<numbers.length; j++){
                System.out.print("(" + currentnumber +";"+ numbers[j]+")");
                tp++;
            }System.out.println(" ");
        }System.out.println("The total number of pairs are: " + tp);
        
    }

    public static void main (String args[]){
    int numbers[]= { 2,4,6,8,10};

    printpairs(numbers);

   }
}

