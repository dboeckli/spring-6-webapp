package ch.springframeworkguru.spring6webapp.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PublisherTest {

    private Publisher publisher1;

    private Publisher publisher2;

    @BeforeEach
    void setUp() {
        publisher1 = new Publisher();
        publisher2 = new Publisher();
    }

    @Test
    void testEqualsWithNull() {
        assertFalse(publisher1.equals(null));
    }

    @Test
    void testEqualsWithDifferentClass() {
        assertFalse(publisher1.equals(new Object()));
    }

    @Test
    void testEqualsWithDifferentIds() {
        publisher1.setId(1L);
        publisher2.setId(2L);
        assertNotEquals(publisher1, publisher2);
    }

    @Test
    void testEqualsWithSameIds() {
        publisher1.setId(1L);
        publisher2.setId(1L);
        assertEquals(publisher1, publisher2);
    }

    @Test
    void testEqualsWithNullIds() {
        assertEquals(publisher1, publisher2);
    }

    @Test
    void testEqualsWithOneNullId() {
        publisher1.setId(1L);
        assertNotEquals(publisher1, publisher2);
    }

    @Test
    void testEqualsWithSameInstance() {
        publisher1.setId(1L);
        assertEquals(publisher1, publisher1);
    }

    @Test
    void testHashCodeWithSameIds() {
        publisher1.setId(1L);
        publisher2.setId(1L);
        assertEquals(publisher1.hashCode(), publisher2.hashCode());
    }

    @Test
    void testHashCodeWithNullIds() {
        assertEquals(publisher1.hashCode(), publisher2.hashCode());
    }

    @Test
    void testHashCodeWithDifferentIds() {
        publisher1.setId(1L);
        publisher2.setId(2L);
        assertNotEquals(publisher1.hashCode(), publisher2.hashCode());
    }

}
