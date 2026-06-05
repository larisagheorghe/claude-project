package msg.onlineshopapi.unit.mapper;

import msg.onlineshopapi.dto.SupplierDto;
import msg.onlineshopapi.dto.mapper.SupplierMapper;
import msg.onlineshopapi.model.Supplier;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class SupplierMapperTest {

    private final SupplierMapper mapper = new SupplierMapper();

    @Test
    void toDto_mapsAllFields() {
        UUID id = UUID.randomUUID();
        Supplier supplier = Supplier.builder()
                .id(id)
                .name("TechSource Ltd")
                .contactEmail("contact@techsource.com")
                .contactPhone("+40 21 000 0001")
                .build();

        SupplierDto dto = mapper.toDto(supplier);

        assertThat(dto.getId()).isEqualTo(id);
        assertThat(dto.getName()).isEqualTo("TechSource Ltd");
        assertThat(dto.getContactEmail()).isEqualTo("contact@techsource.com");
        assertThat(dto.getContactPhone()).isEqualTo("+40 21 000 0001");
    }

    @Test
    void toDto_returnsNull_whenSupplierIsNull() {
        assertThat(mapper.toDto(null)).isNull();
    }
}
