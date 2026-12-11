/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CalcuBackEnd;

/**
 *
 * @author justi
 */
public class CombCalcu {
    private int n;
    private int r;
    
    
    public static int combWOrep(int n, int r){        
        return (factorialCalcu.factorial(n)/(factorialCalcu.factorial(r)*factorialCalcu.factorial(n-r)));
    }
    public static int combWrep(int n, int r){        
        return (factorialCalcu.factorial(n+r-1)/(factorialCalcu.factorial(r)*factorialCalcu.factorial(n-1)));
    }
}
