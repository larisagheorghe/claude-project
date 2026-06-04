package msg.onlineshopapi.unit.mapper;

import msg.onlineshopapi.dto.AddressDto;
import msg.onlineshopapi.dto.mapper.AddressMapper;
import msg.onlineshopapi.model.Address;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AddressMapperTest {

    private final AddressMapper mapper = new AddressMapper();

    @Test
    void toDto_mapsAllFields() {
        Address address = Address.builder()
                .country("RO")
                .city("Cluj-Napoca")
                .county("Cluj")
                .streetAddress("Str. Test 1")
                .build();

        AddressDto dto = mapper.toDto(address);

        assertThat(dto.getCountry()).isEqualTo("RO");
        assertThat(dto.getCity()).isEqualTo("Cluj-Napoca");
        assertThat(dto.getCounty()).isEqualTo("Cluj");
        assertThat(dto.getStreetAddress()).isEqualTo("Str. Test 1");
    }

    @Test
    void toEntity_mapsAllFields() {
        AddressDto dto = AddressDto.builder()
                .country("RO")
                .city("Cluj-Napoca")
                .county("Cluj")
                .streetAddress("Str. Test 1")
                .build();

        Address entity = mapper.toEntity(dto);

        assertThat(entity.getCountry()).isEqualTo("RO");
        assertThat(entity.getCity()).isEqualTo("Cluj-Napoca");
        assertThat(entity.getCounty()).isEqualTo("Cluj");
        assertThat(entity.getStreetAddress()).isEqualTo("Str. Test 1");
    }

    @Test
    void toDto_thenToEntity_isSymmetric() {
        Address original = Address.builder()
                .country("RO")
                .city("Bucharest")
                .county("Ilfov")
                .streetAddress("Bd. Unirii 100")
                .build();

        Address roundTripped = mapper.toEntity(mapper.toDto(original));

        assertThat(roundTripped.getCountry()).isEqualTo(original.getCountry());
        assertThat(roundTripped.getCity()).isEqualTo(original.getCity());
        assertThat(roundTripped.getCounty()).isEqualTo(original.getCounty());
        assertThat(roundTripped.getStreetAddress()).isEqualTo(original.getStreetAddress());
    }
}
