package Instructions;

import com.StackMachine;

public enum Pop implements Instruction {
    INSTANCE;

    @Override
    public void execute(StackMachine sm) {
        sm.pop();
    }
    @Override
    public String toString(){
        return "Pop";
    }
}