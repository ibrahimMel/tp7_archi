package ma.formations.multiconnector.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import ma.formations.multiconnector.dto.BankAccountRequestDTO;
import ma.formations.multiconnector.dto.BankAccountResponseDTO;
import ma.formations.multiconnector.entities.BankAccount;
import ma.formations.multiconnector.entities.Customer;
import ma.formations.multiconnector.mappers.MapperBankAccount;
import ma.formations.multiconnector.repositories.BankAccountRepository;
import ma.formations.multiconnector.repositories.CustomerRepository;
import ma.formations.multiconnector.service.BankAccountService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BankAccountServiceImpl implements BankAccountService {

    private final BankAccountRepository bankAccountRepository;
    private final CustomerRepository customerRepository;
    private final MapperBankAccount mapperBankAccount;

    @Override
    public List<BankAccountResponseDTO> getAllAccounts() {
        return bankAccountRepository.findAll()
                .stream()
                .map(mapperBankAccount::toResponseDTO)
                .toList();
    }

    @Override
    public BankAccountResponseDTO getAccountById(String id) {
        BankAccount bankAccount = bankAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        return mapperBankAccount.toResponseDTO(bankAccount);
    }

    @Override
    public BankAccountResponseDTO createAccount(BankAccountRequestDTO dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        BankAccount bankAccount = mapperBankAccount.fromRequestDTO(dto);
        bankAccount.setCustomer(customer);
        bankAccount = bankAccountRepository.save(bankAccount);
        return mapperBankAccount.toResponseDTO(bankAccount);
    }

    @Override
    public BankAccountResponseDTO updateAccount(String id, BankAccountRequestDTO dto) {
        BankAccount existing = bankAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        existing.setBalance(dto.getBalance());
        existing.setCurrency(dto.getCurrency());
        existing.setType(dto.getType());
        existing.setCustomer(customer);
        existing = bankAccountRepository.save(existing);
        return mapperBankAccount.toResponseDTO(existing);
    }

    @Override
    public void deleteAccount(String id) {
        bankAccountRepository.deleteById(id);
    }
}
