
# Mini MARIE CPU Simulator - User Guide

```text
================================================================================
                    Mini MARIE CPU Simulator - User Guide
================================================================================

1. Project Overview
-------------------------------------------------------------------------------
A simple CPU simulator inspired by the MARIE computer architecture.

The program demonstrates how a CPU executes instructions using registers,
memory, and the Fetch-Decode-Execute cycle.

Main features:
- Execute instructions one at a time.
- Run an entire program automatically.
- Enter and execute custom programs.
- Display CPU registers and memory.
- Reset the CPU and memory.


2. CPU Registers
-------------------------------------------------------------------------------
The simulator uses 7 registers to demonstrate basic CPU operations.

┌────────┬───────────────────────────────────────────────────────────────┐
│Register│ Description                                                   │
├────────┼───────────────────────────────────────────────────────────────┤
│ AC     │ Accumulator. Stores calculation results.                      │
│ PC     │ Program Counter. Stores the next instruction address.         │
│ IR     │ Instruction Register. Stores the current instruction.         │
│ MAR    │ Memory Address Register. Stores the memory address.           │
│ MBR    │ Memory Buffer Register. Stores data read from or written      │
│        │ to memory.                                                    │
│ InREG  │ Input Register. Stores user input.                            │
│ OutREG │ Output Register. Stores the value to be displayed.            │
└────────┴───────────────────────────────────────────────────────────────┘


3. Memory System
-------------------------------------------------------------------------------
The simulator has 10 memory locations, numbered from 0 to 9.

Each location stores an integer value.

┌─────────┬───────┐
│ Address │ Value │
├─────────┼───────┤
│    0    │   5   │
│    1    │   3   │
│    2    │   2   │
│    3    │   0   │
│    4    │   0   │
│    5    │   0   │
│    6    │   0   │
│    7    │   0   │
│    8    │   0   │
│    9    │   0   │
└─────────┴───────┘

Addresses start at 0. Instructions can access memory locations from 0 to 9.


4. Supported Instructions
-------------------------------------------------------------------------------
The simulator supports 7 instructions.

┌───────────┬────────────────────────────────────────────────────────────┐
│Instruction│ Description                                                │
├───────────┼────────────────────────────────────────────────────────────┤
│ LOAD X    │ Loads the value at memory address X into AC.               │
│ ADD X     │ Adds the value at memory address X to AC.                  │
│ SUBT X    │ Subtracts the value at memory address X from AC.           │
│ STORE X   │ Stores the value of AC at memory address X.                │
│ INPUT     │ Reads an integer from the user into AC.                    │
│ OUTPUT    │ Displays the current value of AC.                          │
│ HALT      │ Stops program execution.                                   │
└───────────┴────────────────────────────────────────────────────────────┘

X represents a memory address from 0 to 9.


5. Instruction Execution
-------------------------------------------------------------------------------
The simulator follows three basic steps when executing an instruction.

1. Fetch
   - The PC identifies the next instruction.
   - The instruction is loaded into IR.
   - The PC moves to the next instruction.

2. Decode
   - The simulator identifies the instruction.
   - It determines which operation needs to be performed.

3. Execute
   - The instruction is carried out.
   - Registers or memory are updated when necessary.

The simulator repeats these steps until HALT is executed or the program ends.


6. Default Program
-------------------------------------------------------------------------------
The simulator starts with the following default program:

   Address 0: LOAD 0
   Address 1: ADD 1
   Address 2: STORE 3
   Address 3: HALT

Execution:
   1. LOAD 0   → AC = 5
   2. ADD 1    → AC = 8
   3. STORE 3  → Memory[3] = 8
   4. HALT     → Program stops

Final Results:
   AC        = 8
   Memory[3] = 8
   PC        = 4
   Halted    = true


7. Custom Programs
-------------------------------------------------------------------------------
Users can enter their own instructions through the menu.

Program rules:
- A program must contain 1 to 50 instructions.
- Only supported instructions are accepted.
- LOAD, ADD, SUBT, and STORE require a valid memory address.
- Memory addresses must be between 0 and 9.
- HALT must be the last instruction.

Example Custom Program:

   INPUT
   ADD 0
   OUTPUT
   HALT

Example Execution:
   1. INPUT   → User enters 10.
   2. ADD 0   → AC = 10 + 5 = 15.
   3. OUTPUT  → Displays 15.
   4. HALT    → Program stops.


8. Menu & Controls
-------------------------------------------------------------------------------
【Main Menu】

   1 - Execute next instruction
   2 - Run all instructions
   3 - Enter a new program
   4 - Reset CPU
   5 - Display program
   6 - Quit

【Menu Functions】

1. Execute next instruction
   Executes one instruction at a time and displays the CPU status.

2. Run all instructions
   Automatically executes instructions until HALT or the execution limit
   is reached.

3. Enter a new program
   Allows users to enter and validate a custom program.

4. Reset CPU
   Resets all registers and restores the original memory values.
   The current program is kept.

5. Display program
   Shows all instructions in the current program.

6. Quit
   Exits the simulator.

Type the number and press Enter to select.


9. Important Notes
-------------------------------------------------------------------------------
- The simulator starts with a default program and initial memory values.
- The CPU uses 7 registers: AC, PC, IR, MAR, MBR, InREG, and OutREG.
- The program supports LOAD, ADD, SUBT, STORE, INPUT, OUTPUT, and HALT.
- Resetting the CPU does not delete the current program.
- The simulator has a maximum execution limit of 1000 steps.
- Program instructions and data memory are stored separately.
- This is a simplified MARIE-inspired simulator, not a complete
  implementation of the MARIE architecture.


================================================================================
                         End of User Guide
================================================================================
```