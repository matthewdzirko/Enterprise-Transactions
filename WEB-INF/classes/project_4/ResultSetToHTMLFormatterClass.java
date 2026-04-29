/* Name: Matthew Dzirko
 Class: ResultSetToHTMLFormatterClass
*/
package project_4;

import java.sql.*;

public class ResultSetToHTMLFormatterClass {
	
	
	public static synchronized String getHtmlRows(ResultSet results) throws SQLException
	{
		StringBuffer htmlRows = new StringBuffer();
		ResultSetMetaData metaData = results.getMetaData();
		int colNum = metaData.getColumnCount();
		
		//set the table header row
		//append the HTML table header row to outbound htmlRows
		htmlRows.append("<tr class=\"headerow\">");
		
		for(int i = 1; i <= colNum; i++)
		{
			htmlRows.append("<th>");
			htmlRows.append( metaData.getColumnName(i));
			htmlRows.append("</th>");
		}
		//close of header row </th>
		htmlRows.append("</tr>");
		int count = 0;
		while(results.next()) {
			if(count%2==0) {
				htmlRows.append("<tr class=\"evenrow\">");
			}
			else {
				htmlRows.append("<tr class=\"oddrow\">");
				
			}
			
			for( int i=1; i<=colNum; i++) {
				htmlRows.append("<td>");
				htmlRows.append(results.getString(i));
				htmlRows.append("</td>");
			}
			htmlRows.append("</tr>");
			count++;	
		}
		
		return htmlRows.toString();
	}
}
