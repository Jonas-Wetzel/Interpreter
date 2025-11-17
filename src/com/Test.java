package com;

import Values.IntValue;
import Instructions.*;
import java.util.*;
public class Test {
    public static void main(String[] args){
        List<Instruction> factorialProgram = List.of(
                // --- Main com.Program ---
                new Push(new IntValue(4)),            // Push n=4, stack=[n]
                new Call("factorial"),  // Call factorial(4)
                Print.INSTANCE,            // Print the result
                new Jump("end"),        // End program

                // --- factorial(n) function ---
                // Assumes n is on the stack
                new FunctionLabel("factorial"), // (pc=4)
                new Jump_if_zero("fact_base_case"), // [n]

                // Recursive case: n * fact(n-1)
                Dup.INSTANCE,              // [n, n]
                new Push(new IntValue(1)),            // [n, n, 1]
                Sub.INSTANCE,              // [n, n-1]
                new Call("factorial"),  // [n, fact(n-1)]
                Mul.INSTANCE,             // [n * fact(n-1)]
                Ret.INSTANCE,              // Return

                new Label("fact_base_case"),
                Pop.INSTANCE,              // [ ] - Pop the 0
                new Push(new IntValue(1)),            // [1] - Base case result is 1
                Ret.INSTANCE,              // Return
                new Label("end")
        );

        Program factorial = new Program(factorialProgram);
        StackMachine StackMachine = new StackMachine();
        System.out.println("Running factorial(4)");
        StackMachine.evaluate(factorial);
    }
}
