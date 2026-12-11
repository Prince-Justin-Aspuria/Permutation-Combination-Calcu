/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CalcuBackEnd;

/**
 *
 * @author justi
 */
public class SolGen {
    public String[] CombWOrepSolGen(int n, int r){
        String[] solution = new String[5];
        solution[0] = "C("+n+","+r+") = "+n+"! / ("+r+"!("+n+"-"+r+")!)";
        solution[1] = "       = "+n+"! / ("+r+"!("+(n-r)+")!)";
        solution[2] = "       = "+n+"! / ("+r+"!("+n+"-"+r+")!)";
        solution[3] = "       = "+n+"! / ("+r+"!("+n+"-"+r+")!)";
        solution[4] = "       = "+n+"! / ("+r+"!("+n+"-"+r+")!)";
        
        
        
        return solution;
    }
}
