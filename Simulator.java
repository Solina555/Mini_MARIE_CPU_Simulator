import java.util.Scanner;
import java.util.ArrayList;

public class Simulator {
    // CPU Registers
    static int AC = 0;
    static int PC = 0;
    static String IR = "";
    static int MAR = 0;
    static int MBR = 0;
    static int InREG = 0;
    static int OutREG = 0;

    // Memory
    static int[] memory = {5, 3, 2, 0, 0, 0, 0, 0, 0, 0};

    // Program
    static ArrayList<String> program = new ArrayList<>();

    static boolean halted = false;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        program.add("LOAD 0");
        program.add("ADD 1");
        program.add("STORE 3");
        program.add("HALT");

        System.out.println("===== Mini MARIE CPU Simulator =====");

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Execute next instruction");
            System.out.println("2. Run all instructions");
            System.out.println("3. Enter a new program");
            System.out.println("4. Reset CPU");
            System.out.println("5. Display program");
            System.out.println("6. Quit");

            System.out.print("Choose an option: ");

            String choice = input.nextLine().trim();

            if (choice.equals("1")) {
                if (!halted) {
                    executeInstruction(input);
                    displayCPU();
                }
                else {
                    System.out.println("Program has stopped. Reset to run again.");
                }
            }
            else if (choice.equals("2")) {
                runAll(input);
            }
            else if (choice.equals("3")) {
                enterProgram(input);
            }
            else if (choice.equals("4")) {
                resetCPU();
                displayCPU();
            }
            else if (choice.equals("5")) {
                displayProgram();
            }
            else if (choice.equals("6")) {
                System.out.println("Goodbye!");
                input.close();
                return;
            }
            else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Enter a new program
    static void enterProgram(Scanner input) {
        System.out.print("\nHow many instructions? ");
        int count;

        try {
            count = Integer.parseInt(input.nextLine().trim());
            if (count < 1 || count > 50) {
                System.out.println("Enter a number between 1 and 50.");
                return;
            }
        }
        catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return;
        }

        ArrayList<String> newProgram = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            while (true) {
                System.out.print("Instruction " + i + ": ");
                String instruction = input.nextLine().trim().toUpperCase();

                if (isValidInstruction(instruction)) {
                    newProgram.add(instruction);
                    break;
                }
                else {
                    System.out.println("Invalid instruction. Try again.");
                }
            }
        }

        // HALT must be the last instruction
        for (int i = 0; i < newProgram.size() - 1; i++) {
            if (newProgram.get(i).equals("HALT")) {
                System.out.println("HALT must be the last instruction.");
                return;
            }
        }

        if (!newProgram.get(newProgram.size() - 1).equals("HALT")) {
            System.out.println("The program must end with HALT.");
            return;
        }

        program = newProgram;

        resetCPU();

        System.out.println("\nNew program loaded successfully!");
        displayProgram();
    }

    // Check instruction format
    static boolean isValidInstruction(String instruction) {
        String[] parts = instruction.split("\\s+");

        if (parts.length == 1) {
            if (parts[0].equals("HALT") || parts[0].equals("INPUT") || parts[0].equals("OUTPUT")) {
                return true;
            }
            return false;
        }

        if (parts.length != 2) {
            return false;
        }

        String operation = parts[0];

        if (operation.equals("LOAD") || operation.equals("ADD") || operation.equals("SUBT") || operation.equals("STORE")) {
            try {
                int address = Integer.parseInt(parts[1]);
                return address >= 0 && address < memory.length;
            }
            catch (NumberFormatException e) {
                return false;
            }
        }

        return false;
    }

    // Fetch, Decode, Execute
    static void executeInstruction(Scanner input) {
        if (PC >= program.size()) {
            halted = true;
            return;
        }

        // FETCH
        System.out.println("\n--- FETCH ---");
        IR = program.get(PC);
        System.out.println("Fetched: " + IR);
        PC++;

        // DECODE
        System.out.println("\n--- DECODE ---");
        String[] parts = IR.split("\\s+");
        String operation = parts[0];
        System.out.println("Operation: " + operation);

        // EXECUTE
        System.out.println("\n--- EXECUTE ---");
        if (operation.equals("LOAD")) {
            MAR = Integer.parseInt(parts[1]);
            MBR = memory[MAR];
            AC = MBR;
            System.out.println("Memory[" + MAR + "] -> MBR -> AC");
        }
        else if (operation.equals("ADD")) {
            MAR = Integer.parseInt(parts[1]);
            MBR = memory[MAR];
            int oldValue = AC;
            AC = AC + MBR;
            System.out.println("ALU Addition:");
            System.out.println(oldValue + " + " + MBR + " = " + AC);
        }
        else if (operation.equals("SUBT")) {
            MAR = Integer.parseInt(parts[1]);
            MBR = memory[MAR];
            int oldValue = AC;
            AC = AC - MBR;
            System.out.println("ALU Subtraction:");
            System.out.println(oldValue + " - " + MBR + " = " + AC);
        }
        else if (operation.equals("STORE")) {
            MAR = Integer.parseInt(parts[1]);
            MBR = AC;
            memory[MAR] = MBR;
            System.out.println("AC -> MBR -> Memory[" + MAR + "]");
        }
        else if (operation.equals("INPUT")) {
            System.out.print("Enter a number: ");

            try {
                InREG = Integer.parseInt(input.nextLine().trim());
                AC = InREG;
                System.out.println("Input Register -> AC");
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid input. AC remains unchanged.");
            }
        }
        else if (operation.equals("OUTPUT")) {
            OutREG = AC;
            System.out.println("Output: " + OutREG);
        }
        else if (operation.equals("HALT")) {
            halted = true;
            System.out.println("CPU stopped.");
        }
    }

    // Run all instructions
    static void runAll(Scanner input) {
        int steps = 0;
        while (!halted && steps < 1000) {
            executeInstruction(input);
            displayCPU();
            steps++;
        }

        if (!halted) {
            System.out.println("Execution limit reached.");
        }
    }

    // Reset CPU and Memory
    static void resetCPU() {
        AC = 0;
        PC = 0;
        IR = "";
        MAR = 0;
        MBR = 0;
        InREG = 0;
        OutREG = 0;

        memory = new int[]{5, 3, 2, 0, 0, 0, 0, 0, 0, 0};

        halted = false;

        System.out.println("\nCPU has been reset.");
    }

    // Display CPU Registers and Memory
    static void displayCPU() {
        System.out.println("\n===== CPU REGISTERS =====");

        System.out.println("AC: " + AC);
        System.out.println("PC: " + PC);
        System.out.println("IR: " + IR);
        System.out.println("MAR: " + MAR);
        System.out.println("MBR: " + MBR);
        System.out.println("InREG: " + InREG);
        System.out.println("OutREG: " + OutREG);

        System.out.println("\n===== MEMORY =====");

        for (int i = 0; i < memory.length; i++) {
            System.out.println("Address " + i + ": " + memory[i]);
        }
    }

    // Display program
    static void displayProgram() {
        System.out.println("\n===== ASSEMBLY PROGRAM =====");

        for (int i = 0; i < program.size(); i++) {
            System.out.println(i + ": " + program.get(i));
        }
    }
}