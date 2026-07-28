import java.util.*;

// marks: basic using arrays
// public class arrays{
//     public static void main(String args[]) {
//         int marks[] = new int [100];
        
//         Scanner sc = new Scanner(System.in);

//         //inputing values for arrays 
//         //here staoring them index wise
        
//         marks[0] = sc.nextInt();
//         marks[1] = sc.nextInt();
//         marks[2] = sc.nextInt();

//         System.out.println("physics marks:" +marks[0]);
//         System.out.println("chemistry marks:" +marks[1]);
//         System.out.println("maths marks:" +marks[2]);
        
//         //to calculate length of an array use -: .length
//         System.out.println("lenth of the array is :" +marks.length);    }
// }



// basic marks calculation prob
// import java.util.*;

// public class arrays{
//     public static void update(int marks[]){
//         for (int i=0; i<marks.length; i++){
//             marks[i]=marks[i]+1;        
//         }
//     }    
//     public static void main(String args[]){
//         int marks[]={97,98,99};
//         update(marks);
        
//         for (int i=0;i<marks.length; i++ ){
//             System.out.print(marks[i]+" ");
//         }

//         System.out.println();

//     }
// }


// Linear Serach 
// finding the index from the qiven array the key=10

// public class arrays{

//     public static int linearSearch (int numbers[],int key){
//         for (int i=0; i<numbers.length; i++){
//             if (numbers[i]==key){
//                 return -1;
//             }
//         }

//     }
//     public static void main(String args[]){
//         int numbers[]= {2,4,6,8,10,12,14,16};
//         int key=10;

//         int index = linearSearch(numbers, key);
//         if (index==-1){
//             System.out.println("Not found");
//         }else{
//             System.out.println("key is at index: " + index);
//         }

    

//     }

// }



// Finding the largest number
public class arrays{
    public static int Largestnum(int numbers[]){
        int largest= Integer.MIN_VALUE; // used for - infinity
        int smallest = Integer.MAX_VALUE;

        for(int i=0; i<numbers.length; i++){
            if(largest<numbers[i]){
                largest=numbers[i];
            }
            if(smallest>numbers[i]){
                smallest=numbers[i];
            }

        }
        System.out.println("The largest value is:" + smallest);
        return largest;
    }

    public static void main(String args[]){
        int numbers[] ={ 1,2,3,4,5,6,7,8,9};

        System.out.println("The largest number is: "+ Largestnum(numbers));

    }
}