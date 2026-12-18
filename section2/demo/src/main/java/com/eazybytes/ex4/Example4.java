package com.eazybytes.ex4;

import com.eazybytes.ex4.beans.Car;
import com.eazybytes.ex4.beans.Engine;
import com.eazybytes.ex4.beans.Person;
import com.eazybytes.ex4.beans.Vehicle;
import com.eazybytes.ex4.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example4 {
     static void main(){

         var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
         var veh = context.getBean(Vehicle.class);
         var person = context.getBean(Person.class);
         System.out.println("Person name from spring context is: "+person.getName());
         System.out.println("Vehicle name from spring context is: "+veh.getName());
         System.out.println("Person Vehicle  from spring context is: "+person.getVehicle());

         var car = context.getBean(Car.class);
         var engine = context.getBean(Engine.class);
         System.out.println("Car name from spring context is: "+ car.getName());
         System.out.println("Engine name from spring context is: "+ engine.getName());
         System.out.println("Egine that car has "+car.getEngine());


     }
}
