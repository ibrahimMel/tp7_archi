package ma.formations.multiconnector.mappers;

import ma.formations.multiconnector.dto.BankAccountResponseDTO;
import ma.formations.multiconnector.dto.CustomerRequestDTO;
import ma.formations.multiconnector.dto.CustomerResponseDTO;
import ma.formations.multiconnector.entities.BankAccount;
import ma.formations.multiconnector.entities.Customer;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MapperCustomer {

    public Customer fromRequestDTO(CustomerRequestDTO dto) {
        Customer customer = new Customer();
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        return customer;
    }

    public CustomerResponseDTO toResponseDTO(Customer customer) {
        if (customer == null) return null;
        CustomerResponseDTO dto = new CustomerResponseDTO();
        dto.setId(customer.getId());
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        List<BankAccount> accounts = customer.getAccounts();
        if (accounts != null) {
            List<BankAccountResponseDTO> accountDTOs = accounts.stream().map(acc -> {
                BankAccountResponseDTO responseDTO = new BankAccountResponseDTO();
                responseDTO.setId(acc.getId());
                responseDTO.setBalance(acc.getBalance());
                responseDTO.setCreatedAt(acc.getCreatedAt());
                responseDTO.setCurrency(acc.getCurrency());
                responseDTO.setType(acc.getType());
                return responseDTO;
            }).collect(Collectors.toList());
            dto.setAccounts(accountDTOs);
        }
        return dto;
    }
}
