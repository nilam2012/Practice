package nilam;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DateServlet extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		Date d = new Date();
		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();
		pw.write("<h1>Current time is:" + d + "</h1>");
		pw.close();

	}
}