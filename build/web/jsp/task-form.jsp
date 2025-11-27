<%-- 
    Document   : task-form
    Created on : Nov 17, 2025, 9:09:38 PM
    Author     : Hype GLK
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
    String tenggatWaktuValue = "";
%>
<!DOCTYPE html>
<html>
<head>
    <title>${task == null ? 'Tambah' : 'Edit'} Tugas</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
    <div class="container mt-4">
        <div class="row justify-content-center">
            <div class="col-md-8">
                <div class="card">
                    <div class="card-header">
                        <h4 class="mb-0">
                            <i class="fas ${task == null ? 'fa-plus' : 'fa-edit'} me-2"></i>
                            ${task == null ? 'Tambah Tugas Baru' : 'Edit Tugas'}
                        </h4>
                    </div>
                    <div class="card-body">
                        <form action="tasks" method="post">
                            <input type="hidden" name="action" value="${task == null ? 'insert' : 'update'}">
                            <c:if test="${task != null}">
                                <input type="hidden" name="id" value="${task.id}">
                            </c:if>

                            <div class="mb-3">
                                <label for="judulTugas" class="form-label">Judul Tugas *</label>
                                <input type="text" class="form-control" id="judulTugas" name="judulTugas" 
                                       value="${task.judulTugas}" required>
                            </div>

                            <div class="mb-3">
                                <label for="mataKuliah" class="form-label">Mata Kuliah *</label>
                                <input type="text" class="form-control" id="mataKuliah" name="mataKuliah" 
                                       value="${task.mataKuliah}" required>
                            </div>

                            <div class="mb-3">
                                <label for="deskripsi" class="form-label">Deskripsi</label>
                                <textarea class="form-control" id="deskripsi" name="deskripsi" 
                                          rows="3">${task.deskripsi}</textarea>
                            </div>

                            <div class="mb-3">
                                <label for="tenggatWaktu" class="form-label">Tenggat Waktu *</label>
                                <input type="datetime-local" class="form-control" id="tenggatWaktu" 
                                       name="tenggatWaktu" value="<%= tenggatWaktuValue %>" required>
                            </div>

                            

                            <div class="d-flex justify-content-between">
                                <a href="tasks" class="btn btn-secondary">
                                    <i class="fas fa-arrow-left me-1"></i>Kembali
                                </a>
                                <button type="submit" class="btn btn-primary">
                                    <i class="fas fa-save me-1"></i>
                                    ${task == null ? 'Simpan' : 'Update'}
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
