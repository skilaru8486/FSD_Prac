package com.eazybytes.ex6;

import com.eazybytes.ex6.config.ProjectConfig;
import com.eazybytes.ex6.beans.Bike;
import com.eazybytes.ex6.beans.Engine;
import com.eazybytes.ex6.beans.Vehicle;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example6 {
    static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

        if (context.containsBean("engine")) {
            Engine engine = context.getBean(Engine.class);
            System.out.println("Engine Name=  " + engine.getName());
        }

        if (context.containsBean("vehicle")) {
            Vehicle veh = context.getBean(Vehicle.class);
            System.out.println("Vehicle Name=  " + veh.getName());
            System.out.println("Vehicle egnine=  " + veh.getEngine());
        }

        if (context.containsBean("bike")) {
            Bike bike = context.getBean(Bike.class);
            System.out.println("Bike Name=  " + bike.getName());
        }
    }
}
