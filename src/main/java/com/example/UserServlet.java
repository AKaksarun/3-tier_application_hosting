import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class UserServlet extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        // 1. ADD THIS LINE FIRST to allow your browser to receive the data
        res.setHeader("Access-Control-Allow-Origin", "*");
        
        // Set the content type
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Your RDS Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://mydb.cbw0q4awmw7s.ap-south-1.rds.amazonaws.com:3306/demo",
                "admin",
                "Admin1234"
            );

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");

            // Print the data
            while (rs.next()) {
                out.println(rs.getInt("id") + " : " + rs.getString("name") + "<br>");
            }

            con.close();

        } catch (Exception e) {
            // Print the error to the browser so you can see if the DB connection fails
            out.println("Database Error: " + e.getMessage());
        }
    }
}

