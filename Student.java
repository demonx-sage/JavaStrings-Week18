import java.util.ArrayList;

public class Student{
    
    private int id;
    private String name;
    private String gender;
    private String skill;
    private String course;

    public static ArrayList<Student> studentList = new ArrayList();

    public Student(int id, String name, String gender, String skill, String course)
    {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.skill = skill;
        this.course = course;
    }

    public int getId()
    {
        return this.id;
    }

    public String getName()
    {
        return this.name;
    }

    public String getGender()
    {
        return this.gender;
    }

    public String getSkill()
    {
        return this.skill;
    }

    public String getCourse()
    {
        return this.course;
    }

    public static boolean addStudent(Student student)
    {
        for(Student st : studentList)
        {
            if(st.getId() == student.getId())
            {
                return false;
            }
        }
        studentList.add(student);
        return true;
    }

    public static void viewStudents()
    {
        for(Student st : studentList)
        {
            System.out.println(
                st.getId() + " "
                + st.getName() + " "
                + st.getGender() + " "
                + st.getCourse() + " "
                + st.getSkill());
        }
    }

    public static boolean deleteStudent(int id)
    {
        for(Student st: studentList)
        {
            if(st.getId() == id)
            {
                studentList.remove(st);
                return true;
            }
        }
        return false;
    }
}