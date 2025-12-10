package ma.formations.multiconnector.web.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.formations.multiconnector.dto.BankAccountRequestDTO;
import ma.formations.multiconnector.dto.BankAccountResponseDTO;
import ma.formations.multiconnector.service.BankAccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class BankAccountRestController {

    private final BankAccountService bankAccountService;

    @GetMapping
    public List<BankAccountResponseDTO> getAllAccounts() {
        return bankAccountService.getAllAccounts();
    }

    @GetMapping("/{id}")
    public BankAccountResponseDTO getAccountById(@PathVariable String id) {
        return bankAccountService.getAccountById(id);
    }

    @PostMapping
    public ResponseEntity<BankAccountResponseDTO> createAccount(@RequestBody @Valid BankAccountRequestDTO dto) {
        return ResponseEntity.ok(bankAccountService.createAccount(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BankAccountResponseDTO> updateAccount(@PathVariable String id,
                                                                @RequestBody @Valid BankAccountRequestDTO dto) {
        return ResponseEntity.ok(bankAccountService.updateAccount(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable String id) {
        bankAccountService.deleteAccount(id);
        return ResponseEntity.noContent().build();
    }
}
