<!doctype html>
<%
	String message = (String) session.getAttribute("message");
	if (message == null) message = "";
%>

<html>
<head>
   <title>Enterprise System - Accountant</title>
   <meta charset="utf-8" />
   <style>
	    body {background-color: black; font-family: Arial; text-align: center;}
	    h1 {color:red; font-size:28pt;}
	    h2 {color:cyan; font-size:24pt;}
	    input[type="submit"] {color:lime;}
	    input[type="reset"] {color:red;}
	    p {color:white; font-size:13pt;}
        table {font-family: Verdana; border:3px solid slategray;}
        th, td {padding: 5px; border: 1px solid black;}
        .highlight {color:red;}
        .bold {color:blue;}
        .main {color:white;}
        .evenrow {background:#CCCCCC;}
        .oddrow {background:#FFFFFF;}
        .headerow {background:#FF0000;}
        #bl {color: #708090;}
	</style>
	
	<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
	<script type="text/javascript">
		function eraseData(){
			$("#data").remove();
		}
	</script>
</head>
<body>
   <h1>Welcome to the Enterprise System</h1>
   <h2>A Servlet/JSP-based Multi-tiered Enterprise Application Using A Tomcat Container</h2>
   <hr>
   <p class="main">
   	You are connected to the Project 4 Enterprise System database as an <span class="highlight">accountant-level</span> user. <br />
   	Please choose from the following stored procedures to execute.
   </p>
   
   <form action="/project4/AccountantUserApp" method="post">
       <input type="radio" name="cmdValue" value="1" />
       <label class="main"><span class="bold">Get The Maximum Status Value Of All Suppliers</span>(Returns a maximum value)</label><br><br>

       <input type="radio" name="cmdValue" value="2" />
       <label class="main"><span class="bold">Get The Total Weight Of All Parts</span>(Returns a sum)</label><br><br>

       <input type="radio" name="cmdValue" value="3" />
       <label class="main"><span class="bold">Get THe Total Number of Shipments</span>(Returns the current number of shipments in total)</label><br><br>

       <input type="radio" name="cmdValue" value="4" />
       <label class="main"><span class="bold">Get The Name And Number Of Workers Of The Job With The Most Workers</span>(Returns two values)</label><br><br>

       <input type="radio" name="cmdValue" value="5" />
       <label class="main"><span class="bold">List The Name And Status Of Every Supplier</span>(Returns a list of supplier names with their current status)</label><br><br>

       <input type="submit" value="Execute Command" />
       <input type="button" value="Clear Results" onclick="javascript:eraseData();" />
   </form>

   <hr>
   <center>
   <p><b class="main">Execution Results:</b></p>
   <table id="data">
       <%=message%>
   </table>
   </center>
</body>
</html>