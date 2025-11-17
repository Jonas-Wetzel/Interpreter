package Instructions;

import Values.Value;
import com.StackMachine;

public enum Add implements Instruction {
    INSTANCE;

    @Override
    public void execute(StackMachine sm) {
        Value v1 = sm.pop();
        Value v2 = sm.pop();
        sm.push(v1.add(v2));
    }
    @Override
    public String toString(){
        return "Add";
    }
}