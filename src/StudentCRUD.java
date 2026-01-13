import java.sql.*;

public class StudentCRUD {

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student",
                    "root",
                    "Rashmi@123"

            );


            PreparedStatement ins = con.prepareStatement(
                    "INSERT INTO Students (name, age) VALUES (?, ?)"
            );
            ins.setString(1, "Asha");
            ins.setInt(2, 20);
            ins.executeUpdate();


            PreparedStatement upd = con.prepareStatement(
                    "UPDATE Students SET age=? WHERE id=?"
            );
            upd.setInt(1, 21);
            upd.setInt(2, 1);
            upd.executeUpdate();


            PreparedStatement del = con.prepareStatement(
                    "DELETE FROM Students WHERE id=?"
            );
            del.setInt(1, 4);
            del.executeUpdate();


            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT * FROM Students");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getInt("age")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}