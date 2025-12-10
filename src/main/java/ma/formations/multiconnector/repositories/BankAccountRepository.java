package ma.formations.multiconnector.repositories;

import ma.formations.multiconnector.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
}
