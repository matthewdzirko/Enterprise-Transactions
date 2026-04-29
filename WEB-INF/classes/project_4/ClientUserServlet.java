/* Name: Matthew Dzirko
 Class: ClientUserServlet
*/
package project_4;

import jakarta.servlet.*;
import jakarta.servlet.http.*;


import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

import com.mysql.cj.jdbc.MysqlDataSource;

public class ClientUserServlet extends HttpServlet {
	
	private Connection connection;
	private PreparedStatement statement;
	private boolean mysqlReturnValue;
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException
	{
		String message = "";
		String command = "";
		String sqlStatement = request.getParameter("sqlStatement");
		
		try
		{
			getDBConnection();
			statement = connection.prepareStatement(sqlStatement);
			
			if(sqlStatement.toLowerCase().contains("select")) {
				ResultSet resultSet = statement.executeQuery();	
				message = ResultSetToHTMLFormatterClass.getHtmlRows(resultSet);
			}
			
			else
			{
				message = "<tr bgcolor=#FF0000><td style=\"text-align:center\">" +
		                  "<font color=#FFFFFF><b>Error executing the SQL statement: check permissions and try again</b><br>";
		                  
			}	
		}
		catch(SQLException e)
		{
			message = "<tr><td>Error executing the SQL statement:</b><br>"+ e.getMessage() + "</tr></td>";
		}
		
		HttpSession session = request.getSession();
		session.setAttribute("sqlStatement", sqlStatement);
		session.setAttribute("message", message);
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/clientHome.jsp");
		dispatcher.forward(request, response);
		
			
	}
	
	private void getDBConnection()
	{
		Properties properties = new Properties();
		FileInputStream filein = null;
		MysqlDataSource dataSource = null;
		 
		try {
			filein = new FileInputStream("C:/Program Files/Apache Software Foundation/Tomcat 11.0/webapps/project4/WEB-INF/conf/client.properties");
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
