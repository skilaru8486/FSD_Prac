package com.eazybytes.jobportal.contact.service;

import com.eazybytes.jobportal.dto.ContactRequestDto;

public interface ContactService {
    boolean saveContact(ContactRequestDto contactRequestDto);
}
