import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;
import com.mishra.*;
public class LoginServlet extends HttpServlet {
   public void doGet ( HttpServletRequest req, HttpServletResponse res )
      throws ServletException, IOException
   {	doPost(req, res);
   }
   public void doPost ( HttpServletRequest req, HttpServletResponse res )
      throws ServletException, IOException
   {
      PrintWriter output = res.getWriter();
      res.setContentType( "text/html" );
      String Username = req.getParameter( "UserName" );
      String Password = req.getParameter( "PassWord" );
      Account Acct = new Account(Username, Password);
      String CustomerName = Acct.signIn();
      if (!CustomerName.equals("")){
		  System.out.println("login username=" + Username);
          req.setAttribute("Username", Username);
		  req.setAttribute("CustomerName", CustomerName);
		  req.getRequestDispatcher("/afterlogin.jsp").forward(req, res);
      }else
           output.println("login failed");
   }
}