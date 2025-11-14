package edu.codinginterviewpatterns.ch1.twopointers;

import java.util.Arrays;

public class PairSumSorted {

    static void main() {
        System.out.println(Arrays.toString(bruteForce(1, new int[]{-5, -2, 3, 4, 6})));
    }

    static int[] bruteForce(int target, int[] numbers){
        var i = 0;
        var j = 1;
        while(i < numbers.length - 1){
            while (j < numbers.length){
                if(numbers[i] + numbers[j] == target){
                    return new int[]{i,j};
                }
                j++;
            }
            i++;
            j = i + 1;
        }
        return new int[0];
    }

    static int[] twoPointersInwardTraversal(int target, int[] numbers){
        var i = 0;
        var j = numbers.length -1;

        while(i < j){
            var sum = numbers[i] + numbers[j];
            if(sum < target){
                i++;
            } else if (sum > target) {
                j--;
            }
            else{
                return new int[]{i,j};
            }
        }
        return new int[0];
    }
}
