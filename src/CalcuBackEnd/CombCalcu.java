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
public class CombCalcu {
    private int n;
    private int r;
    
    
    public static BigInteger combWOrep(int n, int r){        
        if (n>999||r>999) {
            throw new IllegalArgumentException(
                "Invalid values. Make sure 0 <= n <= 999 and 0 <= r <= 999."
            );
        }
        if (n<0||r<0||r>n) {
            throw new IllegalArgumentException(
                "Invalid values. Make sure n >= 0 and r >= 0."
            );
        }
        return (factorialCalcu.factorial(n).divide(factorialCalcu.factorial(r).multiply(factorialCalcu.factorial(n-r))));
    }
    public static BigInteger combWrep(int n, int r){        
        if (n>999||r>999) {
            throw new IllegalArgumentException(
                "Invalid values. Make sure 0 <= n <= 999 and 0 <= r <= 999."
            );
        }
        if (n<1||r<0) {
            throw new IllegalArgumentException(
                "Invalid values. Make sure n >= 0 and r >= 0."
            );
        }
        return (factorialCalcu.factorial(n+r-1).divide(factorialCalcu.factorial(r).multiply(factorialCalcu.factorial(n-1))));
    }
}
