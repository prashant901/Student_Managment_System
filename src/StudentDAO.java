import java.sql.*;
import java.util.ArrayList;
import java.util.List;

class StudentDAO
{
    public void addStudent(Student student)
    {
        String query = "INSERT INTO students (name,age,course) VALUES(?,?,?)";
        try
                (Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(query))
        {
            ps.setString(1,student.getName());
            ps.setInt(2,student.getAge());
            ps.setString(3,student.getCourse());

            ps.executeUpdate();
            System.out.println("Student added successfully ✅");
        }
        catch(Exception e)
        {
            System.out.println("Error:"+ e.getMessage());
        }
    }
    public void ViewStudents()
    {
        String query = "SELECT * FROM students";

        try
                (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query))
        {
            while (rs.next())
            {
                System.out.println(rs.getInt("id") + "|" +
                        rs.getString("name") + "|" +
                        rs.getInt("age") + "|" +
                        rs.getString("course")
                );
            }
        }
        catch (Exception e)
        {
            System.out.println("Error:" + e.getMessage());
        }
    }
    public void updateStudent(int id , String name,int age,String course )
    {
        String query = "UPDATE students SET name =?, age = ?, course = ? WHERE id = ?";

        try
                (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(query))
        {
            ps.setString(1,name);
            ps.setInt(2,age);
            ps.setString(3, course);
            ps.setInt(4,id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully ✅");
            } else {
                System.out.println("Student not found ❌");
            }
        }
        catch (Exception e)
        {
            System.out.println("Error:" + e.getMessage());
        }
    }
    public void deleteStudent(int id)
    {
        String query = "DELETE FROM students WHERE id = ?";

        try
                (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement  ps = conn.prepareStatement(query))
        {
            ps.setInt(1,id);
            ps.executeUpdate();
            System.out.println("Student deleted ❌");
        }
        catch (Exception e)
        {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
