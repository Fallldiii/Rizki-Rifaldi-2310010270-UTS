/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import javax.swing.*;
import model.Contact;

public class AddressBookController {
      private ArrayList<Contact> contactList = new ArrayList<>();
    private DefaultListModel<String> listModel = new DefaultListModel<>();

    public DefaultListModel<String> getListModel() {
        return listModel;
    }
    
    public void setListModel(DefaultListModel<String> model) {
    this.listModel = model;
}


    public void addContact(String name, String phone, String email, String address) {
        Contact c = new Contact(name, phone, email, address);
        contactList.add(c);
        listModel.addElement(c.toString());
        
    }

    public void updateContact(int index, String name, String phone, String email, String address) {
        if (index >= 0 && index < contactList.size()) {
            Contact c = contactList.get(index);
            c.setName(name);
            c.setPhone(phone);
            c.setEmail(email);
            c.setAddress(address);

            listModel.set(index, c.toString());
        }
    }

    public void deleteContact(int index) {
        if (index >= 0 && index < contactList.size()) {
            contactList.remove(index);
            listModel.remove(index);
        }
    }

    public Contact getContact(int index) {
        if (index >= 0 && index < contactList.size()) {
            return contactList.get(index);
        }
        return null;
    }

    public void clearAll() {
        contactList.clear();
        listModel.clear();
    }
}
