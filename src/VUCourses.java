import java.util.Scanner;

public class VUCourses {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Variable declarations
        String moduleCode;
        String moduleName;
        int tuitionFee;

        // Prompt user
        System.out.print("Enter Module Code (BSF, BIT, BCS, BCE): ");
        moduleCode = input.nextLine().toUpperCase();

        // Decision logic
        if (moduleCode.equals("BSF")) {
            moduleName = "BSc. Software Engineering";
            tuitionFee = 900000;
        }
        else if (moduleCode.equals("BIT")) {
            moduleName = "BSc. Information Technology";
            tuitionFee = 750000;
        }
        else if (moduleCode.equals("BCS")) {
            moduleName = "BSc. Computer Science";
            tuitionFee = 800000;
        }
        else if (moduleCode.equals("BCE")) {
            moduleName = "BSc. Computer Engineering";
            tuitionFee = 950000;
        }
        else {
            System.out.println("Wrong Module Code details");
            input.close();
            return;
        }

        // Output results
        System.out.println("Course: " + moduleName);
        System.out.println("Module Code: " + moduleCode);
        System.out.println("Tuition: UGX " + tuitionFee);

        input.close();
    }
}