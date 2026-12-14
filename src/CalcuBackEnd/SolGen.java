/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CalcuBackEnd;

import java.math.BigInteger;
import calcugui.MainFrame;

/**
 *
 * @author justi
 */
public class SolGen {
    public String[] PermWOrepSolGen(int n, int r) {

        String[] solution = new String[4];

        BigInteger answer = PermCalcu.permWOrep(n, r);

        solution[0] =
            "{}^nP_r = \\frac{n!}{(n-r)!}";

        solution[1] =
            "{}^{" + n + "}P_{" + r + "} = "
            + "\\frac{" + n + "!}{(" + n + "-" + r + ")!}";

        solution[2] =
            "= \\frac{" + n + "!}{" + (n-r) + "!}";

        solution[3] =
            "= " + MainFrame.formatAnswer(answer);

        return solution;
    }
    
    public String[] PermWrepSolGen(int n, int r) {

        String[] solution = new String[3];

        BigInteger answer = PermCalcu.permWrep(n, r);

        solution[0] = "{}^nP_r = n^r";

        solution[1] = "{}^{" + n + "}P_{" + r + "} = "
                + n + "^{" + r + "}";

        solution[2] = "= " + MainFrame.formatAnswer(answer);

        return solution;
    }
    public String[] CombWOrepSolGen(int n, int r) {

        String[] solution = new String[4];

        BigInteger answer = CombCalcu.combWOrep(n, r);

        solution[0] =
            "{}^nC_r = \\frac{n!}{r!(n-r)!}";

        solution[1] =
            "{}^{" + n + "}C_{" + r + "} = "
            + "\\frac{" + n + "!}{" + r + "!(" + n + "-" + r + ")!}";

        solution[2] =
            "= \\frac{" + n + "!}{" + r + "!(" + (n-r) + ")!}";

        solution[3] =
            "= " + MainFrame.formatAnswer(answer);

        return solution;
    }
    public String[] CombWrepSolGen(int n, int r) {

        String[] solution = new String[4];

        BigInteger answer = CombCalcu.combWrep(n, r);

        solution[0] =
            "{}^nC_r = \\frac{(n+r-1)!}{r!(n-1)!}";

        solution[1] =
            "{}^{" + n + "}C_{" + r + "} = "
            + "\\frac{(" + n + "+" + r + "-1)!}{" + r + "!(" + n + "-1)!}";

        solution[2] =
            "= \\frac{" + (n+r-1) + "!}{" + r + "!(" + (n-1) + ")!}";

        solution[3] =
            "= " + MainFrame.formatAnswer(answer);

        return solution;
    }
}
