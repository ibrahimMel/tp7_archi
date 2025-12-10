package ma.formations.multiconnector.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import ma.formations.multiconnector.enums.AccountType;
import ma.formations.multiconnector.enums.Currency;

@Data
public class BankAccountRequestDTO {
    @NotNull
    private Double balance;
    @NotNull
    private Currency currency;
    @NotNull
    private AccountType type;
    @NotNull
    private Long customerId;
}
