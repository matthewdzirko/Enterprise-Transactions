/* Name: Matthew Dzirko
 Class: RootUserServlet
*/
package project_4;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

import com.mysql.cj.jdbc.MysqlDataSource;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class RootUserServlet extends HttpServlet{
	
	private Connection connection;
	private Statement statement; //statement object for sending command to DB
	private int mysqlReturnValue; //int returned from updating command
	private int [] updateReturnValues;
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	    String message = "";
	    String sqlStatement = request.getParameter("sqlStatement");
	    String temp = "drop table if exists beforeshipments;";
	    String temp1 = "create table beforeshipments like shipments;";
	    String temp2 = "insert into beforeshipments select * from shipments;";
	    String updated = "update suppliers "
	                   + "set status = status + 5 "
	                   + "where suppliers.snum in "
	                   + "(select distinct snum from shipments "
	                   + "where shipments.quantity >= 100 "
	                   + "and not exists ("
	                   + "    select * from beforeshipments "
	                   + "    where shipments.snum = beforeshipments.snum "
	                   + "    and shipments.pnum = beforeshipments.pnum "
	                   + "    and shipments.jnum = beforeshipments.jnum "
	                   + "    and beforeshipments.quantity >= 100"
	                   + "));";
	    String drop = "drop table beforeshipments;";

	    try {
	        getDBConnection();
	        statement = connection.createStatement();

	        if (sqlStatement.toLowerCase().startsWith("select")) {
	            ResultSet resultSet = statement.executeQuery(sqlStatement);
	            message = ResultSetToHTMLFormatterClass.getHtmlRows(resultSet);

	        } else {
	            statement.executeUpdate(temp);
	            statement.executeUpdate(temp1);
	            statement.executeUpdate(temp2);

	            int rows = statement.executeUpdate(sqlStatement);
	            int rows1 = 0;

	            //only execute BL if it's insert/update to shipments
	            if ((sqlStatement.toLowerCase().contains("update") || sqlStatement.toLowerCase().contains("insert"))
	                    && sqlStatement.toLowerCase().contains("shipments")) {
	                rows1 = statement.executeUpdate(updated);
	            }

	            statement.executeUpdate(drop);

	            //conditional logic for Business Logic messaging
	            if (rows1 > 0) {
	                message = "<tr bgcolor=#46FF00><td style=\"text-align:center\"><font color=#000000><b>"
	                        + "The statement executed successfully.<br>"
	                        + rows + " row(s) affected.<br><br>"
	                        + "Business Logic Detected! - Updating Supplier Status.<br>"
	                        + "Business Logic updated " + rows1 + " supplier status marks."
	                        + "</b></font></td></tr>";
	            } else {
	                message = "<tr bgcolor=#46FF00><td style=\"text-align:center\"><font color=#000000><b>"
	                        + "The statement executed successfully.<br>"
	                        + rows + " row(s) affected.<br><br>"
	                        + "Business Logic Not Triggered!"
	                        + "</b></font></td></tr>";
	            }
	        }
	    } catch (SQLException e) {
	        message = "<tr bgcolor=#ff0000><td><font color=#ffffff><b>Error executing the SQL statement:</b><br>"
	                + e.getMessage() + "</tr></td></font>";
	    }

	    HttpSession session = request.getSession();
	    session.setAttribute("message", message);
	    session.setAttribute("sqlStatement", sqlStatement);

	    RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/rootHome.jsp");
	    dispatcher.forward(request, response);
	}

	
	
	private void getDBConnection()
	{
		Properties properties = new Properties();
		FileInputStream filein = null;
		MysqlDataSource dataSource = null;
		 
		try {
			filein = new FileInputStream("C:/Program Files/Apache Software Foundation/Tomcat 11.0/webapps/project4/WEB-INF/conf/root.properties");
			properties.load(filein);
			dataSource = new MysqlDataSource();
			dataSource.setURL(properties.getProperty("MYSQL_DB_URL"));
			dataSource.setUser(properties.getProperty("MYSQL_DB_USERNAME"));
			dataSource.setPassword(properties.getProperty("MYSQL_DB_PASSWORD"));
			connection = dataSource.getConnection();
			//statement = connection.createStatment();
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
}
