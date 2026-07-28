package Assignments;
import java.util.*;

public class q1{
    public static boolean distinctElements(int nums[]){
        int initial = Integer.MAX_VALUE;
        for(int i=0; i<nums.length ; i++){
            for(int j = i+1; j<nums.length; j++){
                if (nums[i]== nums [j]){
                    return true;
            }
        }
    }
    return false;
 }
    public static void main(String args[]){
        int nums [] ={ 1, 2, 3, 4};
        System.out.println(distinctElements(nums));

    }
}
