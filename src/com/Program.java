package com;


import java.util.ArrayList;
import java.util.List;
import Instructions.Instruction;

public class Program {
    private final ArrayList<Instruction> instructions;
    public Program(List<Instruction> instructions) {
        this.instructions = new ArrayList<>(instructions);
    }
    public List<Instruction> getInstructions() {
        return instructions;
    }
    public Instruction getInstruction(int pc) {
        return instructions.get(pc);
    }
    public int getSize() {
        return instructions.size();
    }
}
