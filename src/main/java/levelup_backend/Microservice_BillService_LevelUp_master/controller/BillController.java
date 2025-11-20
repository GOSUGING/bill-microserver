package levelup_backend.Microservice_BillService_LevelUp_master.controller;

import levelup_backend.Microservice_BillService_LevelUp_master.model.Bill;
import levelup_backend.Microservice_BillService_LevelUp_master.service.BillService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bill")
public class BillController {

    private final BillService billService;

    public BillController(BillService billService) {
        this.billService = billService;
    }

    // Crear factura
    @PostMapping("/create")
    public Bill createBill(@RequestBody Bill bill) {
        return billService.createBill(bill);
    }

    // Obtener factura por ID
    @GetMapping("/{id}")
    public Bill getBill(@PathVariable Long id) {
        return billService.getBill(id);
    }

    // Listar todas las facturas
    @GetMapping("/list")
    public List<Bill> getAllBills() {
        return billService.getAllBills();
    }

    // Eliminar factura
    @DeleteMapping("/delete/{id}")
    public String deleteBill(@PathVariable Long id) {
        billService.deleteBill(id);
        return "Factura eliminada correctamente";
    }
}

