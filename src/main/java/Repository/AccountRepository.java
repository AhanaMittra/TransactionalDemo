package Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TransactionalDemo.domain.Account;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByOwner(String owner);
}