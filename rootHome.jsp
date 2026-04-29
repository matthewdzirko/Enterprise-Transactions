<!doctype html>
<%
	String sqlStatement = (String) session.getAttribute("sqlStatement");
	if (sqlStatement == null) sqlStatement = "select * from suppliers";
	String message = (String) session.getAttribute("message");
	if(message == null) message = " ";
	
%>



<!-- WelcomeServlet.html -->
<html >
<head>
   <title>Project 4 Enterprise System - Client</title>
   <meta charset="utf-8" />
   <style>
    <!--
	    body{background-color: black; font-family: Arial; text-align: center;}
	    h1{color:red; font-size:28pt;}
	    h2{color:cyan; font-size:24pt;}
	    input[type="submit"]{color:lime;}
	    input[type="reset"]{color:red}
	    p{color:black; font-size:13pt;}
        table{font-family: Verdana; border:3px solid slategray;}
        textarea {background:blue; color:white; font-family: Verdana; font-size:15pt; width: 900px; height: 275px;}
        
        th, td {padding: 5px; border: 1px solid black;}
        .highlight{color:red;}
        .main {color:white;}
        .evenrow{background: #CCCCCC;}
        .oddrow{background:#FFFFFF;}
        .headerow{background:#FF0000;}
        #bl {color: #708090;}
	-->
	</style>

<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script type="text/javascript">
	function eraseText(){
	$("#cmd").html("");
	}
	</script>	
	
	<script type="text/javascript">
		function eraseData(){
		$("#data").remove();
		}
	</script>
	
</head>
<body>
   <h1>Project 4 Enterprise System</h1>
   <h2>A Servlet/JSP-based Multi-tiered Enterprise Application Using A Tomcat Contained</h2>
   <hr>
   <p class="main">You are connected to the Project 4 Enterprise System database as a <span class="highlight">root-level</span>
   user. <br />
   Please enter any SQL query or update command in the box below. <br />
   <br />
   </p>
   <form action = "/project4/RootUserApp" method = "post">
       <textarea id="cmd" name="sqlStatement" cols = 60 rows = 8><%=sqlStatement%></textarea><br>
           <input type ="submit" value ="Execute Command" />
       		<input type="reset" value="Reset Form" onclick="javascript:eraseText();" /> &nbsp; &nbsp; &nbsp;
       		<input type="button" value="Clear Results" onclick="javascript:eraseData();" />
	
	</form>
	<p class="main"><br /> All execution results will appear below this line</p>
	<hr>
	<center>
	<p>
	<b class="main">Execution Results:</b><br>
	<table id="data">
		<%=message%>
	</table>
	</p>
	</center>
</body>
</html>