package Instructions;

import Values.Value;
import com.StackMachine;

public record Push(Value value) implements Instruction {
    public Push {
        if (value == null) {
            throw new IllegalArgumentException("Can't push 'null'");
        }
    }

    @Override
    public void execute(StackMachine sm) {
        sm.push(value);
    }
}
