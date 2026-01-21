package com.platinum;



import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String user = request.getParameter("txtUsuario");
        String pass = request.getParameter("txtPass");
        
        try {
           
            Connection cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Cuentas_clientes", "root", "1234");
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM usuario WHERE nombreUsuario=? AND password=?");
            ps.setString(1, user);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()) {
                response.sendRedirect("menu.jsp");
            } else {
                response.sendRedirect("index.jsp?error=1");
            }
            cn.close(); 
        } catch (Exception e) { 
            e.printStackTrace(); 
        }
    } 
} 
