/* Name: Matthew Dzirko
*/
package project_4;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;
import java.util.Properties;
import com.mysql.cj.jdbc.MysqlDataSource;

public class AccountantServlet extends HttpServlet {
	
	private Connection connection;
	private CallableStatement statement;
	private boolean mysqlReturnValue;
	
	
	@Override
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException
	{
		String message = "";
		String command = "";
		int cmdValue = Integer.parseInt(request.getParameter("cmdValue"));
		ResultSet resultSet = null;
		
		try
		{
			getDBConnection();
			
			if(cmdValue ==1) {
				command = "{call Get_The_Sum_Of_All_Parts_Weights()}";
			}
			else if(cmdValue ==2) {
				command = "{call Get_The_Maximum_Status_Of_All_Suppliers()}";
			}
			else if(cmdValue ==3) {
				command = "{call Get_The_Total_Number_Of_Shipments()}";
			}
			else if(cmdValue ==4) {
				command = "{call Get_The_Name_Of_The_Job_With_The_Most_Workers()}";
			}
			else if(cmdValue ==5) {
				command = "{call List_The_Name_And_Status_Of_All_Suppliers()}";
			}
			else {
				command = "{call ERROR()}";
			}
			
			statement = connection.prepareCall(command);
		    mysqlReturnValue = statement.execute();
			
			
			if (mysqlReturnValue)
			{
				resultSet = statement.getResultSet();
				message = ResultSetToHTMLFormatterClass.getHtmlRows(resultSet);				
			}
			
			else
			{
				message = "Error executing RPC!";
			}	
		}
		catch(SQLException e)
		{
			message = "<tr><td>Error executing the SQL statement:</b><br>"+ e.getMessage() + "</tr></td>";
		}
		
		
		request.getSession().setAttribute("message", message);
		RequestDispatcher dispatcher = request.getRequestDispatcher("/accountantHome.jsp");
		dispatcher.forward(request, response);
			
	}
	
	private void getDBConnection()
	{
		Properties properties = new Properties();
		FileInputStream filein = null;
		MysqlDataSource dataSource = null;
		 
		try {
			filein = new FileInputStream("C:/Program Files/Apache Software Foundation/Tomcat 11.0/webapps/project4/WEB-INF/conf/accountant.properties");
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
