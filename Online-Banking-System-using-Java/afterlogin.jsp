<%@ page import="java.io.*" %>
<%@ page import="java.util.*" %>
<%@ page import="java.lang.*" %>
<%@ page import="com.mishra.*" %>
<%
	String Username = (String)request.getAttribute("Username");
	if (Username == null) Username = "";
	String Name = (String)request.getAttribute("CustomerName");
	if (Name == null) Name = "";
%>
<HTML>
<HEAD>
<STYLE>
	ul{list-style-type: none; padding: 2%;}
	li{display: inline; padding: 2%;}
</STYLE>
</HEAD>
<BODY>
<h4 ALIGN='center'>Welcome to your link page</h4>
<div id='navigation'>
<ul>
<li><A HREF='AccountOverview.jsp?UserID=<%=Username%>&CustomerName=<%=Name%>' TARGET='display'>Account Overview</A></li>
<li><A HREF='OpenBankAccount.jsp?UserID=<%=Username%>&CustomerName=<%=Name%>' TARGET='display'>Open Bank Account</A></li>
<li><A HREF='Withdraw.jsp?UserID=<%=Username%>&CustomerName=<%=Name%>' TARGET='display'>Withdraw</A></li>
<li><A HREF='Deposit.jsp?UserID=<%=Username%>&CustomerName=<%=Name%>' TARGET='display'>Deposit</A></li>
<li><A HREF='Transfer.jsp?UserID=<%=Username%>&CustomerName=<%=Name%>' TARGET='display'>Transfer</A></li>
<li><A HREF='InquireTransactions.jsp?UserID=<%=Username%>&CustomerName=<%=Name%>' TARGET='display'>Inquire Transaction</A></li>
<li><A HREF='index.html' TARGET='_top'>Logout</A></li>
</ul>
</div>
</BODY>
</HTML>