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

public class selectServlet extends HttpServlet {
@Override
protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	// TODO Auto-generated method stub
	int id = Integer.parseInt(req.getParameter("id"));
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/product","root","nilam2012");
		PreparedStatement ps = con.prepareStatement("select * from stud where id=?");
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();
		PrintWriter pw = res.getWriter();
		if(rs.next()) {
			int i =rs.getInt("id");
			String name = rs.getString("name");
			int sal =rs.getInt("id");
			Employee e = new Employee(i,name,sal);
			req.setAttribute(emp, e);
			RequestDispatcher rd = req.getRequestDispatcher("display.jsp");
					rd.forward(req,res);
		}
		else {
			RequestDispatcher rd = req.getRequestDispatcher("result.jsp");
			rd.forward(req,res);
		}
		
		pw.close();
	}
	catch (Exception e) {
		e.printStackTrace();
		
	}
}
}
