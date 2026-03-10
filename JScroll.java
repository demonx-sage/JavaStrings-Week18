import javax.swing.*;

public class JScroll{

    public static void main(String[] args)
    {
        String[] columns = {"ID", "Name", "Course", "Gender", "Skill"};

        Object[][] data = new Object[70][5]; 
        for (int i = 0; i < 70; i++)
        {
            data[i][0] = 100 + i;
            data[i][1] = "Student " + (i + 1);
            data[i][2] = "Computing";
            data[i][3] = "Male";
            data[i][4] = "Java and Python";
        }

        JTable table = new JTable(data, columns)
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

        JFrame frame = new JFrame("Student Table with Scroll");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(scrollPane);
        frame.setVisible(true);
    }
}