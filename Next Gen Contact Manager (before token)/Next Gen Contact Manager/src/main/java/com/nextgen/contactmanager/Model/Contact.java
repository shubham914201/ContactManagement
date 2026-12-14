package com.nextgen.contactmanager.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Entity //JPA entity
public class Contact {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) // Automatically generate unique ID
    private Long contactId; //Unique identifier
    private String name;
    private String phoneNumber;
    private String emailId;

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    @ManyToOne //to create many-to-one relationship between two entities.
    @JoinColumn(name = "user_email") // Maps to the `email` field in `MyUser`
    private MyUser user;

    public String getEmail() {
        return user != null ? user.getEmail() : null;
    }

    public void setEmail(String email) {
        if (this.user == null) {
            this.user = new MyUser();
        }
        this.user.setEmail(email);
    }

    public Long getContactId() {
        return contactId;
    }

    public void setContactId(Long contactId) {
        this.contactId = contactId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public MyUser getUser() {
        return user;
    }

    public void setUser(MyUser user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Contact{" +
                "contactId=" + contactId +
                ", name='" + name + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email_id='" + emailId + '\'' +
                '}';
    }
}
