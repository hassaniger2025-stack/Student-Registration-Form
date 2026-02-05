
package uganda.studentregistrationform;
    
    import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author anita
 */
    //All validation rules are  centralized here(update can be made in case of any changes)
    
public class Validdator {

    public static boolean isEmailValid(String email) {
        return email.matches("^[\\w.-]+@[\\w.-]+\\.[a-z]{2,}$");
    }

    public static boolean isPasswordValid(String pass) {
        return pass.matches("^(?=.*[A-Za-z])(?=.*\\d).{8,20}$");
    }

    public static boolean isAgeValid(LocalDate dob) {
        int age = Period.between(dob, LocalDate.now()).getYears();
        return age >= 16 && age <= 60;
    }
}
    

