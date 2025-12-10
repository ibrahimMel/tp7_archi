package ma.formations.multiconnector.dto;

import lombok.Data;
import ma.formations.multiconnector.enums.AccountType;
import ma.formations.multiconnector.enums.Currency;

import java.time.Instant;

@Data
public class BankAccountResponseDTO {
    private String id;
    private Double balance;
    private Instant createdAt;
    private Currency currency;
    private AccountType type;
    private CustomerResponseDTO customer;
}
