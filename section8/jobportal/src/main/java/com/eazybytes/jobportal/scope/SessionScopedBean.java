package com.eazybytes.jobportal.scope;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@Getter @Setter
@SessionScope
public class SessionScopedBean {
    private String username;

    public SessionScopedBean() {
        System.out.println("SessionScopedBean created");
    }

}
