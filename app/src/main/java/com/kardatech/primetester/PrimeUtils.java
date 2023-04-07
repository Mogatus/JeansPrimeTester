package com.kardatech.primetester;

import java.util.ArrayList;

public class PrimeUtils {

    enum Algorithm {
        SoE_Int,
        SoE_Unbounded
    }

    public static boolean isPrime(Long input, Algorithm algorithm) throws Exception {
        switch (algorithm) {
            case SoE_Int: return isPrimeSoEInt(input);
            case SoE_Unbounded: break;
            default: throw new Exception("Algorithm not yet implemented");
        }
        return false;
    }

    private static boolean isPrimeSoEInt(Long input) throws Exception {
        int intInput = checkInput(input);

        // Create sieve with Primes
        boolean[] sieve = createSieve(intInput);

        return !sieve[intInput];
    }

    /** return an boolean array with all numbers from 0 to end.
     * if num is a prime number, then sieve[num] is set to false
     * if num is no prime number, then sieve[num] is set to true
     */
    private static boolean[] createSieve(int end) {
        // Create sieve with Primes
        boolean[] sieve = new boolean[end+1];

        sieve[0] = true; // 0 is not a prime
        sieve[1] = true; // 1 is not a prime

        for (int i=2; i < Math.sqrt(end); i++) {
            if (!sieve[i]) {
                for (int j = i*i; j <= end; j = j+i) {
                    sieve[j] = true;
                }
            }
        }
        return sieve;
    }

    public static String getPrimesBetween(Long start, Long end) throws Exception {
        int startInt = checkInput(start);
        int endInt = checkInput(end);
        boolean[] sieve = createSieve(endInt);
        String back = "";
        for (int i=startInt; i<endInt; i++) {
            if (!sieve[i]) {
                if (i>startInt) {
                    back += ", ";
                }
                back += i;
            }
        }
        return back;
    }

    public static Integer[] getPrimePalindromesBetween(Long start, Long end) throws Exception {
        int startInt = checkInput(start);
        int endInt = checkInput(end);
        boolean[] sieve = createSieve(endInt);
        ArrayList<Integer> tmp = new ArrayList<Integer>();
        for (int i=startInt; i<endInt; i++) {
            if (!sieve[i]) {
                if (isPalindrome(i)) {
                    tmp.add(Integer.valueOf(i));
                }
            }
        }
        Integer[] back = new Integer[tmp.size()];
        return tmp.toArray(back);
    }

    private static int checkInput(Long input) throws Exception {
        if (input < 2) {
            throw new Exception("Input too small");
        }
        if (input > 99999999) {
            throw new Exception("Input too big");
        }
        return Math.toIntExact(input);
    }

    private static boolean isPalindrome(int numToTest) {
        String s = "" + numToTest;
        StringBuilder sb = new StringBuilder(s);
        String rev = sb.reverse().toString();
        if (s.equals(rev)) {
            return true;
        }
        return false;
    }

    private static boolean isPrimeSoEUnbounded(Long input) {
        return false;
    }
}
