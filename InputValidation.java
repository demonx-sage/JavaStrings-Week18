import javax.swing.*;
import java.util.regex.*;

public class InputValidation{

    public static boolean validate(String name, String ageStr, String phone)
    {
        if (name == null || name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Name cannot be empty.");
            return false;
        }

        if (ageStr == null || ageStr.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Age cannot be empty.");
            return false;
        }

        if (phone == null || phone.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Phone number cannot be empty.");
            return false;
        }

        int age;
        try
        {
            age = Integer.parseInt(ageStr);
        }
        catch (NumberFormatException  e)
        {
            JOptionPane.showMessageDialog(null, "Age must be a numeric value.");
            return false;
        }

        if (age < 16 || age > 80) {
            JOptionPane.showMessageDialog(null, "Age must be between 16 and 80.");
            return false;
        }

        Pattern pattern = Pattern.compile("\\d{10}");
        Matcher matcher = pattern.matcher(phone);
        if (!matcher.matches()) {
            JOptionPane.showMessageDialog(null, "Phone must contain 10 digits and in numeric value only).");
            return false;
        }
        
        return true;
    }

    //Example
    public static void main(String[] args)
    {
        String name = " ";
        String age = "abc";
        String phone = "98A76";

        boolean valid = validate(name, age, phone);

        if(valid)
        {
            System.out.println("All of the inputs are valid!");
        }
        else
        {
            System.out.println("Validation failed.");
        }
    }
}