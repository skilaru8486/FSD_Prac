package com.eazybytes.ex2.config;

import com.eazybytes.ex2.beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

@Configuration
@Import(AnotherProjectConfig.class)
public class ProjectConfig {

    @Primary
    @Bean(name = "teslaVehicle")
    Vehicle vehicle() {
        var veh = new Vehicle();
        veh.setName("Tesla");

        return veh;
    }

    @Bean(value = "audiVehicle")
    Vehicle vehicle1() {
        var veh = new Vehicle();
        veh.setName("Audi");

        return veh;
    }

    @Bean("hondaVehicle")
    Vehicle vehicle2() {
        var veh = new Vehicle();
        veh.setName("Honda");

        return veh;
    }

    @Bean({"ferrariVehicle", "ferrari","sportsVehicle"})
    Vehicle vehicle3() {
        var veh = new Vehicle();
        veh.setName("Ferrari");

        return veh;
    }


}
