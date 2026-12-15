package com.eazybytes.demo;

import com.eazybytes.demo.beans.Vehicle;
import com.eazybytes.demo.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoMainClass {
     static void main(){
         Vehicle vh = new Vehicle();
         vh.setName("Audi");
         System.out.println("Vehicle name from non-spring context is: "+vh.getName());

         var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
         var veh = context.getBean(Vehicle.class);
         System.out.println("Vehicle name from spring context is: "+veh.getName());

         String hello = context.getBean(String.class);
         System.out.println("String  value from spring context is: "+hello);

         Integer num = context.getBean(Integer.class);
         System.out.println("Integer  value from spring context is: "+num);

         String hello1 =  context.getBean("hello", String.class);
         System.out.println("String  value from spring context by name is: "+hello1);

     }
}
