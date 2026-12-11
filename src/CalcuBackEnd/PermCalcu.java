/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CalcuBackEnd;

import java.math.BigInteger;

/**
 *
 * @author justi
 */
public class PermCalcu {
    public static BigInteger permWOrep(int n, int r) {
        
        if (n>999||r>999) {
            throw new IllegalArgumentException(
                "Invalid values. Make sure 0<n<1000 and 0<r<1000"
            );
        }
        
        if (n < 0 || r < 0 || r > n) {
            throw new IllegalArgumentException(
                "Invalid values. Make sure n >= r >= 0."
            );
        }
        
        BigInteger result = BigInteger.ONE;

        for (int i = 0; i < r; i++) {
            result = result.multiply(
                BigInteger.valueOf(n - i)
            );
        }

        return result;
    }

    public static BigInteger permWrep(int n, int r) {

        if (n > 999 || r > 999) {
            throw new IllegalArgumentException(
                "Invalid values. Make sure 0 <= n <= 999 and 0 <= r <= 999."
            );
        }

        if (n < 0 || r < 0) {
            throw new IllegalArgumentException(
                "Invalid values. Make sure n >= 0 and r >= 0."
            );
        }

        return BigInteger.valueOf(n).pow(r);
    }
    
}
