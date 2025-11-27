/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import dao.TaskDAO;
import model.Task;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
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
@WebServlet("/tasks")
public class TaskServlet extends HttpServlet {
    private TaskDAO taskDAO;
    private SimpleDateFormat dateFormat;

    @Override
    public void init() {
        taskDAO = new TaskDAO();
        dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "list";
        }
        
        switch (action) {
            case "new":
                showNewForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteTask(request, response);
                break;
            case "updateStatus":
                updateTaskStatus(request, response);
                break;
            default:
                listTasks(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("insert".equals(action)) {
            insertTask(request, response);
        } else if ("update".equals(action)) {
            updateTask(request, response);
        }
    }
    
    // Method untuk menampilkan daftar tugas (HANYA yang aktif)
    private void listTasks(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Task> tasks = taskDAO.getAllTasks();
        request.setAttribute("tasks", tasks);
        request.getRequestDispatcher("/jsp/task-list.jsp").forward(request, response);
    }
    
    // Method untuk menampilkan form tambah tugas baru
    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/jsp/task-form.jsp").forward(request, response);
    }
    
    // Method untuk menampilkan form edit tugas
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Task task = taskDAO.getTaskById(id);
            
            System.out.println("Editing task ID: " + id);
            System.out.println("Task found: " + (task != null));
            
            if (task != null) {
                request.setAttribute("task", task);
                request.getRequestDispatcher("/jsp/task-form.jsp").forward(request, response);
            } else {
                response.sendRedirect("tasks?message=task_not_found");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format: " + request.getParameter("id"));
            response.sendRedirect("tasks?message=invalid_id");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("tasks?message=error");
        }
    }
    
    // Method untuk insert tugas baru
    private void insertTask(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String judulTugas = request.getParameter("judulTugas");
        String deskripsi = request.getParameter("deskripsi");
        String mataKuliah = request.getParameter("mataKuliah");
        String tenggatWaktuStr = request.getParameter("tenggatWaktu");
        
        System.out.println("Inserting new task:");
        System.out.println("Judul: " + judulTugas);
        System.out.println("Mata Kuliah: " + mataKuliah);
        System.out.println("Tenggat: " + tenggatWaktuStr);
        
        try {
            Date tenggatWaktu = dateFormat.parse(tenggatWaktuStr);
            Task newTask = new Task(judulTugas, deskripsi, mataKuliah, tenggatWaktu);
            
            if (taskDAO.addTask(newTask)) {
                System.out.println("Insert SUCCESS");
                response.sendRedirect("tasks?message=success");
            } else {
                System.out.println("Insert FAILED");
                response.sendRedirect("tasks?message=error");
            }
            
        } catch (ParseException e) {
            System.out.println("Error parsing date: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("tasks?message=date_error");
        } catch (Exception e) {
            System.out.println("Error in insert: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("tasks?message=error");
        }
    }
    
    // Method untuk update tugas
    private void updateTask(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        System.out.println("=== UPDATE TASK STARTED ===");
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String judulTugas = request.getParameter("judulTugas");
            String deskripsi = request.getParameter("deskripsi");
            String mataKuliah = request.getParameter("mataKuliah");
            String tenggatWaktuStr = request.getParameter("tenggatWaktu");
            String status = request.getParameter("status");
            
            System.out.println("ID: " + id);
            System.out.println("Judul: " + judulTugas);
            System.out.println("Mata Kuliah: " + mataKuliah);
            System.out.println("Tenggat: " + tenggatWaktuStr);
            System.out.println("Status: " + status);
            
            Date tenggatWaktu = dateFormat.parse(tenggatWaktuStr);
            Task task = new Task(judulTugas, deskripsi, mataKuliah, tenggatWaktu);
            task.setId(id);
            task.setStatus(status);
            
            System.out.println("Task object created for update");
            
            if (taskDAO.updateTask(task)) {
                System.out.println("Update SUCCESS");
                response.sendRedirect("tasks?message=success");
            } else {
                System.out.println("Update FAILED");
                response.sendRedirect("tasks?message=error");
            }
            
        } catch (ParseException e) {
            System.out.println("Error parsing date in update: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("tasks?message=date_error");
        } catch (Exception e) {
            System.out.println("Error in update: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("tasks?message=error");
        }
    }
    
    // Method untuk delete tugas
    private void deleteTask(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            System.out.println("Deleting task ID: " + id);
            
            if (taskDAO.deleteTask(id)) {
                System.out.println("Delete SUCCESS");
                response.sendRedirect("tasks?message=success");
            } else {
                System.out.println("Delete FAILED");
                response.sendRedirect("tasks?message=error");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format for delete: " + request.getParameter("id"));
            response.sendRedirect("tasks?message=invalid_id");
        } catch (Exception e) {
            System.out.println("Error in delete: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("tasks?message=error");
        }
    }
    
    // Method untuk update status tugas
    private void updateTaskStatus(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String status = request.getParameter("status");
            
            System.out.println("Updating status - ID: " + id + ", Status: " + status);
            
            Task task = taskDAO.getTaskById(id);
            if (task != null) {
                task.setStatus(status);
                if (taskDAO.updateTask(task)) {
                    System.out.println("Status update SUCCESS");
                    response.sendRedirect("tasks?message=success");
                } else {
                    System.out.println("Status update FAILED");
                    response.sendRedirect("tasks?message=error");
                }
            } else {
                System.out.println("Task not found for status update");
                response.sendRedirect("tasks?message=task_not_found");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format for status update: " + request.getParameter("id"));
            response.sendRedirect("tasks?message=invalid_id");
        } catch (Exception e) {
            System.out.println("Error in status update: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("tasks?message=error");
        }
    }
}