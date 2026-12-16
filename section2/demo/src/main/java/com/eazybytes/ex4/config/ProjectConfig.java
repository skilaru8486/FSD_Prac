package com.eazybytes.ex4.config;

import com.eazybytes.ex4.beans.Person;
import com.eazybytes.ex4.beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class ProjectConfig {

    @Bean
    Vehicle vehicle() {
        Vehicle veh = new Vehicle();
        veh.setName("Honda");
        return veh;
    }

    @Bean
    Person person(Vehicle veh) {
        Person p = new Person();
        p.setName("Lucy");
        p.setVehicle(veh);
        return p;
    }


}
