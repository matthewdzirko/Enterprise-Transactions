/* Name: Matthew Dzirko
 Class: AuthenticationServlet
*/
package project_4;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.*;
import java.sql.*;
import javax.swing.JOptionPane;
import java.util.Properties;

import com.mysql.cj.jdbc.MysqlDataSource;


public class AuthenticationServlet extends HttpServlet 
{
	private Connection connection;
	private ResultSet lookupResults;
	private PreparedStatement pstatement;
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException
	{
		String inBoundUserName = request.getParameter("username");
		String inBoundPassword = request.getParameter("password");
		
		String credentialsSearchQuery = "select * from usercredentials where login_username = ? and login_password = ?";
		boolean userCredentialsOK = false;
		
		try {
			//connection to credentialsDB
			getDBConnection();
			//set prepared statement object
			pstatement = connection.prepareStatement(credentialsSearchQuery);
			//set prepared statement parameters
			pstatement.setString(1, inBoundUserName);
			pstatement.setString(2, inBoundPassword);
			//see if the user entered something from database
			lookupResults = pstatement.executeQuery();
			
			//String userNameFromCredentialsDB = lookupResults.getString("login_username");
			//String userPasswordFromCredentialsDB = lookupResults.getString("login_password");
			//if lookupResults is empty no match on user credentials otherwise match found good to go
			//if (userNameFromCredentialsDB.equals(inBoundUserName) && userPasswordFromCredentialsDB.equals(inBoundPassword)
			if(lookupResults.next()) //valid resultSet means we had a match
			{
				userCredentialsOK = true;
			}
			else
			{
				userCredentialsOK = false;
			}
		}
		
		catch(SQLException sqlException)
		{
			
			JOptionPane.showMessageDialog(null, "Error: SQL Exception", "MAJOR ERROR - ERROR", JOptionPane.ERROR_MESSAGE);
		}
		

		
		if (userCredentialsOK) {
			if(inBoundUserName.equals("root")) 
			{
				response.sendRedirect(request.getContextPath() +"/rootHome.jsp");
			}
			else if(inBoundUserName.equals("client"))
			{
				response.sendRedirect(request.getContextPath() +"/clientHome.jsp");
			}
			else if(inBoundUserName.equals("theaccountant"))
			{
				response.sendRedirect(request.getContextPath() +"/accountantHome.jsp");
			}
		}
		else 
		{
			response.sendRedirect(request.getContextPath() +"/nullaction.html");
		}
	}
	
	private void getDBConnection()
	{
		Properties properties = new Properties();
		FileInputStream filein = null;
		MysqlDataSource dataSource = null;
		 
		try {
			filein = new FileInputStream("C:/Program Files/Apache Software Foundation/Tomcat 11.0/webapps/project4/WEB-INF/conf/system-app.properties");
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
