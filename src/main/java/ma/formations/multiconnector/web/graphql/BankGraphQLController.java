package ma.formations.multiconnector.web.graphql;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import ma.formations.multiconnector.dto.BankAccountRequestDTO;
import ma.formations.multiconnector.dto.BankAccountResponseDTO;
import ma.formations.multiconnector.dto.CustomerRequestDTO;
import ma.formations.multiconnector.dto.CustomerResponseDTO;
import ma.formations.multiconnector.enums.AccountType;
import ma.formations.multiconnector.enums.Currency;
import ma.formations.multiconnector.service.BankAccountService;
import ma.formations.multiconnector.service.CustomerService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BankGraphQLController {

    private final BankAccountService bankAccountService;
    private final CustomerService customerService;

    @QueryMapping
    public List<BankAccountResponseDTO> accounts() {
        return bankAccountService.getAllAccounts();
    }

    @QueryMapping
    public BankAccountResponseDTO accountById(@Argument String id) {
        return bankAccountService.getAccountById(id);
    }

    @QueryMapping
    public List<CustomerResponseDTO> customers() {
        return customerService.getAllCustomers();
    }

    @QueryMapping
    public CustomerResponseDTO customerById(@Argument Long id) {
        return customerService.getCustomerById(id);
    }

    @MutationMapping
    public BankAccountResponseDTO createAccount(@Argument BankAccountInput input) {
        return bankAccountService.createAccount(toAccountRequestDTO(input));
    }

    @MutationMapping
    public BankAccountResponseDTO updateAccount(@Argument String id, @Argument BankAccountInput input) {
        return bankAccountService.updateAccount(id, toAccountRequestDTO(input));
    }

    @MutationMapping
    public Boolean deleteAccount(@Argument String id) {
        bankAccountService.deleteAccount(id);
        return true;
    }

    @MutationMapping
    public CustomerResponseDTO createCustomer(@Argument CustomerInput input) {
        return customerService.createCustomer(toCustomerRequestDTO(input));
    }

    @MutationMapping
    public CustomerResponseDTO updateCustomer(@Argument Long id, @Argument CustomerInput input) {
        return customerService.updateCustomer(id, toCustomerRequestDTO(input));
    }

    @MutationMapping
    public Boolean deleteCustomer(@Argument Long id) {
        customerService.deleteCustomer(id);
        return true;
    }

    private BankAccountRequestDTO toAccountRequestDTO(BankAccountInput input) {
        BankAccountRequestDTO dto = new BankAccountRequestDTO();
        dto.setBalance(input.getBalance());
        dto.setCurrency(Currency.valueOf(input.getCurrency()));
        dto.setType(AccountType.valueOf(input.getType()));
        dto.setCustomerId(Long.parseLong(input.getCustomerId()));
        return dto;
    }

    private CustomerRequestDTO toCustomerRequestDTO(CustomerInput input) {
        CustomerRequestDTO dto = new CustomerRequestDTO();
        dto.setName(input.getName());
        dto.setEmail(input.getEmail());
        return dto;
    }

    @Data
    public static class BankAccountInput {
        private Double balance;
        private String currency;
        private String type;
        private String customerId;
    }

    @Data
    public static class CustomerInput {
        private String name;
        private String email;
    }
}
