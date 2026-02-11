package Procedural_Programming;
import java.util.Scanner; 
public class GradeManagementSystem {
    public static void main(String[] args) {
        Scanner kdh = new Scanner(System.in);	
        String[][] grades = new String[100][7];
        int count = 0;
        while (true) {
            System.out.println("### Main Menu ###");
            System.out.println("1. Grade List");
            System.out.println("2. Grade Input");
            System.out.println("3. End");
            String input = kdh.nextLine();

            switch (input) {
                case "1":   // Grade List
                    if (count == 0) {
                        System.out.println("No grade data found......");
                        break;
                    }
                    System.out.printf("%-10s %-6s %-8s %-12s %-6s %-6s %-6s\n",
                            "StudentID", "Year", "Sem", "Subject", "Credit", "Grade", "Score");
                    for (int i = 0; i < count; i++) {
                        System.out.printf("%-10s %-6s %-8s %-12s %-6s %-6s %-6s\n",
                                grades[i][0],
                                grades[i][1],
                                grades[i][2],
                                grades[i][3],
                                grades[i][4],
                                grades[i][5],
                                grades[i][6]);
                    }
                    break;

                case "2":   // Grade Input
                    String[] temp = new String[7];

                    System.out.print("StudentID: ");
                    temp[0] = kdh.nextLine();

                    System.out.print("Year: ");
                    temp[1] = kdh.nextLine();

                    System.out.print("Semester: ");
                    temp[2] = kdh.nextLine();

                    System.out.print("SubjectName: ");
                    temp[3] = kdh.nextLine();

                    System.out.print("Credit: ");
                    temp[4] = kdh.nextLine();

                    System.out.print("Grade: ");
                    temp[5] = kdh.nextLine();

                    System.out.print("Score: ");
                    temp[6] = kdh.nextLine();

                    boolean duplicate = false;

                    for (int i = 0; i < count; i++) {
                        if (grades[i][0].equals(temp[0]) &&
                            grades[i][1].equals(temp[1]) &&
                            grades[i][2].equals(temp[2]) &&
                            grades[i][3].equals(temp[3])) {

                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("Duplicate grade data. Input rejected.");
                        break;
                    }

                    grades[count] = temp;
                    count++;

                    break;

                case "3":
                    System.out.println("Program terminated.");
                    return;

                default:
                    System.out.println("Please enter number 1-3...");
            }
        }
    }
}
