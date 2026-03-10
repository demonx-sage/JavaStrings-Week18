import javax.swing.*;

public class AccessibilityUsability{

    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Accessibility & Usability");
        frame.setSize(400,200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton btnSave = new JButton("Save");
        btnSave.setMnemonic('S');
        btnSave.setToolTipText("Click or press ALT+S to save the record");

        frame.setLayout(new java.awt.FlowLayout());
        frame.add(btnSave);

        frame.getRootPane().setDefaultButton(btnSave);

        frame.setVisible(true);
    }
}