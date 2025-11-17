package Instructions;

import com.Program;
import com.StackMachine;

import java.util.Map;

public record Label(String labelName) implements Instruction {
    @Override
    public void execute(StackMachine sm) {
        return;
    }
    @Override
    public void collectLabels(int index, Program p,
                              Map<String,Integer> labelMap,
                              Map<String,Integer> funcMap){
        labelMap.put(this.labelName, index);
    }
}