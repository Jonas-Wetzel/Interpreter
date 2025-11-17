package Instructions;

import com.StackMachine;

public record Jump(String labelName) implements Instruction {
    @Override
    public void execute(StackMachine sm) {
        sm.jump(labelName);
    }
}