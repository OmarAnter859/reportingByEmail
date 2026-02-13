package org.skyoption.demo.repositories;

import org.skyoption.demo.entities.EmailOpen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmailOpenRepository extends JpaRepository<EmailOpen, Long> {
    long countByEmailId(String emailId);
}
