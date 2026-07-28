package nilam;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class selectservletsim extends HttpServlet {
@Override
protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	// TODO Auto-generated method stub
	int id = Integer.parseInt(req.getParameter("id"));
	PrintWriter pw = res.getWriter();
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/product","root","nilam2012");
		PreparedStatement ps = con.prepareStatement("select * from stud where id=?");
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();
		
		if(rs.next()) {
			int i =rs.getInt("id");
			String name = rs.getString("name");
			int sal =rs.getInt("id");
			pw.write("<h1>record found</h1>");
			pw.write(i+" "+name+" "+sal);
			
		}
		else {
			pw.write("<h1>record not found</h1>");
		}
		
		pw.close();
	}
	catch (Exception e) {
		e.printStackTrace();
		
	}
}
}
