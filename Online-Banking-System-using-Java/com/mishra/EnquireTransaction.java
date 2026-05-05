package com.mishra;
import java.util.*;
import java.sql.*;
import com.mishra.*;
public class EnquireTransaction {
	public Vector[] FetchTransaction(String Uname, String StartDate, String EndDate) {
		boolean done = !StartDate.equals("") && !EndDate.equals("");
		Vector C_Names = new Vector();
		Vector Rows = new Vector();
		try {
			if (done)
			{
			  C_Names.addElement("Trans_Number");
			  C_Names.addElement("Trans_Amount");
			  C_Names.addElement("Trans_Time");
			  C_Names.addElement("Trans_Date");
			  C_Names.addElement("From_Acc");
			  C_Names.addElement("To_Acc");
			  C_Names.addElement("Trans_Type");
			  DBConnection ToDB = new DBConnection();
			  Connection DBConn = ToDB.openConn();
			  Statement stmt = DBConn.createStatement();
			  String SQL_Command = " SELECT * FROM Transactions WHERE CustomerID = '"+Uname+"' AND TransactionDate BETWEEN '"+StartDate+"' AND '"+EndDate+"'";
	          ResultSet rslt = stmt.executeQuery(SQL_Command);
	          ResultSetMetaData rsmd = rslt.getMetaData();
	          while(rslt.next())
	          {
				  Rows.addElement(ToDB.getNextRow(rslt,rsmd));
		  	  }
		  	  stmt.close();
		   	  ToDB.closeConn();
			}
		}
	 	 	catch(java.sql.SQLException e)
		 	{
		 	 System.out.println("SQLException: " + e);
		   	}
		 	catch (java.lang.Exception e)
		 	{
		 	 System.out.println("Exception: " + e);
		 	 e.printStackTrace ();
			}
		Vector[] TransInfo = new Vector[2];
		TransInfo[0] = C_Names;
		TransInfo[1] = Rows;
		return TransInfo;
}
}