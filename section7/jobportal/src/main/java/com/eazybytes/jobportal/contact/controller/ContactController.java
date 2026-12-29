package com.eazybytes.jobportal.contact.controller;

import com.eazybytes.jobportal.contact.service.ContactService;
import com.eazybytes.jobportal.dto.ContactRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    @PostMapping(version = "1.0")
    public ResponseEntity<String> saveContactMsg(@RequestBody ContactRequestDto contactRequestDto) {
           boolean isSaved =  contactService.saveContact(contactRequestDto);
         return ResponseEntity.status(isSaved ? HttpStatus.CREATED:  HttpStatus.INTERNAL_SERVER_ERROR)
                 .body(isSaved ? "Request Processed Successfully" : "RequestProcessing failed");

    }
}
