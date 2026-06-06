package com.app.datapribadi.service;

import com.app.datapribadi.model.DataPribadi;
import com.app.datapribadi.repository.DataPribadiRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DataPribadiService {

    private final DataPribadiRepository repository;

    // Constructor injection
    public DataPribadiService(DataPribadiRepository repository) {
        this.repository = repository;
    }

    public List<DataPribadi> findAll() {
        return repository.findAll();
    }

    public Optional<DataPribadi> findByNik(String nik) {
        return repository.findById(nik);
    }

    public DataPribadi save(DataPribadi data) {
        return repository.save(data);
    }

    public void deleteByNik(String nik) {
        repository.deleteById(nik);
    }

    public List<DataPribadi> search(String nik, String nama) {
        boolean nikEmpty = (nik == null || nik.trim().isEmpty());
        boolean namaEmpty = (nama == null || nama.trim().isEmpty());

        if (nikEmpty && namaEmpty) {
            return repository.findAll();
        } else if (nikEmpty) {
            return repository.findByNamaLengkapContainingIgnoreCase(nama.trim());
        } else if (namaEmpty) {
            return repository.findByNikContaining(nik.trim());
        } else {
            return repository.searchByNikAndNama(nik.trim(), nama.trim());
        }
    }

    public boolean existsByNik(String nik) {
        return repository.existsById(nik);
    }
}
