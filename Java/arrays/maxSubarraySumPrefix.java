import java.util.*;

public class maxSubarraySumPrefix{
    public static void PrefixSum(int numbers[]){
        int currentSum=0;
        int maxSum= Integer.MIN_VALUE;
        int prefix[] = new int [numbers.length];

        prefix[0]=numbers[0];

        for (int i=1; i<prefix.length ; i++){
            prefix[i] = prefix [i-1]+ numbers[i];
        }
        for (int i=0; i< numbers.length; i++){
            int start = i;
            for (int j=i; j< numbers.length; j++){
                int end =j;
                currentSum= start ==0 ? prefix[end]: prefix[end]-prefix[start -1];
                
                if (maxSum< currentSum){
                    maxSum = currentSum;
                }
            }
        }System.out.println(" The max sum is: " + maxSum);
    }

    public static void main (String args[]){
        int numbers[] = {1,-2,6,-1,3};
         PrefixSum(numbers);
    }
}


// // explaination
// This code finds the **Maximum Subarray Sum** (the largest sum of a contiguous slice of numbers) using a smart technique called the **Prefix Sum**.

// This method is faster than the "Brute Force" method we discussed earlier because it calculates the sum of a subarray instantly using a formula, rather than adding up numbers one by one every single time.

// Here is the line-by-line explanation in simple terms.

// ---

// ### Part 1: Setting the Stage

// ```java
// public static void PrefixSum(int numbers[]){
//     int currentSum = 0;
//     int maxSum = Integer.MIN_VALUE;
//     int prefix[] = new int [numbers.length];

// ```

// * **`int currentSum = 0;`**: A temporary variable to hold the sum of the specific slice (subarray) we are looking at right now.
// * **`int maxSum = Integer.MIN_VALUE;`**: We start the "champion" score at the lowest possible number. This ensures that the first real sum we calculate will immediately become the new champion.
// * **`int prefix[] = ...`**: We create a **new array** called `prefix` with the same size as our input array. This will store our "running totals."

// ---

// ### Part 2: Calculating the "Running Totals" (Prefix Array)

// This is the most important part of this code. A "Prefix Sum" at index `i` is the sum of everything from the start (index 0) up to index `i`.

// ```java
// prefix[0] = numbers[0];

// ```

// * **Line 9:** We manually copy the first number. The sum of "just the first number" is simply the number itself.

// ```java
// for (int i = 1; i < prefix.length; i++) {
//     prefix[i] = prefix[i - 1] + numbers[i];
// }

// ```

// * **The Logic:** We loop through the rest of the array.
// * **The Formula (`prefix[i-1] + numbers[i]`):** To find the running total at the current spot, we take the **total so far** (from the previous spot) and **add the new number**.
// * *Example:* If `numbers` is `[1, -2, 6]`:
// * `prefix[0]` = **1**
// * `prefix[1]` = 1 + (-2) = **-1**
// * `prefix[2]` = -1 + 6 = **5**



// ---

// ### Part 3: The Loops (Finding the Answer)

// Now that we have our `prefix` array cheat sheet, we can find sums very fast.

// ```java
// for (int i = 0; i < numbers.length; i++) {
//     int start = i;
//     for (int j = i; j < numbers.length; j++) {
//         int end = j;

// ```

// * **Outer Loop (`i`):** Picks the **Start** point of the subarray.
// * **Inner Loop (`j`):** Picks the **End** point of the subarray.

// ---

// ### Part 4: The Magic Formula

// This is where the math magic happens. We calculate the sum of the subarray from `start` to `end` in one step.

// ```java
// currentSum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];

// ```

// * **Logic:** This line uses a "Ternary Operator" (a shortcut for if-else).
// * **Case 1 (`start == 0`):** If the subarray starts at the very beginning, the answer is just `prefix[end]`.
// * **Case 2 (`start > 0`):** If the subarray starts in the middle (e.g., from index 2 to 4), we want the sum of that chunk.
// * We take the sum of the **whole** line up to `end` (`prefix[end]`).
// * We **subtract** the part we don't want (everything coming before `start`, which is `prefix[start - 1]`).





// **Analogy:** Imagine a measuring tape. If you want to know the distance between the 20cm mark and the 50cm mark, you don't remeasure the space in between. You just do **50 - 20**. That is exactly what `prefix[end] - prefix[start-1]` does.

// ---

// ### Part 5: Updating the Champion

// ```java
// if (maxSum < currentSum) {
//     maxSum = currentSum;
// }

// ```

// * We compare the sum we just calculated (`currentSum`) with our current record holder (`maxSum`).
// * If the new sum is bigger, it becomes the new `maxSum`.

// ---

// ### Part 6: The Main Method

// ```java
// public static void main (String args[]){
//     int numbers[] = {1,-2,6,-1,3};
//     PrefixSum(numbers);
// }

// ```

// * This creates the array and calls your function.
// * **Execution for `{1, -2, 6, -1, 3}`:**
// * The code will eventually check the subarray `[6, -1, 3]`.
// * It calculates the sum (8).
// * It finds that 8 is the largest possible sum in this list.
// * It prints: `"The max sum is: 8"`.