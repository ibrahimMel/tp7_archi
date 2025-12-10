package ma.formations.multiconnector.mappers;

import ma.formations.multiconnector.dto.BankAccountRequestDTO;
import ma.formations.multiconnector.dto.BankAccountResponseDTO;
import ma.formations.multiconnector.dto.CustomerResponseDTO;
import ma.formations.multiconnector.entities.BankAccount;
import ma.formations.multiconnector.entities.Customer;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class MapperBankAccount {

    public BankAccount fromRequestDTO(BankAccountRequestDTO dto) {
        BankAccount account = new BankAccount();
        account.setBalance(dto.getBalance());
        account.setCurrency(dto.getCurrency());
        account.setType(dto.getType());
        account.setCreatedAt(Instant.now());
        return account;
    }

    public BankAccountResponseDTO toResponseDTO(BankAccount bankAccount) {
        if (bankAccount == null) return null;
        BankAccountResponseDTO dto = new BankAccountResponseDTO();
        dto.setId(bankAccount.getId());
        dto.setBalance(bankAccount.getBalance());
        dto.setCreatedAt(bankAccount.getCreatedAt());
        dto.setCurrency(bankAccount.getCurrency());
        dto.setType(bankAccount.getType());
        Customer customer = bankAccount.getCustomer();
        if (customer != null) {
            CustomerResponseDTO customerDTO = new CustomerResponseDTO();
            customerDTO.setId(customer.getId());
            customerDTO.setName(customer.getName());
            customerDTO.setEmail(customer.getEmail());
            dto.setCustomer(customerDTO);
        }
        return dto;
    }
}
