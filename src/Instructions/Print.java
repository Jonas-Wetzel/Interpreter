package Instructions;

import Values.Value;
import com.StackMachine;

public enum Print implements Instruction {
    INSTANCE;

    @Override
    public void execute(StackMachine sm) {
        Value v = sm.peek();
        System.out.println("Top of stack: " + v);
    }
    @Override
    public String toString(){
        return "Print";
    }
}