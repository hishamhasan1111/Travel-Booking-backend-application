package com.example.d288project.bootstrap;

import com.example.d288project.dao.CustomerRepo;
import com.example.d288project.dao.DivisionRepo;
import com.example.d288project.entities.Customer;
import com.example.d288project.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class BootstrapData implements CommandLineRunner {
    private final CustomerRepo customerRepo;
    private final DivisionRepo divisionRepo;

    public BootstrapData(CustomerRepo customerRepo, DivisionRepo divisionRepo){
        this.customerRepo = customerRepo;
        this.divisionRepo = divisionRepo;
    }

    @Override
    public void run(String... args) {
        seedCustomers();
    }
    private void seedCustomers(){
        if(customerRepo.count() >= 5){
            return;
        }
        Division division = divisionRepo.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No divisions found!"));
        Customer customer1 = new Customer();
        customer1.setFirstName("Michael");
        customer1.setLastName("Jackson");
        customer1.setAddress("123 America ave");
        customer1.setPostal_code("11111");
        customer1.setPhone("123-455-6677");
        customer1.setDivision(division);
        customer1.setCreate_date(new Date());
        customer1.setLast_update(new Date());

        Customer customer2 = new Customer();
        customer2.setFirstName("Lebron");
        customer2.setLastName("James");
        customer2.setAddress("124 America ave");
        customer2.setPostal_code("11121");
        customer2.setPhone("123-405-6677");
        customer2.setDivision(division);
        customer2.setCreate_date(new Date());
        customer2.setLast_update(new Date());

        Customer customer3 = new Customer();
        customer3.setFirstName("Stephen");
        customer3.setLastName("Curry");
        customer3.setAddress("125 America ave");
        customer3.setPostal_code("11311");
        customer3.setPhone("133-455-6677");
        customer3.setDivision(division);
        customer3.setCreate_date(new Date());
        customer3.setLast_update(new Date());

        Customer customer4 = new Customer();
        customer4.setFirstName("John");
        customer4.setLastName("Cena");
        customer4.setAddress("125 America ave");
        customer4.setPostal_code("11122");
        customer4.setPhone("123-455-6667");
        customer4.setDivision(division);
        customer4.setCreate_date(new Date());
        customer4.setLast_update(new Date());

        Customer customer5 = new Customer();
        customer5.setFirstName("Elon");
        customer5.setLastName("Musk");
        customer5.setAddress("124 America ave");
        customer5.setPostal_code("11151");
        customer5.setPhone("123-455-6667");
        customer5.setDivision(division);
        customer5.setCreate_date(new Date());
        customer5.setLast_update(new Date());

        customerRepo.saveAll(List.of(customer1,customer2, customer3, customer4, customer5));
    }
}
