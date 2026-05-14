package com.practice;

import com.google.gson.Gson;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/api/users")
public class UserServlet extends HttpServlet {
    private final Gson gson = new Gson();

    private void setAccessControlHeaders(HttpServletResponse response) {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setContentType("application/json");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        setAccessControlHeaders(response);
        List<String> users = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT uname FROM users");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                users.add(rs.getString("uname"));
            }

            String jsonOutput = gson.toJson(users);
            response.setStatus(200);
            response.getWriter().write(jsonOutput);
        } catch (Exception e) {
            response.setStatus(500);
            response.getWriter().write(e.getMessage());
            System.out.println(e);
        }
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        setAccessControlHeaders(response);

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO users (uname) VALUES (?)")) {

            ps.setString(1, request.getParameter("username"));
            ResultSet rs = ps.executeQuery();

            response.setStatus(201);
            response.getWriter().write("User created");
        } catch (Exception e) {
            response.setStatus(500);
            response.getWriter().write(e.getMessage());
            System.out.println(e);
        }
    }
}
