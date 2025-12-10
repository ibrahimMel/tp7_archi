package ma.formations.multiconnector.dto;

import lombok.Data;

import java.util.List;

@Data
public class CustomerResponseDTO {
    private Long id;
    private String name;
    private String email;
    private List<BankAccountResponseDTO> accounts;
}
