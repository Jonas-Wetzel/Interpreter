package Instructions;

import com.Program;
import com.StackMachine;

import java.util.Map;

public record FunctionLabel(String functionName) implements Instruction {
    @Override
    public void execute(StackMachine sm) {
        return;
    }
    @Override
    public void collectLabels(int index, Program p,
                              Map<String,Integer> labelMap,
                              Map<String,Integer> funcMap){
        funcMap.put(this.functionName, index);
    }
}