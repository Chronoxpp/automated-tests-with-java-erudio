package br.com.erudio.business;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.BDDMockito.given;
import static org.hamcrest.Matchers.*;

public class ListWithBDDTest
{
    @Test
    void testMockingList_WhenIsCalled_ShouldReturnMultipleValues()
    {
        //Given
        List<?> list = mock(List.class);
        given(list.size())
            .willReturn(10)
            .willReturn(20);

        //When / Then
        assertThat(list.size(), is(10));
        assertThat(list.size(),  is(20));
        assertThat(list.size(),  is(20));
    }

    @Test
    void testMockingList_WhenIsCalled_ShouldReturnErudio()
    {
        //Given
        List<?> list = mock(List.class);
        given(list.get(0))
            .willReturn("Erudio");

        //When / Then
        assertThat(list.get(0),  is("Erudio"));
    }

    @Test
    void testMockingList_WhenIsCalledWithArgumentMatcher_ShouldReturnErudio()
    {
        //Given
        List<?> list = mock(List.class);
        given(list.get(anyInt()))
            .willReturn("Erudio");

        //When / Then
        assertThat(list.get(anyInt()), is("Erudio"));
    }

    @Test
    void testMockingList_When_ThrowsAnException()
    {
        //Given
        List<?> list = mock(List.class);

        given(list.get(anyInt()))
            .willThrow(new RuntimeException("Foo Bar!!"));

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
