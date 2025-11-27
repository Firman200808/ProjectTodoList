<%-- 
    Document   : task-list
    Created on : Nov 17, 2025, 9:06:35 PM
    Author     : Hype GLK
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
    SimpleDateFormat displayFormat = new SimpleDateFormat("EEEE, dd MMMM yyyy 'pukul' HH:mm");
%>
<!DOCTYPE html>
<html>
<head>
    <title>To-Do List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <style>
        .expired-warning {
            animation: pulse 2s infinite;
            border-left: 4px solid #dc3545 !important;
        }
        
        @keyframes pulse {
            0% { box-shadow: 0 0 0 0 rgba(220, 53, 69, 0.4); }
            70% { box-shadow: 0 0 0 10px rgba(220, 53, 69, 0); }
            100% { box-shadow: 0 0 0 0 rgba(220, 53, 69, 0); }
        }
        
        .auto-cleanup-alert {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
        }
    </style>
</head>
<body>
    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h1><i class="fas fa-tasks me-2"></i>Daftar Tugas</h1>
            <div>
                <a href="expired-tasks" class="btn btn-outline-warning me-2">
                    <i class="fas fa-history me-1"></i>Lihat Lewat Tenggat
                </a>
                <a href="tasks?action=cleanup" class="btn btn-warning me-2" 
                   onclick="return confirm('Bersihkan semua tugas yang sudah lewat tenggat waktu?')">
                    <i class="fas fa-broom me-1"></i>Bersihkan Otomatis
                </a>
                <a href="tasks?action=new" class="btn btn-primary">
                    <i class="fas fa-plus me-1"></i>Tambah Tugas Baru
                </a>
            </div>
        </div>

        <!-- Notifikasi Cleanup -->
        <c:if test="${param.message == 'cleanup_success'}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <i class="fas fa-check-circle me-2"></i>
                <strong>Berhasil!</strong> Tugas yang sudah lewat tenggat waktu telah dibersihkan.
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <!-- Notifikasi Tugas yang Akan Berakhir -->
        <c:if test="${not empty expiringTasks}">
            <div class="alert alert-warning alert-dismissible fade show" role="alert">
                <h6><i class="fas fa-exclamation-triangle me-2"></i>Peringatan!</h6>
                Ada <strong>${expiringTasks.size()}</strong> tugas yang akan segera berakhir dalam 1 jam!
                <ul class="mb-0 mt-2">
                    <c:forEach var="expTask" items="${expiringTasks}">
                        <li><strong>${expTask.judulTugas}</strong> - ${expTask.mataKuliah}</li>
                    </c:forEach>
                </ul>
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <c:if test="${param.message == 'success'}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                Operasi berhasil dilakukan!
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <div class="row">
            <c:forEach var="task" items="${tasks}">
                <%
                    java.util.Date now = new java.util.Date();
                    java.util.Date tenggat = ((model.Task) pageContext.getAttribute("task")).getTenggatWaktu();
                    long diff = tenggat.getTime() - now.getTime();
                    long hours = diff / (1000 * 60 * 60);
                    long minutes = (diff % (1000 * 60 * 60)) / (1000 * 60);
                    
                    String cardClass = "";
                    String timeWarning = "";
                    boolean isExpiring = false;
                    
                    if (hours < 1 && diff > 0) {
                        cardClass = "expired-warning";
                        timeWarning = "Akan berakhir dalam " + minutes + " menit!";
                        isExpiring = true;
                    } else if (hours >= 1 && hours <= 24) {
                        cardClass = "soon";
                        timeWarning = "Akan berakhir dalam " + hours + " jam";
                    }
                %>
                <div class="col-md-6 col-lg-4">
                    <div class="card ${task.status == 'Selesai' ? 'completed' : ''} <%=cardClass%>">
                        <div class="card-body">
                            <!-- Warning Badge untuk tugas yang hampir expired -->
                            <% if (isExpiring) { %>
                                <div class="badge bg-danger mb-2">
                                    <i class="fas fa-exclamation-circle me-1"></i><%= timeWarning %>
                                </div>
                            <% } %>
                            
                            <div class="d-flex justify-content-between align-items-start mb-2">
                                <h5 class="card-title">${task.judulTugas}</h5>
                                <span class="badge bg-secondary">${task.mataKuliah}</span>
                            </div>
                            
                            <p class="card-text">${task.deskripsi}</p>
                            
                            <div class="mb-3">
                                <small class="text-muted">
                                    <i class="fas fa-clock me-1"></i>
                                    <%= displayFormat.format(tenggat) %>
                                </small>
                                <% if (!timeWarning.isEmpty() && !isExpiring) { %>
                                    <br><small class="text-warning"><i class="fas fa-info-circle me-1"></i><%= timeWarning %></small>
                                <% } %>
                            </div>
                            
                            <div class="d-flex justify-content-between align-items-center">
                                <span class="badge ${task.status == 'Selesai' ? 'bg-success' : 'bg-warning'}">
                                    ${task.status}
                                </span>
                                
                                <div>
                                    <c:if test="${task.status != 'Selesai'}">
                                        <a href="tasks?action=updateStatus&id=${task.id}&status=Selesai" 
                                           class="btn btn-success btn-sm me-1" title="Tandai Selesai">
                                            <i class="fas fa-check"></i>
                                        </a>
                                    </c:if>
                                    
                                    <a href="tasks?action=edit&id=${task.id}" 
                                       class="btn btn-primary btn-sm me-1" title="Edit">
                                        <i class="fas fa-edit"></i>
                                    </a>
                                    
                                    <a href="tasks?action=delete&id=${task.id}" 
                                       class="btn btn-danger btn-sm" 
                                       onclick="return confirm('Yakin ingin menghapus tugas ini?')" title="Hapus">
                                        <i class="fas fa-trash"></i>
                                    </a>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </c:forEach>
            
            <c:if test="${empty tasks}">
                <div class="col-12">
                    <div class="text-center py-5">
                        <i class="fas fa-clipboard-check fa-3x text-muted mb-3"></i>
                        <h4 class="text-muted">Tidak ada tugas aktif</h4>
                        <p class="text-muted">Semua tugas sudah selesai atau belum ada tugas yang ditambahkan</p>
                        <a href="tasks?action=new" class="btn btn-primary">
                            <i class="fas fa-plus me-1"></i>Tambah Tugas Baru
                        </a>
                    </div>
                </div>
            </c:if>
        </div>

        

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Auto refresh halaman setiap 5 menit untuk update status expired
        setTimeout(function() {
            window.location.reload();
        }, 300000); // 5 menit
        
        // Notifikasi untuk tugas yang hampir expired
        document.addEventListener('DOMContentLoaded', function() {
            const expiringCards = document.querySelectorAll('.expired-warning');
            if (expiringCards.length > 0) {
                setTimeout(function() {
                    alert('Ada tugas yang akan segera berakhir! Segera selesaikan.');
                }, 2000);
            }
        });
    </script>
</body>
</html>