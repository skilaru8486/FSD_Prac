package com.eazybytes.ex7;

import com.eazybytes.ex7.beans.MyService;
import com.eazybytes.ex7.beans.UserSession;
import com.eazybytes.ex7.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example7 {

    static void main() {
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var myService1 = context.getBean(MyService.class);
        var myService2 = context.getBean(MyService.class);
        System.out.println(myService1.hashCode());
        System.out.println(myService2.hashCode());

        var userSession1 = context.getBean(UserSession.class);
        var userSession2 = context.getBean(UserSession.class);
        System.out.println(userSession1.getSessionId());
        System.out.println(userSession2.getSessionId());

    }
}
