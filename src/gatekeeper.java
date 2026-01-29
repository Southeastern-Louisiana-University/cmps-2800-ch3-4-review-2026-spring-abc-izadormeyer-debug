import java.util.Scanner;

public class gatekeeper {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- 1. INPUTS ---

        int age;
        int securityCode;
        int clearanceLevel;


        // --- 2. BOOLEAN PRE-CHECKS (Chapter 3.10) ---

        boolean isValidAge;
        boolean isValidCode;
        boolean isBlocked;

        // Rule: Age must be between 18 and 65 inclusive
        if(age >= 18 && age <= 65){
            isValidAge = true;
        }else isValidAge = false;

        // Rule: (Divisible by 5 OR 7) AND (NOT divisible by 10)
        // We use parentheses to ensure the OR happens before the AND
        if(securityCode % 10 == 0){
            isValidCode = false;
        } else if (securityCode % 5 == 0 || securityCode % 7 == 0) {
            isValidCode = true;
        }else isValidCode = false;

        // Rule: Level must be 1, 2, or 3. If not, they are blocked.
        if (clearanceLevel == 1 || clearanceLevel == 2 || clearanceLevel == 3){
            isBlocked = false;
        } else isBlocked = true;

        // --- 3. CONTROL FLOW DECISIONS (Chapter 3.3 & 3.13) ---

        // Priority 1: Check if the level is totally invalid
        // Priority 2: Check Age
        // Priority 3: Check Code
        if(isBlocked){
            System.out.println("ACCESS DENIED: Invalid Level");
        } else if (!isValidAge) {
            System.out.println("ACCESS DENIED: Age Restriction");
        } else if (!isValidCode) {
            System.out.println("ACCESS DENIED: Invalid Code");
        }


        // If code is valid, we check the specific level using Switch
















        // --- 4. RISK ASSESSMENT (Ternary Operator - Chapter 3.14) ---
        // Syntax: (condition) ? value_if_true : value_if_false






    }
}