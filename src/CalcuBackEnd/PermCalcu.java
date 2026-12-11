/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CalcuBackEnd;

import java.util.*;

/**
 *
 * @author justi
 */
public class PermCalcu {
    private int n;
    private int r;
    
    
    public static int permWOrep(int n, int r){        
        return (factorialCalcu.factorial(n)/factorialCalcu.factorial(n-r));
    }
    public static int permWrep(int n, int r){        
        int intResult = (int) Math.pow(n, r);
        return intResult;
    }
}
