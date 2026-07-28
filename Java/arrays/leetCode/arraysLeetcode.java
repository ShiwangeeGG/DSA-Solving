import java.util.*;

public class arraysLeetcode{
    public static void SubarraySumEqualsK( int numbers[] , int key){
        int currentSum=0;

         for (int i =0; i< numbers.length; i++){
            int start = i;

            for (int j =i; j<numbers.length; j++){
                int end= j;
                currentSum= 0;

                for (int k = start ; k<=end; k++){
                    System.out.print(numbers[k]+ " ");
                    currentSum = currentSum + numbers[k];

                    if (currentSum==key){
                        System.out.println("The subarray that equals the value of key is: " + currentSum);
                    }
                }System.out.println("");
                System.out.println(" The current total sum of the subarray is: " + currentSum);
            }
         }
    }
    
    public static void main(String args[]){
        int numbers[]={1,1,3,4,5,6,6};
        int key = 5;

        SubarraySumEqualsK(numbers,key);
    }
}