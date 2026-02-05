

package uganda.studentregistrationform;
    
          import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;   

/**
 *
 * @author anita
 */

// mother of all classes,call other class, collect inputs and display form

public class StudentRegistrationForm extends JFrame {

    private JTextField txtFirst, txtLast, txtEmail, txtConfirmEmail;
    private JPasswordField txtPass, txtConfirmPass;
    private JComboBox<Integer> cbYear, cbDay;
    private JComboBox<String> cbMonth, cbDept;
    private JRadioButton rbMale, rbFemale;
    private JTextArea txtOutput;
    private JLabel lblError;

    public StudentRegistrationForm() {
        setTitle("Student Registration");
        setSize(850, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        add(main);

        JPanel form = new JPanel(new GridLayout(0,2,5,5));
        main.add(form, BorderLayout.CENTER);

        txtFirst = new JTextField();
        txtLast = new JTextField();
        txtEmail = new JTextField();
        txtConfirmEmail = new JTextField();
        txtPass = new JPasswordField();
        txtConfirmPass = new JPasswordField();

        form.add(new JLabel("First Name")); form.add(txtFirst);
        form.add(new JLabel("Last Name")); form.add(txtLast);
        form.add(new JLabel("Email")); form.add(txtEmail);
        form.add(new JLabel("Confirm Email")); form.add(txtConfirmEmail);
        form.add(new JLabel("Password")); form.add(txtPass);
        form.add(new JLabel("Confirm Password")); form.add(txtConfirmPass);

        cbYear = new JComboBox<>();
        for (int i = 1960; i <= LocalDate.now().getYear(); i++) cbYear.addItem(i);

        cbMonth = new JComboBox<>(new String[]{"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"});
        cbDay = new JComboBox<>();
        for (int i=1;i<=31;i++) cbDay.addItem(i);

        form.add(new JLabel("Year")); form.add(cbYear);
        form.add(new JLabel("Month")); form.add(cbMonth);
        form.add(new JLabel("Day")); form.add(cbDay);

        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale); bg.add(rbFemale);

        form.add(rbMale); form.add(rbFemale);

        cbDept = new JComboBox<>(new String[]{"Select","Civil","CSE","Electrical","E&C","Mechanical"});
        form.add(new JLabel("Department")); form.add(cbDept);

        JButton btnSubmit = new JButton("Submit");
        form.add(btnSubmit);

        lblError = new JLabel("");
        lblError.setForeground(Color.RED);
        form.add(lblError);

        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        main.add(new JScrollPane(txtOutput), BorderLayout.EAST);

        btnSubmit.addActionListener(e -> submit());
    }

    private void submit() {
        lblError.setText("");

        String first = txtFirst.getText().trim();
        String last = txtLast.getText().trim();
        String email = txtEmail.getText().trim();
        String cemail = txtConfirmEmail.getText().trim();
        String pass = new String(txtPass.getPassword());
        String cpass = new String(txtConfirmPass.getPassword());

        if (first.isEmpty() || last.isEmpty()) {
            lblError.setText("All fields required");
            return;
        }

        if (!Validdator.isEmailValid(email) || !email.equals(cemail)) {
            lblError.setText("Email error");
            return;
        }

        if (!Validdator.isPasswordValid(pass) || !pass.equals(cpass)) {
            lblError.setText("Password error");
            return;
        }

        LocalDate dob = LocalDate.of(
                (int)cbYear.getSelectedItem(),
                cbMonth.getSelectedIndex()+1,
                (int)cbDay.getSelectedItem()
        );

        if (!Validdator.isAgeValid(dob)) {
            lblError.setText("Age must be 16–60");
            return;
        }

        String gender = rbMale.isSelected() ? "M" : "F";
        String dept = cbDept.getSelectedItem().toString();
        String id = StudentFileUtil.generateID();

        Student s = new Student(id, first, last, email, gender, dept, dob.toString());

        txtOutput.append(s.toDisplay() + "\n");
        StudentFileUtil.saveStudent(s);

        JOptionPane.showMessageDialog(this, "Student Registered");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentRegistrationForm().setVisible(true));
    }
}
