package ma.formations.multiconnector.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import ma.formations.multiconnector.dto.CustomerRequestDTO;
import ma.formations.multiconnector.dto.CustomerResponseDTO;
import ma.formations.multiconnector.entities.Customer;
import ma.formations.multiconnector.mappers.MapperCustomer;
import ma.formations.multiconnector.repositories.CustomerRepository;
import ma.formations.multiconnector.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final MapperCustomer mapperCustomer;

    @Override
    public List<CustomerResponseDTO> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(mapperCustomer::toResponseDTO)
                .toList();
    }

    @Override
    public CustomerResponseDTO getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        return mapperCustomer.toResponseDTO(customer);
    }

    @Override
    public CustomerResponseDTO createCustomer(CustomerRequestDTO dto) {
        Customer customer = mapperCustomer.fromRequestDTO(dto);
        customer = customerRepository.save(customer);
        return mapperCustomer.toResponseDTO(customer);
    }

    @Override
    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO dto) {
        Customer existing = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing = customerRepository.save(existing);
        return mapperCustomer.toResponseDTO(existing);
    }

    @Override
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
}
