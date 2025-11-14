package com.packt.cardatabase.owner;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class OwnerRepositoryTest {

    @Autowired
    private OwnerRepository repo;

    @Test
    void saveAndFindOwner() {
        repo.save(new Owner("Lucy", "Smith"));
        var found = repo.findByFirstname("Lucy");
        assertThat(found).isPresent();
        assertThat(found.get().getLastname()).isEqualTo("Smith");
    }

    @Test
    void deleteAllOwners() {
        repo.save(new Owner("Lisa", "Morrison"));
        repo.deleteAll();
        assertThat(repo.count()).isZero();
    }
}