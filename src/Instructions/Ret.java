package Instructions;

import Exceptions.TypeError;
import Values.IntValue;
import Values.Value;
import com.StackMachine;

public enum Ret implements Instruction {
    INSTANCE;
    @Override
    public void execute(StackMachine sm) {
        sm.ret();
    }
    @Override
    public String toString(){
        return "Ret";
    }
}