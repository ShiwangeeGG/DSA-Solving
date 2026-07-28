//Dsa Sheet Sum: 22

import java.util.*;

public class trappedRainwater{
    public static int arraytRW(int height[]){
        //LeftMax Boundary -> array/auxillary array
        int n = height.length;
        int leftMax []= new int [n];
        leftMax[0]= height[0];

        for (int i = 1; i<n; i++){
            leftMax[i]= Math.max(height[i],leftMax[i-1]);
            //leftmax = max(ht,leftmax)
        }

        //RightMax Boundary -> array
        int rightMax [] = new int [n];
        rightMax[n-1]= height[n-1];

        for (int i = n-2 ; i>=0 ; i--){
            rightMax[i]= Math.max(height[i], rightMax[i+1]);
            //rightmax = max(ht,rightmax)
        }

        //loop
        int trappedWater=0;
        for(int i=0;i<n; i++){
            //waterlevel= min(leftmax;rightmax)
            int waterlevel= Math.min(leftMax[i],rightMax[i]);

            //trappedwater = (waterlevel - height )* width here width =1
            trappedWater +=waterlevel - height[i];
        }
        return trappedWater;
    }
    public static void main(String args[]){
        int height[]= {4,2,0,6,3,2,5};
        System.out.println("The value of trapped rain Water is: " + arraytRW(height));
    }

}

