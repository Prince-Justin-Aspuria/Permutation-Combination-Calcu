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
public class factorialCalcu {
    
    public static BigInteger factorial(int x){
        if(x==0){
            return BigInteger.ONE;
        }else if(x>1){
            return BigInteger.valueOf(x).multiply(factorial(x - 1));
        } else{
            return BigInteger.ONE;
        }
    }
}
