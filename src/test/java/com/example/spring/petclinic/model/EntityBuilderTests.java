package com.example.spring.petclinic.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EntityBuilderTests {

    @Test
    void ownerBuilderSetsInheritedAndLocalFields() {
        Owner owner = Owner.builder()
                .firstname("Jane")
                .lastname("Doe")
                .address("1 Main St")
                .city("Springfield")
                .telephone("1234567890")
                .build();

        assertEquals("Jane", owner.getFirstname());
        assertEquals("Doe", owner.getLastname());
        assertEquals("1 Main St", owner.getAddress());
        assertEquals("Springfield", owner.getCity());
        assertEquals("1234567890", owner.getTelephone());
        assertNotNull(owner.getPets());
        assertTrue(owner.getPets().isEmpty());
    }

    @Test
    void petBuilderSetsNamedEntityAndAssociations() {
        PetType type = PetType.builder()
                .name("Cat")
                .build();

        Pet pet = Pet.builder()
                .name("Milo")
                .type(type)
                .build();

        assertEquals("Milo", pet.getName());
        assertEquals(type, pet.getType());
        assertNotNull(pet.getVisits());
        assertTrue(pet.getVisits().isEmpty());
    }
}
