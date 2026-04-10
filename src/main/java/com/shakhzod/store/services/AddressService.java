package com.shakhzod.store.services;

import com.shakhzod.store.entities.Address;
import com.shakhzod.store.repositories.AddressRepository;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

@Service
public class AddressService {
    private final AddressRepository addressRepository;

    public AddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    @Transactional
    public void showRelatedEntities() {
        var address = addressRepository.findById(3L).orElseThrow();
        System.out.println(address.getStreet());
    }
}
