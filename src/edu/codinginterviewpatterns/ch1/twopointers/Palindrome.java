package edu.codinginterviewpatterns.ch1.twopointers;

import java.util.List;
import java.util.stream.IntStream;

public class Palindrome {

    static void main() {
        System.out.println(isPalindrome("a3n7otarala rato7n3a"));
    }

    static boolean isPalindrome(String input){
        char[] chars = input.toCharArray();
        int i = 0;
        int j = chars.length - 1;

        while(i < j){
            while( !Character.isLetterOrDigit(chars[i]) && i < j){
                i++;
            }
            while( !Character.isLetterOrDigit(chars[j]) && i < j){
                j--;
            }
            if(chars[i] != chars[j]){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    static boolean isPalindrome2(String input){
        char[] chars = input.toCharArray();

        List<Character> filtered = IntStream.range(0, chars.length)
                .mapToObj(c -> chars[c])
                .filter(Palindrome::isLetterOrDigit)
                .toList();

        int i = 0;
        int j = filtered.size() - 1;
        while(i < j){
            if(filtered.get(i) != filtered.get(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    static boolean isPalindrome3(String input){
        char[] chars = input.toCharArray();
        int i = 0;
        int j = chars.length - 1;

        while(i < j){
            while(i < j && !isLetterOrDigit(chars[i])){
                i++;
            }
            while(i < j && !isLetterOrDigit(chars[j])){
                j--;
            }
            if(chars[i] != chars[j]){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    private static boolean isLetterOrDigit(char c){
        return isLetter(c) || isDigit(c);
    }

    private static boolean isLetter(char c){
        return (c > 64 && c < 123);
    }

    private static boolean isDigit(char c){
        return c > 47 && c < 58;
    }
}
