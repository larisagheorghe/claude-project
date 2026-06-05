package msg.onlineshopapi.unit.mapper;

import msg.onlineshopapi.dto.ProductCategoryDto;
import msg.onlineshopapi.dto.ProductRequestDto;
import msg.onlineshopapi.dto.ProductResponseDto;
import msg.onlineshopapi.dto.SupplierDto;
import msg.onlineshopapi.dto.mapper.ProductCategoryMapper;
import msg.onlineshopapi.dto.mapper.ProductMapper;
import msg.onlineshopapi.dto.mapper.SupplierMapper;
import msg.onlineshopapi.model.Product;
import msg.onlineshopapi.model.ProductCategory;
import msg.onlineshopapi.model.Supplier;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductMapperTest {

    @Mock
    private ProductCategoryMapper productCategoryMapper;

    @Mock
    private SupplierMapper supplierMapper;

    @InjectMocks
    private ProductMapper mapper;

    private final UUID productId = UUID.randomUUID();
    private final UUID categoryId = UUID.randomUUID();
    private final UUID supplierId = UUID.randomUUID();

    @Test
    void toDto_mapsAllFields() {
        ProductCategory category = ProductCategory.builder().id(categoryId).name("Electronics").build();
        Supplier supplier = Supplier.builder().id(supplierId).name("TechSource Ltd").build();
        Product product = Product.builder()
                .id(productId).name("Laptop").description("A laptop").price(BigDecimal.valueOf(999.99))
                .weight(1.5).imageUrl("http://img.example.com/laptop.jpg")
                .category(category).supplier(supplier)
                .build();

        ProductCategoryDto categoryDto = ProductCategoryDto.builder().id(categoryId).name("Electronics").build();
        SupplierDto supplierDto = SupplierDto.builder().id(supplierId).name("TechSource Ltd").build();

        when(productCategoryMapper.toDto(category)).thenReturn(categoryDto);
        when(supplierMapper.toDto(supplier)).thenReturn(supplierDto);

        ProductResponseDto dto = mapper.toDto(product);

        assertThat(dto.getId()).isEqualTo(productId);
        assertThat(dto.getName()).isEqualTo("Laptop");
        assertThat(dto.getDescription()).isEqualTo("A laptop");
        assertThat(dto.getPrice()).isEqualTo(BigDecimal.valueOf(999.99));
        assertThat(dto.getWeight()).isEqualTo(1.5);
        assertThat(dto.getImageUrl()).isEqualTo("http://img.example.com/laptop.jpg");
        assertThat(dto.getCategory()).isEqualTo(categoryDto);
        assertThat(dto.getSupplier()).isEqualTo(supplierDto);
    }

    @Test
    void toDto_mapsNullSupplier_whenProductHasNoSupplier() {
        ProductCategory category = ProductCategory.builder().id(categoryId).name("Electronics").build();
        Product product = Product.builder()
                .id(productId).name("Laptop").price(BigDecimal.valueOf(999.99))
                .category(category).supplier(null)
                .build();

        when(productCategoryMapper.toDto(category)).thenReturn(ProductCategoryDto.builder().id(categoryId).build());
        when(supplierMapper.toDto(null)).thenReturn(null);

        ProductResponseDto dto = mapper.toDto(product);

        assertThat(dto.getSupplier()).isNull();
    }

    @Test
    void toEntity_mapsAllFields() {
        ProductRequestDto request = ProductRequestDto.builder()
                .name("Laptop").description("A laptop").price(BigDecimal.valueOf(999.99))
                .weight(1.5).imageUrl("http://img.example.com/laptop.jpg")
                .categoryId(categoryId).supplierId(supplierId)
                .build();

        Product entity = mapper.toEntity(request);

        assertThat(entity.getName()).isEqualTo("Laptop");
        assertThat(entity.getDescription()).isEqualTo("A laptop");
        assertThat(entity.getPrice()).isEqualTo(BigDecimal.valueOf(999.99));
        assertThat(entity.getWeight()).isEqualTo(1.5);
        assertThat(entity.getImageUrl()).isEqualTo("http://img.example.com/laptop.jpg");
        assertThat(entity.getCategory().getId()).isEqualTo(categoryId);
        assertThat(entity.getSupplier().getId()).isEqualTo(supplierId);
    }

    @Test
    void toEntity_setsNullSupplier_whenSupplierIdIsNull() {
        ProductRequestDto request = ProductRequestDto.builder()
                .name("Laptop").price(BigDecimal.valueOf(999.99))
                .categoryId(categoryId).supplierId(null)
                .build();

        Product entity = mapper.toEntity(request);

        assertThat(entity.getSupplier()).isNull();
    }
}
