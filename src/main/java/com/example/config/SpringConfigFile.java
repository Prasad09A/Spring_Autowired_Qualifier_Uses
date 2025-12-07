package com.example.config;

import com.example.ioc.Address;
import com.example.ioc.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfigFile {

    @Bean
    public Address addrObj1(){
        Address address= new Address();

        address.setHouseno(201);
        address.setCity("Hyderabad");
        return address;
    }

    @Bean
    public Address addrObj2(){
        Address address1= new Address();

        address1.setHouseno(202);
        address1.setCity("Kashmir");

        return address1;
    }

    @Bean
    public Student stdId(){
        Student student= new Student();
        student.setName("Rushi");
        student.setAge(29);
        //student.setAddress(); //This is manual way of injecting dependencies

        return student;
    }
}
