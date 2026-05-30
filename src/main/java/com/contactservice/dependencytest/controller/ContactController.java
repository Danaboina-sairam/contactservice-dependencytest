package com.contactservice.dependencytest.controller;

import com.practicecommonutil.dependency.exception.ResourceNotFoundException;
import com.practicecommonutil.dependency.model.Contact;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;


@RestController
public class ContactController {
    @GetMapping("/contacts")
    public List<Contact> getContacts(){
        return getContactList();
    }

    @GetMapping("/contacts/{id}")
    public Contact getContacts(@PathVariable Long id){
        List<Contact> contacts=getContactList();

        return contacts.stream().filter(contact->id.equals(contact.getId()))
                .findFirst()
                .orElseThrow(()->new ResourceNotFoundException("contact not found:"+id));
    }

    private List<Contact> getContactList(){
        List<Contact> contacts= Arrays.asList(new Contact(100L,"lipsa","lipsa@gmail.com"),
                new Contact(101L,"abc","abc@gmail.com"),
                new Contact(102L,"xyz","xyz@gmail.com"));

        return contacts;
    }
}
