
package uganda.studentregistrationform;

/**
 *
 * @author anita
 */

//Stores student information only and formats it

public class Student {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String gender;
    private String department;
    private String dob;

    public Student(String id, String firstName, String lastName,
                   String email, String gender, String department, String dob) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.gender = gender;
        this.department = department;
        this.dob = dob;
    }

    public String toCSV() {
        return id + "," + firstName + "," + lastName + "," +
               gender + "," + department + "," + dob + "," + email;
    }

    public String toDisplay() {
        return id + " | " + firstName + " " + lastName +
               " | " + gender + " | " + department +
               " | " + dob + " | " + email;
    }
}
    

