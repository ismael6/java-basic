package edu.codinginterviewpatterns.ch1.twopointers;

import java.util.Arrays;

public class Container {

    static void main() {
        System.out.println(twoPointers(2,7,8000,300,4));
    }

    static int bruteForce(int... nums){
        int i = 0;
        int largest = 0;
        while(i < nums.length -1){
            int j = i + 1;
            while(j < nums.length){
                int current = getSmaller(nums[i], nums[j]) * (j - i);
                if(current > largest){
                    System.out.println(i+" ; " +j + " = " + current);
                    largest = current;
                }
                j++;
            }
            i ++;
        }
        return largest;
    }

    static int twoPointers(int... nums){
        int largest = 0;
        int i = 0;
        int j = nums.length - 1;

        while(i < j){
            int current = getSmaller(nums[i], nums[j]) * (j - i);
            if(current > largest){
                System.out.println(i+" ; " +j + " = " + current);
                largest = current;
            }
            if(nums[i] < nums[j]){
                i ++;
            } else if(nums[i] > nums[j]){
                j --;
            } else {
                i ++;
                j --;
            }
        }
        return largest;
    }

    static int getSmaller(Integer... n){
        return Arrays.stream(n).min(Integer::compareTo).orElse(0);
    }
}
