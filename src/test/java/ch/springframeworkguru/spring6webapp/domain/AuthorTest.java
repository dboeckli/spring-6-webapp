package ch.springframeworkguru.spring6webapp.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthorTest {

    private Author author1;

    private Author author2;

    @BeforeEach
    void setUp() {
        author1 = new Author();
        author2 = new Author();
    }

    @Test
    void testEqualsWithNull() {
        assertFalse(author1.equals(null));
    }

    @Test
    void testEqualsWithDifferentClass() {
        assertFalse(author1.equals(new Object()));
    }

    @Test
    void testEqualsWithDifferentIds() {
        author1.setId(1L);
        author2.setId(2L);
        assertNotEquals(author1, author2);
    }

    @Test
    void testEqualsWithSameIds() {
        author1.setId(1L);
        author2.setId(1L);
        assertEquals(author1, author2);
    }

    @Test
    void testEqualsWithNullIds() {
        assertEquals(author1, author2);
    }

    @Test
    void testEqualsWithOneNullId() {
        author1.setId(1L);
        assertNotEquals(author1, author2);
    }

    @Test
    void testEqualsWithSameInstance() {
        author1.setId(1L);
        assertEquals(author1, author1);
    }

    @Test
    void testHashCodeWithSameIds() {
        author1.setId(1L);
        author2.setId(1L);
        assertEquals(author1.hashCode(), author2.hashCode());
    }

    @Test
    void testHashCodeWithNullIds() {
        assertEquals(author1.hashCode(), author2.hashCode());
    }

    @Test
    void testHashCodeWithDifferentIds() {
        author1.setId(1L);
        author2.setId(2L);
        assertNotEquals(author1.hashCode(), author2.hashCode());
    }

}
