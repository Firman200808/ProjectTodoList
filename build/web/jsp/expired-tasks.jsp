<%-- 
    Document   : expired-tasks
    Created on : Nov 18, 2025, 10:29:25 PM
    Author     : Hype GLK
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%
    SimpleDateFormat displayFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Tugas Lewat Tenggat</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h1><i class="fas fa-history me-2"></i>Tugas Lewat Tenggat</h1>
            <a href="tasks" class="btn btn-primary">
                <i class="fas fa-arrow-left me-1"></i>Kembali ke Todo List
            </a>
        </div>

        <!-- Debug Info -->
        <div class="alert alert-info">
            <h6><i class="fas fa-bug me-2"></i>Debug Information</h6>
            <p class="mb-0">
                Jumlah tugas expired ditemukan: <strong>${expiredTasks.size()}</strong>
            </p>
        </div>

        <c:if test="${not empty expiredTasks}">
            <div class="row">
                <c:forEach var="task" items="${expiredTasks}">
                    <div class="col-md-6 mb-3">
                        <div class="card border-danger">
                            <div class="card-header bg-danger text-white">
                                <i class="fas fa-exclamation-triangle me-2"></i>LEWAT TENGAT
                            </div>
                            <div class="card-body">
                                <h5 class="card-title">${task.judulTugas}</h5>
                                <p class="card-text">${task.deskripsi}</p>
                                <p class="card-text">
                                    <strong>Mata Kuliah:</strong> ${task.mataKuliah}<br>
                                    <strong>Tenggat:</strong> 
                                    <%
                                        if (pageContext.findAttribute("task") != null) {
                                            model.Task t = (model.Task) pageContext.getAttribute("task");
                                            out.print(displayFormat.format(t.getTenggatWaktu()));
                                        }
                                    %><br>
                                    <strong>Status:</strong> <span class="badge bg-warning">${task.status}</span>
                                </p>
                                <div class="mt-3">
                                    <a href="tasks?action=updateStatus&id=${task.id}&status=Selesai" 
                                       class="btn btn-success btn-sm">
                                        <i class="fas fa-check me-1"></i>Tandai Selesai
                                    </a>
                                    <a href="tasks?action=delete&id=${task.id}" 
                                       class="btn btn-danger btn-sm"
                                       onclick="return confirm('Hapus tugas ini?')">
                                        <i class="fas fa-trash me-1"></i>Hapus
                                    </a>
                                </div>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:if>

        <c:if test="${empty expiredTasks}">
            <div class="alert alert-warning text-center">
                <i class="fas fa-info-circle fa-3x mb-3 text-warning"></i>
                <h3>Tidak Ada Tugas yang Lewat Tenggat</h3>
                <p>Semua tugas masih aktif atau sudah diselesaikan sebelum tenggat waktu.</p>
                <a href="tasks" class="btn btn-primary">Kembali ke Todo List</a>
            </div>
        </c:if>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>