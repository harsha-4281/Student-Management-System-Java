package dao;

import model.Student;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    // ADD STUDENT
    public boolean studentExists(int id)
    { 
        try 
        {
            Connection con =
        DBConnection.getConnection();

        String sql =
        "SELECT * FROM students WHERE id=?";

        PreparedStatement ps =
        con.prepareStatement(sql);

        ps.setInt(1,id);

        ResultSet rs =
        ps.executeQuery();
        return rs.next();
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public void addStudent(Student s) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO students VALUES(?,?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getAge());
            ps.setString(4,s.getEmail());
            ps.setString(5,s.getPhone());
            ps.setString(6, s.getCourse());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Student Added Successfully!"
                );

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // VIEW STUDENTS

    public void viewStudents() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM students";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println(
                    "\nID\tNAME\tAGE\t\tEMAIL\t\t\tPHONE\t\tCOURSE"
            );

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id")
                                + "\t"
                                + rs.getString("name")
                                + "\t"
                                + rs.getInt("age")
                                + "\t"
                                + rs.getString("email")
                                + "\t"
                                + rs.getString("phone")
                                + "\t"
                                + rs.getString("course")
                );

            }

            con.close();

        } catch (SQLException e) {

            System.out.println(
                "Database Error!"
        );

        }

    }

    // SEARCH STUDENT

    public void searchStudent(int id) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM students WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "\nStudent Found"
                );

                System.out.println(
                        "ID : "
                                + rs.getInt("id")
                );

                System.out.println(
                        "Name : "
                                + rs.getString("name")
                );

                System.out.println(
                        "Age : "
                                + rs.getInt("age")
                );

            } else {

                System.out.println(
                        "Student Not Found!"
                );

            }

            con.close();

        } catch (Exception e) {

           System.out.println(
                "Database Error!"
           );

        }

    }

    // UPDATE STUDENT

    public void updateStudent(
            int id,
            int age
    ) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "UPDATE students SET age=? WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, age);
            ps.setInt(2, id);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Student Updated Successfully!"
                );

            } else {

                System.out.println(
                        "Student Not Found!"
                );

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // DELETE STUDENT

    public void deleteStudent(int id) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "DELETE FROM students WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Student Deleted Successfully!"
                );

            } else {

                System.out.println(
                        "Student Not Found!"
                );

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

    }
}