package com.eazybytes.ex2;

import com.eazybytes.ex2.beans.Vehicle;
import com.eazybytes.ex2.config.AnotherProjectConfig;
import com.eazybytes.ex2.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example2 {
     static void main(){

         var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
         var veh = context.getBean("audiVehicle", Vehicle.class);
         System.out.println("Vehicle name from spring context is: "+veh.getName());

         var veh2 = context.getBean("ferrariVehicle", Vehicle.class);
         System.out.println("Vehicle name from spring context is: "+veh2.getName());

         var veh3 = context.getBean("sportsVehicle", Vehicle.class);
         System.out.println("Vehicle name from spring context is: "+veh3.getName());

         var vehPrim = context.getBean(Vehicle.class);
         System.out.println("Vehicle name from spring context is: "+vehPrim.getName());

         var helloWorld = context.getBean(String.class);
         System.out.println("String value from spring context is: "+helloWorld);
     }
}
