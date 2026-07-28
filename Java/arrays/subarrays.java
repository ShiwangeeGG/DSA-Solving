import java.util.*;

public class subarrays{
    public static void SubArrays(int numbers[]){

        int currentSum=0;
        int maxSum= Integer.MIN_VALUE;
        int minSum=  Integer.MAX_VALUE;

        for (int i=0; i<numbers.length ; i++){
             int start = i; // current number
             for (int j=i; j<numbers.length; j++){
                int end = j;
                currentSum= 0;

                for (int k = start ; k<=end ; k++){
                    System.out.print(numbers[k]+" ");
                    currentSum = currentSum + numbers[k];
                    
                }

                // to check the mx and min value 
                    if (currentSum> maxSum){
                        maxSum=currentSum ;
                    } if (currentSum < minSum){
                        minSum = currentSum;
                    }
                System.out.println("");
                System.out.println(" The current total sum of the subarray is: " + currentSum);
                
             }
              
        }System.out.println("Total Max Sum = " + maxSum);
         System.out.println("Total Min Sum = " + minSum);
    }
    public static void main (String args[]){
        int numbers[] ={ 2,4,6,8,10};
        SubArrays(numbers);
    }

}