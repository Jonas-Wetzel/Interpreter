package Instructions;

import Values.Value;
import com.StackMachine;

public enum Sub implements Instruction {
    INSTANCE;

    @Override
    public void execute(StackMachine sm) {
        Value v1 = sm.pop();
        Value v2 = sm.pop();
        sm.push(v2.sub(v1));
    }
    @Override
    public String toString(){
        return "Sub";
    }
}