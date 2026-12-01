package com.packt.cardatabase;

import com.packt.cardatabase.domain.AppUser;
import com.packt.cardatabase.domain.AppUserRepository;
import com.packt.cardatabase.domain.Car;
import com.packt.cardatabase.domain.CarRepository;
import com.packt.cardatabase.domain.Owner;
import com.packt.cardatabase.domain.OwnerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;

@SpringBootApplication
public class CardatabaseApplication implements CommandLineRunner {

    private final CarRepository repository;
    private final OwnerRepository orepository;
    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public CardatabaseApplication(CarRepository repository,
                                  OwnerRepository orepository,
                                  AppUserRepository userRepository,
                                  PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.orepository = orepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public static void main(String[] args) {
        SpringApplication.run(CardatabaseApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        if (orepository.count() == 0 && repository.count() == 0) {
            Owner owner1 = new Owner("John", "Johnson");
            Owner owner2 = new Owner("Mary", "Robinson");
            orepository.saveAll(Arrays.asList(owner1, owner2));

            Car car1 = new Car("Ford", "Mustang", "Red", "ADF-1121", 2023, 59000, owner1);
            Car car2 = new Car("Nissan", "Leaf", "White", "SSJ-3002", 2020, 29000, owner2);
            Car car3 = new Car("Toyota", "Camry", "Black", "KKO-0212", 2022, 39000, owner2);
            repository.saveAll(Arrays.asList(car1, car2, car3));
        }

        if (userRepository.findByUsername("user").isEmpty()) {
            userRepository.save(new AppUser("user", passwordEncoder.encode("user"), "USER"));
        }
        if (userRepository.findByUsername("admin").isEmpty()) {
            userRepository.save(new AppUser("admin", passwordEncoder.encode("admin"), "ADMIN"));
        }
    }
}