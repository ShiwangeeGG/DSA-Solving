import java.util.*;

public class arraysReverse{
    public static void reverse(int numbers[]){
        int first=0; int last=numbers.length-1;

        while(first<last){
            // basic code for swapping
            int temp = numbers[last];
            numbers[last]=numbers[first];
            numbers[first]=temp;

            first++;
            last--;
        }
    }

    public static void main (String args[]){
        int numbers[]={ 2,3,4,5,6,7};

        reverse(numbers);
        for (int i=0; i< numbers.length ; i++){
            System.out.print(numbers[i]+" ");

        }
        System.out.println();
    }
    
}