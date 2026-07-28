 import java.util.*;

//Bubble sort 
 public class basicSorting{
    public static void BubbleSort(int array[]){
        for (int turn =0; turn<array.length-1 ; turn++){
            for(int j =0; j< array.length-1-turn; j++){
                //swap
                if (array[j]>array[j+1]){
                    int temp = array[j];
                array[j]= array[j+1];
                array[j+1]= temp;
                }
                
            }
        }
    }
    public static void printArray(int array[]){
        for (int i=0; i<array.length;i++){
            System.out.print(array[i]+" ");

        }
        System.out.println();
        
    }
    //Selection sort 
    public static void SelectionSort(int array[]){
        for (int i = 0; i<array.length-1; i++){
            //minposition is the current no.
            int minPosition = i;
            for (int j= i+1; j<array.length ;j++){
                if(array[minPosition]>array[j]){
                    minPosition = j;
                }
            }
            //swap
            int temp = array[minPosition];
            array[minPosition]= array[i];
            array[i]= temp;
        }
    }

    //Insertion sort
    public static void InsertionSort(int array[]){
        for (int i = 1;i< array.length;i++){
            int current = array[i];
            int previous= i-1;
            //finding the correct position to insert
            while(previous >=0 && array[previous] > current){
                array[previous+1]= array[previous];
                previous--;
            }
            //performing insertion
            array[previous+1] = current;
        }
    }
    public static void main (String args[]){
        int array[]={ 5,4,1,3,2};
        InsertionSort(array);
        printArray(array);
    }
 }