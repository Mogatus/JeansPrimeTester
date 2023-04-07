package com.kardatech.primetester;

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
        boolean[] removed = new boolean[intInput+1];

        removed[0] = true; // 0 is not a prime
        removed[1] = true; // 1 is not a prime

        for (int i=2; i < Math.sqrt(input); i++) {
            if (!removed[i]) {
                for (int j = i*i; j <= input; j = j+i) {
                    removed[j] = true;
                }
            }
        }

        return !removed[intInput];
    }

    private static int checkInput(Long input) throws Exception {
        if (input > 9999999) {
            throw new Exception("Input too big");
        }
        return Math.toIntExact(input);
    }

    private static boolean isPrimeSoEUnbounded(Long input) {
        return false;
    }
}
