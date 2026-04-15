package org.example.tdd_lab2;

import org.example.tdd_lab2.repo.CarRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

@SpringBootTest 
class CarCountTest {

    @Autowired
    private CarRepository repository;

    @Test
    void testWebTestDatabaseHas30Elements() {
        long count = repository.count();
        assertEquals(30, count);
    }

    @Test
    void testWebTestDatabaseHasNot30Elements() {
        long count = repository.count();
        assertNotEquals(29, count);
    }

}
