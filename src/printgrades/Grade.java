/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package printgrades;

public enum Grade {
    A_PLUS("EXCELLENT"),
    A("VERY GOOD"),
    B("GOOD"),
    C("SATISFACTORY"),
    INVALID("NOT VALID CODE");

    private String message;

    Grade(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
