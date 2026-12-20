package com.eazybytes.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
// @RequestMapping("/api/versions/{v}")
@RequestMapping("/api/versions")
public class VersionController {

    @GetMapping(version = "1.0")
    public ResponseEntity<String> defaultVersion() {
         return ResponseEntity.ok().body("Version 1.0");
    }

    @GetMapping(version = "2.0+") // so we can send 2.0 or 3.0 , also if we add 2.1 in supported version then too it will work
    public ResponseEntity<String> version2() {
        return ResponseEntity.ok().body("Version 2.0");
    }
}
