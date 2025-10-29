package com.mycompany.modulos_login;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import static java.lang.System.out;
import java.sql.*;

@WebServlet("/Login")
public class Login extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        out.println("Servlet ejecutado correctamente");
        PrintWriter out = response.getWriter();

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/web_login", "root", ""); // ajusta tu usuario/clave

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM usuarios WHERE correo=? AND clave=?");
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<h2>✅ Bienvenido, " + email + "</h2>");
            } else {
                out.println("<h3>❌ Usuario o contraseña incorrectos.</h3>");
                out.println("<a href='index.html'>Volver</a>");
            }

            con.close();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace(); // 👈 Muy importante para ver errores en consola
            out.println("<h3>Error en el servidor: " + e.getMessage() + "</h3>");
        }
    }
}
