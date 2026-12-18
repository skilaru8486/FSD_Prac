package com.eazybytes.ex7.beans;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(BeanDefinition.SCOPE_SINGLETON) //default dont have to mention
@Lazy
public class MyService {

    public MyService() {
        System.out.println("My Service bean is created");
    }
}
