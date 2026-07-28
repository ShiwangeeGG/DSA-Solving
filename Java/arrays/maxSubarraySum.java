import java.util.*;

public class maxSubarraySum{
    public static void ArraymaxSubarraySum(int numbers []){
    int currentSum=0;
    int maxSum= Integer.MIN_VALUE;

    for( int i=0; i<= numbers.length; i++ ){
        int start = i; //becoze we want to fimd for every index value

        for ( int j =i ; j<= numbers.length; j++){
            int end = j; 
            currentSum=0;

            for(int k = start ; k<= end ; k++){
                currentSum+= numbers[k];
            }System.out.println("currentSum: " + currentSum);

            if (maxSum< currentSum){
                maxSum=currentSum;
            }
        }
    }

  }

  public static void main (String args[]){
    int numbers[]={1,2,3,4,5};
    ArraymaxSubarraySum(numbers);
  }
}