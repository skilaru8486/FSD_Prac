package com.eazybytes.jobportal.contact.controller;

import com.eazybytes.jobportal.contact.service.ContactService;
import com.eazybytes.jobportal.dto.ContactRequestDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    @PostMapping(version = "1.0")
    public ResponseEntity<String> saveContactMsg(@RequestBody @Valid ContactRequestDto contactRequestDto) {
           boolean isSaved =  contactService.saveContact(contactRequestDto);
         return ResponseEntity.status(isSaved ? HttpStatus.CREATED:  HttpStatus.INTERNAL_SERVER_ERROR)
                 .body(isSaved ? "Request Processed Successfully" : "RequestProcessing failed");

    }

    @GetMapping
    public ResponseEntity<String> getContactStatus(@RequestParam @Validated @NotBlank(message = "Status can not be blank")
                                                       @Size(min = 4,message = "Status length should be of minimum 4 chars")String status) {
        return ResponseEntity.ok("These are the contacts with the given status: " + status);

    }
// This method has precedence over global exception handler
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ErrorResponseDto> handleException(Exception exception, WebRequest webRequest) {
//        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
//                webRequest.getDescription(false), HttpStatus.INTERNAL_SERVER_ERROR,
//                exception.getMessage(), LocalDateTime.now());
//        return new ResponseEntity<>(errorResponseDto, HttpStatus.INTERNAL_SERVER_ERROR);
//    }
}
