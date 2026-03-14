package com.example.AddressBookApp.controller;



import com.example.AddressBookApp.entity.AddressBook;
import com.example.AddressBookApp.entity.Contact;
import com.example.AddressBookApp.service.AddressBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addressbooks")
public class AddressBookController {

    @Autowired
    private AddressBookService service;

    // Create a new Address Book
    @PostMapping
    public AddressBook createAddressBook(@RequestBody AddressBook addressBook) {
        return service.createAddressBook(addressBook);
    }

    // Add a contact to a specific Address Book
    @PostMapping("/{id}/contacts")
    public AddressBook addContact(@PathVariable Long id, @RequestBody Contact contact) {
        return service.addContact(id, contact);
    }

    // Search contacts by name in a specific book
    @GetMapping("/{id}/search")
    public List<Contact> search(@PathVariable Long id, @RequestParam String name) {
        return service.searchByName(id, name);
    }

    // Delete a contact by name
    @DeleteMapping("/{id}/contacts/{name}")
    public String deleteContact(@PathVariable Long id, @PathVariable String name) {
        service.deleteByName(id, name);
        return "Contact " + name + " deleted successfully.";
    }

    // Update Contact by name
    @PutMapping("/{id}/contacts/{name}")
    public AddressBook updateContact(@PathVariable Long id,
                                     @PathVariable String name,
                                     @RequestBody Contact contact) {
        return service.updateContactByName(id, name, contact);
    }
    @GetMapping("/search/city")
    public List<Contact> searchByCity(@RequestParam String city) {
        return service.searchByCity(city);
    }

    @GetMapping("/search/state")
    public List<Contact> searchByState(@RequestParam String state) {
        return service.searchByState(state);
    }
}