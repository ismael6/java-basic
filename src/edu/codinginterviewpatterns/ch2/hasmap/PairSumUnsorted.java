package edu.codinginterviewpatterns.ch2.hasmap;

import java.util.*;

public class PairSumUnsorted {

    static void main() {
        System.out.println(Arrays.toString(m2(8, 4, 30, 4, 1, 5, 2)));
    }

    static int[] m1(int target, int... nums){
        Map<Integer, Integer> map = new HashMap();
        int i = 0;
        while(i < nums.length){
            map.put(nums[i], i);
            i = i + 1;
        }
        i = 0;

        while(i < nums.length){
            if(target / 2 == nums[i]){
                i++;
                continue;
            }
            int required = target - nums[i];
            if(map.containsKey(required)){
                return new int[]{i, map.get(required)};
            }
            i = i + 1;
        }
        return new int[]{-1, -1};
    }

    static int[] m2(int target, int... nums){
        Map<Integer, Integer> map = new HashMap();
        int i = 0;
        while(i < nums.length){
            if(target / 2 == nums[i]){
                i++;
                continue;
            }
            int required = target - nums[i];
            if(map.containsKey(required)){
                return new int[]{i, map.get(required)};
            }
            map.put(nums[i], i);
            i = i + 1;
        }
        return new int[]{-1, -1};
    }
}
