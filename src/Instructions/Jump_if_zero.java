package Instructions;

import Exceptions.TypeError;
import Values.IntValue;
import Values.Value;
import com.StackMachine;

public record Jump_if_zero(String labelName) implements Instruction {
    @Override
    public void execute(StackMachine sm) {
        Value v = sm.peek();
        switch(v){
            case IntValue intV -> {if(intV.value() == 0) {
                sm.jump(labelName);}
            }
            default -> throw new TypeError("Expected integer on jump if zero statement but got " + v);
        }
    }
}