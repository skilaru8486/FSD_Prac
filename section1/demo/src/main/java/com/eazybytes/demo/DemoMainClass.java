package com.eazybytes.demo;

import com.eazybytes.demo.beans.Vehicle;
import com.eazybytes.demo.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoMainClass {
     static void main(){
         Vehicle vh = new Vehicle();
         vh.setName("Audi");
         System.out.println("Vehicle name from non-srping context is: "+vh.getName());

         var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
         var veh = context.getBean(Vehicle.class);
         System.out.println("Vehiclel name from srping context is: "+veh.getName());

         String hello = context.getBean(String.class);
         System.out.println("String  value from srping context is: "+hello);

         Integer num = context.getBean(Integer.class);
         System.out.println("Integer  value from srping context is: "+num);

         String hello1 = (String) context.getBean("hello");
         System.out.println("String  value from srping context by name is: "+hello);

     }
}
