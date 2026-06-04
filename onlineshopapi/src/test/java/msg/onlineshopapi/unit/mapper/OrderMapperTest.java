package msg.onlineshopapi.unit.mapper;

import msg.onlineshopapi.dto.AddressDto;
import msg.onlineshopapi.dto.OrderItemRequestDto;
import msg.onlineshopapi.dto.OrderRequestDto;
import msg.onlineshopapi.dto.OrderResponseDto;
import msg.onlineshopapi.dto.mapper.AddressMapper;
import msg.onlineshopapi.dto.mapper.OrderDetailMapper;
import msg.onlineshopapi.dto.mapper.OrderMapper;
import msg.onlineshopapi.model.Address;
import msg.onlineshopapi.model.Order;
import msg.onlineshopapi.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderMapperTest {

    @Mock
    private OrderDetailMapper orderDetailMapper;

    @Mock
    private AddressMapper addressMapper;

    @InjectMocks
    private OrderMapper mapper;

    private final UUID orderId = UUID.randomUUID();
    private final UUID userId = UUID.randomUUID();

    @Test
    void toEntity_mapsAddressFromDto() {
        AddressDto addressDto = AddressDto.builder()
                .country("RO").city("Cluj-Napoca").county("Cluj").streetAddress("Str. Test 1")
                .build();
        Address expectedAddress = Address.builder()
                .country("RO").city("Cluj-Napoca").county("Cluj").streetAddress("Str. Test 1")
                .build();
        OrderRequestDto dto = OrderRequestDto.builder()
                .items(List.of(OrderItemRequestDto.builder().productId(UUID.randomUUID()).quantity(1).build()))
                .address(addressDto)
                .build();

        when(addressMapper.toEntity(addressDto)).thenReturn(expectedAddress);

        Order order = mapper.toEntity(dto);

        assertThat(order.getAddress()).isEqualTo(expectedAddress);
    }

    @Test
    void toEntity_mapsItemsToOrderDetails() {
        UUID productId = UUID.randomUUID();
        AddressDto addressDto = AddressDto.builder()
                .country("RO").city("Cluj-Napoca").county("Cluj").streetAddress("Str. Test 1")
                .build();
        OrderRequestDto dto = OrderRequestDto.builder()
                .items(List.of(OrderItemRequestDto.builder().productId(productId).quantity(3).build()))
                .address(addressDto)
                .build();

        when(addressMapper.toEntity(any())).thenReturn(Address.builder().build());

        Order order = mapper.toEntity(dto);

        assertThat(order.getOrderDetails()).hasSize(1);
        assertThat(order.getOrderDetails().iterator().next().getQuantity()).isEqualTo(3);
        assertThat(order.getOrderDetails().iterator().next().getProduct().getId()).isEqualTo(productId);
    }

    @Test
    void toDto_mapsAddressWhenPresent() {
        Address address = Address.builder()
                .country("RO").city("Cluj-Napoca").county("Cluj").streetAddress("Str. Test 1")
                .build();
        AddressDto addressDto = AddressDto.builder()
                .country("RO").city("Cluj-Napoca").county("Cluj").streetAddress("Str. Test 1")
                .build();
        User user = User.builder().id(userId).build();
        Order order = Order.builder()
                .id(orderId).user(user).address(address).orderDetails(Set.of())
                .build();

        when(addressMapper.toDto(address)).thenReturn(addressDto);

        OrderResponseDto dto = mapper.toDto(order);

        assertThat(dto.getAddress()).isEqualTo(addressDto);
        assertThat(dto.getAddress().getCountry()).isEqualTo("RO");
    }

    @Test
    void toDto_setsAddressToNull_whenOrderHasNoAddress() {
        User user = User.builder().id(userId).build();
        Order order = Order.builder()
                .id(orderId).user(user).address(null).orderDetails(Set.of())
                .build();

        OrderResponseDto dto = mapper.toDto(order);

        assertThat(dto.getAddress()).isNull();
    }

    @Test
    void toDto_mapsOrderDetails() {
        User user = User.builder().id(userId).build();
        Order order = Order.builder()
                .id(orderId).user(user).address(null).orderDetails(Set.of())
                .build();

        OrderResponseDto dto = mapper.toDto(order);

        assertThat(dto.getDetails()).isEmpty();
    }
}
