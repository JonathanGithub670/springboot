package com.app.datapribadi.repository;

import com.app.datapribadi.model.DataPribadi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DataPribadiRepository extends JpaRepository<DataPribadi, String> {

    @Query("SELECT d FROM DataPribadi d WHERE d.nik LIKE %:nik% AND LOWER(d.namaLengkap) LIKE LOWER(CONCAT('%', :nama, '%'))")
    List<DataPribadi> searchByNikAndNama(@Param("nik") String nik, @Param("nama") String nama);

    List<DataPribadi> findByNikContaining(String nik);

    List<DataPribadi> findByNamaLengkapContainingIgnoreCase(String namaLengkap);
}
