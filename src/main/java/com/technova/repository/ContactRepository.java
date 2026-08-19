package com.technova.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.technova.entity.Contact;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

}