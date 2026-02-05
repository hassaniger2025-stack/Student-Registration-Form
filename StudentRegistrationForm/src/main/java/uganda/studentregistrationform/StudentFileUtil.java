package uganda.studentregistrationform;
    
    import java.io.*;
import java.time.LocalDate;
/**
 *
 * @author anita
 */
   //generate studentID and save student to CSV 
    

public class StudentFileUtil {

    private static final String FILE = "students.csv";

    public static String generateID() {
        int year = LocalDate.now().getYear();
        int count = 1;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith(String.valueOf(year))) {
                    count++;
                }
            }
        } catch (IOException ignored) {}

        return year + "-" + String.format("%05d", count);
    }

    public static void saveStudent(Student s) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE, true))) {
            pw.println(s.toCSV());
        } catch (IOException e) {
            System.out.println("File write error");
        }
    }
}
    

