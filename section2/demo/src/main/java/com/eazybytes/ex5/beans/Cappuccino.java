package com.eazybytes.ex5.beans;

//iimport org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("cappuccino")
//@Primary
public class Cappuccino implements Coffee {
    @Override
    public String makeCoffee() {
        return "Cappuccino";
    }

    @Override
    public String toString() {
        return "Cappuccino";
    }
}
