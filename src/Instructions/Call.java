package Instructions;

import com.StackMachine;

public record Call(String functionName) implements Instruction {
    @Override
    public void execute(StackMachine sm) {
        sm.callFct(functionName);
    }
}
