/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.Task;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Hype GLK
 */
public class TaskDAO {
    
    // Create
    public boolean addTask(Task task) {
        String sql = "INSERT INTO tasks (judul_tugas, deskripsi, mata_kuliah, tenggat_waktu, status) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, task.getJudulTugas());
            stmt.setString(2, task.getDeskripsi());
            stmt.setString(3, task.getMataKuliah());
            stmt.setTimestamp(4, new Timestamp(task.getTenggatWaktu().getTime()));
            stmt.setString(5, task.getStatus());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Read All - HANYA tugas yang MASIH AKTIF (belum expired)
    public List<Task> getAllTasks() {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM tasks WHERE tenggat_waktu > NOW() AND status = 'Belum Selesai' ORDER BY tenggat_waktu ASC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Task task = new Task();
                task.setId(rs.getInt("id"));
                task.setJudulTugas(rs.getString("judul_tugas"));
                task.setDeskripsi(rs.getString("deskripsi"));
                task.setMataKuliah(rs.getString("mata_kuliah"));
                task.setTenggatWaktu(rs.getTimestamp("tenggat_waktu"));
                task.setStatus(rs.getString("status"));
                task.setCreatedAt(rs.getTimestamp("created_at"));
                
                tasks.add(task);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return tasks;
    }
    
    // Read Single - untuk edit (ambil semua tanpa filter)
    public Task getTaskById(int id) {
        String sql = "SELECT * FROM tasks WHERE id = ?";
        Task task = null;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                task = new Task();
                task.setId(rs.getInt("id"));
                task.setJudulTugas(rs.getString("judul_tugas"));
                task.setDeskripsi(rs.getString("deskripsi"));
                task.setMataKuliah(rs.getString("mata_kuliah"));
                task.setTenggatWaktu(rs.getTimestamp("tenggat_waktu"));
                task.setStatus(rs.getString("status"));
                task.setCreatedAt(rs.getTimestamp("created_at"));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return task;
    }
    
    // Update
    public boolean updateTask(Task task) {
        String sql = "UPDATE tasks SET judul_tugas=?, deskripsi=?, mata_kuliah=?, tenggat_waktu=?, status=? WHERE id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, task.getJudulTugas());
            stmt.setString(2, task.getDeskripsi());
            stmt.setString(3, task.getMataKuliah());
            stmt.setTimestamp(4, new Timestamp(task.getTenggatWaktu().getTime()));
            stmt.setString(5, task.getStatus());
            stmt.setInt(6, task.getId());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Delete
    public boolean deleteTask(int id) {
        String sql = "DELETE FROM tasks WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}