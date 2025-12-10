package ma.formations.multiconnector;

import ma.formations.multiconnector.entities.BankAccount;
import ma.formations.multiconnector.entities.Customer;
import ma.formations.multiconnector.enums.AccountType;
import ma.formations.multiconnector.enums.Currency;
import ma.formations.multiconnector.repositories.BankAccountRepository;
import ma.formations.multiconnector.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.Instant;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@SpringBootApplication
public class BankServiceMultiConnectorApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankServiceMultiConnectorApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository,
                                        BankAccountRepository bankAccountRepository) {
        return args -> {
            Customer c1 = customerRepository.save(Customer.builder().name("Alice").email("alice@example.com").build());
            Customer c2 = customerRepository.save(Customer.builder().name("Bob").email("bob@example.com").build());
            Customer c3 = customerRepository.save(Customer.builder().name("Charlie").email("charlie@example.com").build());

            List<Customer> customers = List.of(c1, c2, c3);
            Random random = new Random();
            Currency[] currencies = Currency.values();
            AccountType[] types = AccountType.values();

            for (Customer customer : customers) {
                int accountsCount = 1 + random.nextInt(2);
                for (int i = 0; i < accountsCount; i++) {
                    BankAccount account = BankAccount.builder()
                            .id(UUID.randomUUID().toString())
                            .balance(1000 + random.nextDouble() * 9000)
                            .createdAt(Instant.now())
                            .currency(currencies[random.nextInt(currencies.length)])
                            .type(types[random.nextInt(types.length)])
                            .customer(customer)
                            .build();
                    bankAccountRepository.save(account);
                }
            }
        };
    }
}
