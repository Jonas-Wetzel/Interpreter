package Instructions;

import com.Program;
import com.StackMachine;
import java.util.Map;

public sealed interface Instruction permits Push, Pop, Add, Sub, Mul, Swap, Dup, Print, Label, Jump, Jump_if_zero, FunctionLabel, Call, Ret {
    void execute(StackMachine sm);
    default void collectLabels(int index, Program p,
                               Map<String,Integer> labelMap,
                               Map<String,Integer> funcMap){}
}