package ma.formations.multiconnector.service;

import ma.formations.multiconnector.dto.BankAccountRequestDTO;
import ma.formations.multiconnector.dto.BankAccountResponseDTO;

import java.util.List;

public interface BankAccountService {
    List<BankAccountResponseDTO> getAllAccounts();
    BankAccountResponseDTO getAccountById(String id);
    BankAccountResponseDTO createAccount(BankAccountRequestDTO dto);
    BankAccountResponseDTO updateAccount(String id, BankAccountRequestDTO dto);
    void deleteAccount(String id);
}
