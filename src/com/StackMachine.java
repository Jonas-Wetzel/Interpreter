package com;

import Exceptions.IllegalCallException;
import Exceptions.IllegalJumpException;
import Exceptions.StackEmptyException;
import Values.Value;
import Instructions.*;

import java.util.*;

public class StackMachine {

    ArrayDeque<Value> dataStack;
    ArrayDeque<Integer> callStack;
    int PC;
    Map<String, Integer> labelMap; // label -> to code line of label
    Map<String, Integer> functionMap;

    public StackMachine() {
        dataStack = new ArrayDeque<>();
        PC = 0;
        labelMap = new HashMap<>();
        functionMap = new HashMap<>();
        callStack = new ArrayDeque<>();
    }

    private void parseLabels(Program program){
        int counter = 0;
        for(Instruction instruction : program.getInstructions()){
            instruction.collectLabels(counter, program, labelMap, functionMap);
            counter++;
        }
    }

    public void evaluate(Program program) {
        parseLabels(program);
        System.out.println("Labels parsed, beginning evaluation");
        while(PC < program.getSize()){
            Instruction instruction = program.getInstruction(PC);
            System.out.println("executing: " + instruction);
            try{
                Thread.sleep(200);
            }
            catch(InterruptedException e){

            }
            instruction.execute(this);
            PC++;
        }
        System.out.println("Evaluation finished");
    }

    public void push(Value value){
        dataStack.push(value);
    }
    public Value peek(){
        if(dataStack.isEmpty()){throw new StackEmptyException("Stack is empty");}
        return dataStack.peek();
    }
    public Value pop(){
        if(dataStack.isEmpty()){throw new StackEmptyException("Stack is empty");};
        return dataStack.pop();
    }
    public void jump(String label){
        if(!labelMap.containsKey(label)){
            throw new IllegalJumpException("Can't jump to label: " + label);
        }
        PC = labelMap.get(label);
    }
    public void callFct(String funcName){
        if(!functionMap.containsKey(funcName)){
            throw new IllegalCallException("Can't call function: " + funcName);
        }
        callStack.push(PC); // not PC + 1, because upon return, PC is automatically incremented in eval loop
        PC = functionMap.get(funcName);
    }
    public void ret(){
        if(callStack.isEmpty()){throw new StackEmptyException("Stack is empty");}
        PC = callStack.pop();
    }
}
