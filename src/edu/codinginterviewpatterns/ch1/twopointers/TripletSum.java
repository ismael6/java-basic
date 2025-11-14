package edu.codinginterviewpatterns.ch1.twopointers;

import java.util.*;

public class TripletSum {

    static void main() {
        System.out.println(bruteForce(new int[]{0, -1, 2, -3, 1}));
    }

    static Set<List<Integer>> bruteForce(int[] values){
        Set<List<Integer>> results = new HashSet<>();
        var i = 0;
        while(i < values.length - 2){
            var j = i + 1;
            while (j < values.length - 1) {
                var k = i + 2;
                while(k < values.length){
                    if(values[i] + values[j] + values[k] == 0){
                        var result = Arrays.asList(values[i], values[j], values[k]);
                        result.sort(Integer::compareTo);
                        results.add(result);
                    }
                    k++;
                }
                j++;
            }
            i++;
        }
        return results;
    }

    static Set<List<Integer>> twoPointersInwardWindow(int[] values){
        Set<List<Integer>> results = new HashSet<>();
        Arrays.sort(values);
        var i = 0;
        while(i < values.length - 2){
            var pairSum = twoPointersInwardTraversal(-values[i], Arrays.copyOfRange(values, i+1, values.length));
            if(pairSum.length == 2){
                var result = Arrays.asList(values[i], pairSum[0], pairSum[1]);
                result.sort(Integer::compareTo);
                results.add(result);
            }
            i++;
        }
        return results;
    }

    private static int[] twoPointersInwardTraversal(int target, int[] numbers){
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
                return new int[]{numbers[i], numbers[j]};
            }
        }
        return new int[0];
    }
}
