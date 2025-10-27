/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package printgrades;

/**
 *
 * @author ishan
 */
public enum Grade {
    A_PLUS("EXCELLENT"),
    A("VERY GOOD"),
    B("GOOD"),
    C("SATISFACTORY");

    private String message;

    // constructor
    Grade(String message) {
        this.message = message;
    }

    // getter
    public String getMessage() {
        return message;
    }
}