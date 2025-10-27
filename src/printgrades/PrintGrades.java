/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package printgrades;
import java.util.Scanner;


/**This class takes String input grade code a+,a,b,c from user 
 * and calls method gradeDetail to print the 
 * grades: Excellent,Very good,Good and Satisfactory.
 * if the input is not given in String, 
 * program will accept and produce wrong results. 
 * change the code to use enum which avoids String input 
 * then print the grade details. 
 * @author srinivsi 
 */


public class PrintGrades {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the student grade code (A_PLUS, A, B, C):");
        String userInput = in.next().toUpperCase();

        Grade grade;

        try {
            grade = Grade.valueOf(userInput);
        } catch (IllegalArgumentException e) {
            grade = Grade.INVALID;
        }

        Grades g = new Grades();
        g.gradeDetail(grade);

        // also print all possible grades
        System.out.println("\nAll Grades:");
        for (Grade gr : Grade.values()) {
            if (gr != Grade.INVALID) {
                System.out.println(gr + " = " + gr.getMessage());
            }
        }
    }
}
