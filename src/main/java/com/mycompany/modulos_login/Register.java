package com.mycompany.modulos_login;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/Register")
public class Register extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String url = "jdbc:mysql://localhost:3306/web_login";
        String username = "root";
        String passworddb = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Register.class.getName()).log(Level.SEVERE, null, ex);
        }

        try (Connection conn = DriverManager.getConnection(url, username, passworddb)) {

           
            String checkUser = "SELECT * FROM usuarios WHERE correo = ?";
            try (PreparedStatement checkStmt = conn.prepareStatement(checkUser)) {
                checkStmt.setString(1, email);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next()) {
                    response.setContentType("text/html;charset=UTF-8");
                    try (PrintWriter out = response.getWriter()) {
                        out.println("<html><body>");
                        out.println("<h3>❌ Este correo ya está registrado.</h3>");
                        out.println("<a href='register.jsp'>Volver al registro</a>");
                        out.println("</body></html>");
                    }
                    return; // Detener el proceso aquí
                }
            }

            String insertSQL = "INSERT INTO usuarios (correo, clave) VALUES (?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
                pstmt.setString(1, email);
                pstmt.setString(2, password); 
                int filas = pstmt.executeUpdate();

                if (filas > 0) {
                    response.setContentType("text/html;charset=UTF-8");
                    try (PrintWriter out = response.getWriter()) {
                        out.println("<html><body>");
                        out.println("<h2>bienvenido</h2>");
                        out.println("<a href='login.jsp'>Iniciar sesión</a>");
                        out.println("</body></html>");
                    }
                } else {
                    response.setContentType("text/html;charset=UTF-8");
                    try (PrintWriter out = response.getWriter()) {
                        out.println("<html><body>");
                        out.println("<h3>❌ Error al registrar el usuario.</h3>");
                        out.println("</body></html>");
                    }
                }
            }

        } catch (SQLException ex) {
            Logger.getLogger(Register.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
