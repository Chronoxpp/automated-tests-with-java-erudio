package br.com.erudio.mockito.services;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderServiceTest
{
    OrderService service = new OrderService();
    Object defaultUuid = UUID.fromString("9f4c2b8e-7d1a-4c3b-9e6f-2a8d5c1b7e4f");
    LocalDateTime defaultLocalDateTime = LocalDateTime.of(2023, 7, 4, 15, 50);

    @DisplayName("Should Include Randon OrderId When No OrderId Exists")
    @Test
    void testShouldIncludeRandonOrderId_When_NoOrderIdExists()
    {
        try(MockedStatic<UUID> mockedUuid = Mockito.mockStatic(UUID.class))
        {
            mockedUuid.when(UUID::randomUUID).thenReturn(defaultUuid);

            Order result = service.createOrder("MacBook Pro", 2L, null);
            assertEquals(defaultUuid.toString(), result.getId());
        }
    }

    @DisplayName("Should Include Current Time When Create A New Order")
    @Test
    void testShouldIncludeCurrentTime_When_CreateANewOrder()
    {
        try(MockedStatic<LocalDateTime> mockedUuid = Mockito.mockStatic(LocalDateTime.class))
        {
            mockedUuid.when(LocalDateTime::now).thenReturn(defaultLocalDateTime);

            Order result = service.createOrder("MacBook Pro", 2L, null);
            assertEquals(defaultLocalDateTime, result.getCreationDate());
        }
    }
}
