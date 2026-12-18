package com.eazybytes.ex5;


import com.eazybytes.ex5.beans.CoffeeShop;
import com.eazybytes.ex5.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example5 {
     static void main(){

         var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
         var coffeeShop = context.getBean(CoffeeShop.class);
         System.out.println("The coffee at coffee shop is: "+ coffeeShop.getCoffee());




     }
}
