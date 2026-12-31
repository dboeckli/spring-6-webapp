package ch.springframeworkguru.spring6webapp.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class BookTest {

    private Book book1;

    private Book book2;

    @BeforeEach
    void setUp() {
        book1 = new Book();
        book2 = new Book();
    }

    @Test
    void testEqualsWithNull() {
        assertFalse(book1.equals(null));
    }

    @Test
    void testEqualsWithDifferentClass() {
        assertFalse(book1.equals(new Object()));
    }

    @Test
    void testEqualsWithDifferentIds() {
        book1.setId(1L);
        book2.setId(2L);
        assertNotEquals(book1, book2);
    }

    @Test
    void testEqualsWithSameIds() {
        book1.setId(1L);
        book2.setId(1L);
        assertEquals(book1, book2);
    }

    @Test
    void testEqualsWithNullIds() {
        assertEquals(book1, book2);
    }

    @Test
    void testEqualsWithOneNullId() {
        book1.setId(1L);
        assertNotEquals(book1, book2);
    }

    @Test
    void testEqualsWithSameInstance() {
        book1.setId(1L);
        assertEquals(book1, book1);
    }

    @Test
    void testHashCodeWithSameIds() {
        book1.setId(1L);
        book2.setId(1L);
        assertEquals(book1.hashCode(), book2.hashCode());
    }

    @Test
    void testHashCodeWithNullIds() {
        assertEquals(book1.hashCode(), book2.hashCode());
    }

    @Test
    void testHashCodeWithDifferentIds() {
        book1.setId(1L);
        book2.setId(2L);
        assertNotEquals(book1.hashCode(), book2.hashCode());
    }

}
