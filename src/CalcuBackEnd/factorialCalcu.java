/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CalcuBackEnd;

/**
 *
 * @author justi
 */
public class factorialCalcu {
    private static int x;
    
    public static int factorial(int x){
        if(x==0){
            return 1;
        }else if(x>1){
            return x*factorial(x-1);
        } else{
            return 1;
        }
    }
}
