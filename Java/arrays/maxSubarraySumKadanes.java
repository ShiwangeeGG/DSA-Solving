public class maxSubarraySumKadanes {
    public static void KadanesAlgo( int numbers[]){
        int ms = Integer.MIN_VALUE;// max sum
        int cs = 0; // current sum

        for (int i = 0; i< numbers.length ; i++){
            cs = cs + numbers[i];

            ms= Math.max(cs,ms);

            if (cs<0){// if cs is -ve updating it to 0
                cs= 0;
            }

            
        }
        System.out.println(" the max sum is: " + ms);
    }
    
    public static void main (String args[]){
        int numbers[]={-1 ,-2, -3, -4};
        KadanesAlgo(numbers);

    }
}

// Dry Run with your Example
// Array: {-2, -3, 4, -1, -2, 1, 5, -3}
// Step,Number,cs (Current Sum) Logic,cs Value,ms (Max Sum)
// 1,-2,-2 is negative. Reset to 0.,0,0
// 2,-3,-3 is negative. Reset to 0.,0,0
// 3,4,0 + 4 = 4. Positive! Keep it.,4,4
// 4,-1,4 + (-1) = 3. Still positive.,3,4 (4 is still bigger)
// 5,-2,3 + (-2) = 1. Still positive.,1,4
// 6,1,1 + 1 = 2.,2,4
// 7,5,2 + 5 = 7. New Record!,7,7
// 8,-3,7 + (-3) = 4.,4,7

