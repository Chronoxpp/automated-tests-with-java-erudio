package br.com.erudio.business;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ListTest
{
    @Test
    void testMockingList_WhenIsCalled_ShouldReturnMultipleValues()
    {
        //Given
        List<?> list = mock(List.class);
        when(list.size())
            .thenReturn(10)
            .thenReturn(20);

        //When / Then
        assertEquals(10, list.size());
        assertEquals(20, list.size());
        assertEquals(20, list.size());
    }

    @Test
    void testMockingList_WhenIsCalled_ShouldReturnErudio()
    {
        //Given
        List<?> list = mock(List.class);
        when(list.get(0))
            .thenReturn("Erudio");

        //When / Then
        assertEquals("Erudio", list.get(0));
    }

    @Test
    void testMockingList_WhenIsCalledWithArgumentMatcher_ShouldReturnErudio()
    {
        //Given
        List<?> list = mock(List.class);
        when(list.get(anyInt()))
            .thenReturn("Erudio");

        //When / Then
        assertEquals("Erudio", list.get(anyInt()));
    }

    @Test
    void testMockingList_When_ThrowsAnException()
    {
        //Given
        List<?> list = mock(List.class);

        when(list.get(anyInt()))
            .thenThrow(new RuntimeException("Foo Bar!!"));

        //When / Then
        assertThrows(
            RuntimeException.class,
            () -> {
                list.get(anyInt());
            },
            () -> "Should have thrown an RuntimeException"
        );
    }
}
