<!--
-->
<%@ page import="java.io.*" %>
<%@ page import="java.util.*" %>
<%@ page import="java.lang.*" %>
<%@ page import="com.mishra.*" %>
<%
    String UName = request.getParameter( "UserID" );
    if (UName == null) UName = "";
    String Name = request.getParameter("CustomerName");
    if (Name == null) Name = "";

    CheckingAccount ca = new CheckingAccount();
    String caNumber = ca.getAccno(UName);
    float caBalance = ca.getBalance();

    SavingAccount sa = new SavingAccount();
    String saNumber = sa.getAccno(UName);
    float saBalance = sa.getBalance();
%>
<HTML><HEAD></HEAD>
<BODY>
    <FORM NAME="AccountOverviewForm" ACTION="" METHOD ="POST">
        <INPUT TYPE='hidden' NAME='UserID' VALUE='<%=UName%>'>
        <TABLE cellPadding=3 ALIGN='center'>
            <TR bgcolor='#F1F1FD'>
                <td> Account Type</td>
		<td> Account Number</td>
          	<td> Balance</td>
            </TR>
            <TR bgcolor='#F1F1FD'>
	        <td>Checking Account</td>
		<td><%= (caNumber != null && caNumber.length() >= 4) ? caNumber.substring(caNumber.length()-4) : (caNumber != null ? caNumber : "N/A") %></td>
		<td><%= caBalance %></td>
            </TR>
            <TR bgcolor='#F1F1FD'>
	    	<td>Saving Account</td>
		<td><%= (saNumber != null && saNumber.length() >= 4) ? saNumber.substring(saNumber.length()-4) : (saNumber != null ? saNumber : "N/A") %></td>
		<td><%= saBalance %></td>
            </TR>
            </TABLE><BR>
		<CENTER><INPUT TYPE="SUBMIT" NAME='submitBNTN' VALUE='Refresh'></CENTER><BR>
	</FORM>
	</BODY>
	</HTML>
<SCRIPT LANGUAGE='JavaScript'>
</SCRIPT>