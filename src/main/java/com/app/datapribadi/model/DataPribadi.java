package com.app.datapribadi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;
import java.time.Period;

@Entity
@Table(name = "data_pribadi")
public class DataPribadi {

    @Id
    @NotBlank(message = "NIK tidak boleh kosong")
    @Pattern(regexp = "[0-9]+", message = "NIK hanya boleh berisi angka")
    private String nik;

    @NotBlank(message = "Nama lengkap tidak boleh kosong")
    @Column(name = "nama_lengkap")
    private String namaLengkap;

    @NotBlank(message = "Jenis kelamin tidak boleh kosong")
    @Column(name = "jenis_kelamin")
    private String jenisKelamin;

    @Column(name = "tanggal_lahir")
    private LocalDate tanggalLahir;

    @Column(columnDefinition = "TEXT")
    private String alamat;

    private String negara;

    // No-arg constructor
    public DataPribadi() {
    }

    // All-args constructor
    public DataPribadi(String nik, String namaLengkap, String jenisKelamin,
                       LocalDate tanggalLahir, String alamat, String negara) {
        this.nik = nik;
        this.namaLengkap = namaLengkap;
        this.jenisKelamin = jenisKelamin;
        this.tanggalLahir = tanggalLahir;
        this.alamat = alamat;
        this.negara = negara;
    }

    // Transient method to calculate age
    @Transient
    public int getUmur() {
        if (tanggalLahir == null) {
            return 0;
        }
        return Period.between(tanggalLahir, LocalDate.now()).getYears();
    }

    // Getters and Setters

    public String getNik() {
        return nik;
    }

    public void setNik(String nik) {
        this.nik = nik;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public LocalDate getTanggalLahir() {
        return tanggalLahir;
    }

    public void setTanggalLahir(LocalDate tanggalLahir) {
        this.tanggalLahir = tanggalLahir;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNegara() {
        return negara;
    }

    public void setNegara(String negara) {
        this.negara = negara;
    }

    @Override
    public String toString() {
        return "DataPribadi{" +
                "nik='" + nik + '\'' +
                ", namaLengkap='" + namaLengkap + '\'' +
                ", jenisKelamin='" + jenisKelamin + '\'' +
                ", tanggalLahir=" + tanggalLahir +
                ", alamat='" + alamat + '\'' +
                ", negara='" + negara + '\'' +
                ", umur=" + getUmur() +
                '}';
    }
}
