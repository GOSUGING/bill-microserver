package levelup_backend.Microservice_BillService_LevelUp_master.repository;


import levelup_backend.Microservice_BillService_LevelUp_master.model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill, Long> {
}
