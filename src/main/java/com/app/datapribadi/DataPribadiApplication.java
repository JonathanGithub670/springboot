package com.app.datapribadi;

import com.app.datapribadi.model.DataPribadi;
import com.app.datapribadi.repository.DataPribadiRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class DataPribadiApplication {

    public static void main(String[] args) {
        SpringApplication.run(DataPribadiApplication.class, args);
    }

    @Bean
    public CommandLineRunner seedData(DataPribadiRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                DataPribadi data1 = new DataPribadi(
                        "3201010101900001",
                        "Lionel Messi",
                        "Laki-laki",
                        LocalDate.of(1987, 6, 24),
                        "Jl. Rosario No. 10",
                        "Lainnya"
                );

                DataPribadi data2 = new DataPribadi(
                        "3201010101900002",
                        "Cristiano Ronaldo",
                        "Laki-laki",
                        LocalDate.of(1985, 2, 5),
                        "Jl. Funchal No. 7",
                        "Lainnya"
                );

                DataPribadi data3 = new DataPribadi(
                        "3201010101900003",
                        "Siti Nurhaliza",
                        "Perempuan",
                        LocalDate.of(1979, 1, 11),
                        "Jl. Kuala Lumpur No. 5",
                        "Malaysia"
                );

                repository.save(data1);
                repository.save(data2);
                repository.save(data3);

                System.out.println("=== Sample data seeded successfully ===");
            }
        };
    }
}
