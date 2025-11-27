/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import model.Task;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
/**
 *
 * @author Hype GLK
 */
@WebServlet("/expired-tasks")
public class ExpiredTaskServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        System.out.println("=== EXPIRED TASKS PAGE ACCESSED ===");
        
        List<Task> expiredTasks = getExpiredTasks();
        System.out.println("Total expired tasks found: " + expiredTasks.size());
        
        request.setAttribute("expiredTasks", expiredTasks);
        request.getRequestDispatcher("/jsp/expired-tasks.jsp").forward(request, response);
    }
    
    private List<Task> getExpiredTasks() {
        List<Task> expiredTasks = new ArrayList<>();
        String sql = "SELECT * FROM tasks WHERE tenggat_waktu < NOW() AND status = 'Belum Selesai' ORDER BY tenggat_waktu DESC";
        
        try {
            java.sql.Connection conn = util.DatabaseConnection.getConnection();
            java.sql.Statement stmt = conn.createStatement();
            java.sql.ResultSet rs = stmt.executeQuery(sql);
            
            int count = 0;
            while (rs.next()) {
                count++;
                Task task = new Task();
                task.setId(rs.getInt("id"));
                task.setJudulTugas(rs.getString("judul_tugas"));
                task.setDeskripsi(rs.getString("deskripsi"));
                task.setMataKuliah(rs.getString("mata_kuliah"));
                task.setTenggatWaktu(rs.getTimestamp("tenggat_waktu"));
                task.setStatus(rs.getString("status"));
                task.setCreatedAt(rs.getTimestamp("created_at"));
                
                expiredTasks.add(task);
            }
            
            System.out.println("Total expired tasks from DB: " + count);
            
            rs.close();
            stmt.close();
            conn.close();
            
        } catch (Exception e) {
            System.out.println("ERROR in getExpiredTasks: " + e.getMessage());
            e.printStackTrace();
        }
        
        return expiredTasks;
    }
}