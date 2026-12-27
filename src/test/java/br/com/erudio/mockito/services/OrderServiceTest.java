package br.com.erudio.mockito.services;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderServiceTest
{
    @DisplayName("Should Include Randon OrderId When No OrderId Exists")
    @Test
    void testShouldIncludeRandonOrderId_When_NoOrderIdExists()
    {
        // Given
        OrderService service= new OrderService();
        Object defaultUuid = UUID.fromString("9f4c2b8e-7d1a-4c3b-9e6f-2a8d5c1b7e4f");

        try(MockedStatic<UUID> mockedUuid = Mockito.mockStatic(UUID.class))
        {
            mockedUuid.when(UUID::randomUUID).thenReturn(defaultUuid);

            Order result = service.createOrder("MacBook Pro", 2L, null);
            assertEquals(defaultUuid.toString(), result.getId());
        }
    }
}
