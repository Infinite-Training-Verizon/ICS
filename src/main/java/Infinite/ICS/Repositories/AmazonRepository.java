package Infinite.ICS.Repositories;

import Infinite.ICS.Entities.AmazonCustomers;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AmazonRepository extends JpaRepository<AmazonCustomers, Long> {
}
