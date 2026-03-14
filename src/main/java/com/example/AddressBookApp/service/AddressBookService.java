package com.example.AddressBookApp.service;

import com.example.AddressBookApp.entity.AddressBook;
import com.example.AddressBookApp.entity.Contact;
import com.example.AddressBookApp.repository.AddressBookRepository;
import com.example.AddressBookApp.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AddressBookService {
    @Autowired
    private AddressBookRepository repository;
    @Autowired
    private ContactRepository contactRepo;
    // Add Contact with Duplicate Check
    public AddressBook addContact(Long bookId, Contact newContact) {
        AddressBook book = repository.findById(bookId).orElseThrow(() -> new RuntimeException("Address Book not found"));

        boolean exists = book.getContacts().stream()
                .anyMatch(c -> c.getFirstName().equalsIgnoreCase(newContact.getFirstName()));

        if (exists) {
            throw new RuntimeException("Contact already exists!");
        }

        book.getContacts().add(newContact);
        return repository.save(book);
    }
    public AddressBook updateContactByName(Long bookId,String name,Contact contact){
        AddressBook book = repository.findById(bookId).orElseThrow(() -> new RuntimeException("Address Book Not Found"));

        Contact temp = book.getContacts().stream()
                .filter((c) -> c.getFirstName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("contact with name "+name+" not found"));
        temp.setFirstName(contact.getFirstName());
        temp.setLastName(contact.getLastName());
        temp.setAddress(contact.getAddress());
        temp.setCity(contact.getCity());
        temp.setState(contact.getState());
        temp.setZip(contact.getZip());
        temp.setPhoneNumber(contact.getPhoneNumber());
        temp.setEmail(contact.getEmail());

        return repository.save(book);
    }
    // Delete by Name
    public void deleteByName(Long bookId, String name) {
        AddressBook book = repository.findById(bookId).orElseThrow();
        book.getContacts().removeIf(c -> c.getFirstName().equalsIgnoreCase(name));
        repository.save(book);
    }

    // Search by Name
    public List<Contact> searchByName(Long bookId, String name) {
        AddressBook book = repository.findById(bookId).orElseThrow();
        return book.getContacts().stream()
                .filter(c -> c.getFirstName().contains(name))
                .collect(Collectors.toList());
    }
    public AddressBook createAddressBook(AddressBook addressBook) {
        return repository.save(addressBook);
    }

    public List<AddressBook> getAllAddressBooks() {
        return repository.findAll();
    }

    public List<Contact> searchByCity(String city) {
       return contactRepo.findByCity(city);
    }

    public List<Contact> searchByState(String state) {
        return contactRepo.findByState(state);
    }
}