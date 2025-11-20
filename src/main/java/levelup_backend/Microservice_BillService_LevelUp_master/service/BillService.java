package levelup_backend.Microservice_BillService_LevelUp_master.service;

import levelup_backend.Microservice_BillService_LevelUp_master.model.Bill;
import java.util.List;

public interface BillService {

    Bill createBill(Bill bill);

    Bill getBill(Long id);

    List<Bill> getAllBills();

    void deleteBill(Long id);
}
