/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.util.Date;

/**
 *
 * @author Hype GLK
 */
public class Task {
    private int id;
    private String judulTugas;
    private String deskripsi;
    private String mataKuliah;
    private Date tenggatWaktu;
    private String status;
    private Date createdAt;

    // Constructors
    public Task() {}

    public Task(String judulTugas, String deskripsi, String mataKuliah, Date tenggatWaktu) {
        this.judulTugas = judulTugas;
        this.deskripsi = deskripsi;
        this.mataKuliah = mataKuliah;
        this.tenggatWaktu = tenggatWaktu;
        this.status = "Belum Selesai";
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getJudulTugas() { return judulTugas; }
    public void setJudulTugas(String judulTugas) { this.judulTugas = judulTugas; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    public String getMataKuliah() { return mataKuliah; }
    public void setMataKuliah(String mataKuliah) { this.mataKuliah = mataKuliah; }

    public Date getTenggatWaktu() { return tenggatWaktu; }
    public void setTenggatWaktu(Date tenggatWaktu) { this.tenggatWaktu = tenggatWaktu; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}