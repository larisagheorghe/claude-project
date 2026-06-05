package msg.onlineshopapi.unit.service;

import msg.onlineshopapi.model.Supplier;
import msg.onlineshopapi.repository.SupplierRepository;
import msg.onlineshopapi.service.SupplierService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SupplierServiceTest {

    @Mock
    private SupplierRepository supplierRepository;

    @InjectMocks
    private SupplierService supplierService;

    @Test
    void findAll_returnsAllSuppliers() {
        Supplier supplier = Supplier.builder().id(UUID.randomUUID()).name("TechSource Ltd").build();
        when(supplierRepository.findAll()).thenReturn(List.of(supplier));

        List<Supplier> result = supplierService.findAll();

        assertThat(result).containsExactly(supplier);
        verify(supplierRepository).findAll();
    }

    @Test
    void findAll_returnsEmptyList_whenNoSuppliers() {
        when(supplierRepository.findAll()).thenReturn(List.of());

        List<Supplier> result = supplierService.findAll();

        assertThat(result).isEmpty();
    }

    @Test
    void findById_returnsSupplier_whenFound() {
        UUID id = UUID.randomUUID();
        Supplier supplier = Supplier.builder().id(id).name("TechSource Ltd").build();
        when(supplierRepository.findById(id)).thenReturn(Optional.of(supplier));

        Optional<Supplier> result = supplierService.findById(id);

        assertThat(result).contains(supplier);
        verify(supplierRepository).findById(id);
    }

    @Test
    void findById_returnsEmpty_whenNotFound() {
        UUID id = UUID.randomUUID();
        when(supplierRepository.findById(id)).thenReturn(Optional.empty());

        Optional<Supplier> result = supplierService.findById(id);

        assertThat(result).isEmpty();
    }
}
