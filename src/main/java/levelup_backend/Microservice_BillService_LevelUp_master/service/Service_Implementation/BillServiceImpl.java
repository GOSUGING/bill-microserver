package levelup_backend.Microservice_BillService_LevelUp_master.service.Service_Implementation;


import levelup_backend.Microservice_BillService_LevelUp_master.model.Bill;
import levelup_backend.Microservice_BillService_LevelUp_master.repository.BillRepository;
import levelup_backend.Microservice_BillService_LevelUp_master.service.BillService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillServiceImpl implements BillService {

    private final BillRepository billRepository;

    public BillServiceImpl(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    @Override
    public Bill createBill(Bill bill) {
        if (bill.getCreatedAt() == null) {
            bill.setCreatedAt(java.time.LocalDateTime.now());
        }
        return billRepository.save(bill);
    }

    @Override
    public Bill getBill(Long id) {
        return billRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill no encontrada"));
    }

    @Override
    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    @Override
    public void deleteBill(Long id) {
        billRepository.deleteById(id);
    }
}

