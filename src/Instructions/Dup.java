package Instructions;

import Values.Value;
import com.StackMachine;

public enum Dup implements Instruction {
    INSTANCE;

    @Override
    public void execute(StackMachine sm) {
        Value v = sm.peek();
        sm.push(v);
    }
    @Override
    public String toString(){
        return "Dup";
    }
}