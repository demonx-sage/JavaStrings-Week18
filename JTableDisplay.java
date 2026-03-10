import javax.swing.*;

public class JTableDisplay{

    public static void main(String[] args)
    {
        String[] columnNames = {"ID", "Name", "Course", "Gender", "Skill"};

        Object[][] rowData = {
            {101, "Jack", "Computing", "Male", "Python"},
            {102, "Gillen", "Networking", "Male", "Network management"},
            {103, "Tanya", "Business", "Female", "Business management"}
        };

        JTable table = new JTable(rowData, columnNames)
        {
            @Override
            public boolean isCellEditable(int row, int column)
            {
                return false;
            }
        };

        table.setRowHeight(20);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(table);

        JFrame frame = new JFrame("Student Records");
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(scrollPane);
        frame.setVisible(true);
    }
}