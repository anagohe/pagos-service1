package mx.anapaola.microservices.pagos.controller;

import lombok.RequiredArgsConstructor;
import mx.anapaola.microservices.pagos.model.Pago;
import mx.anapaola.microservices.pagos.repository.PagoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagos")
@RequiredArgsConstructor
public class PagoController {

    private final PagoRepository pagoRepository;

    @GetMapping
    public ResponseEntity<List<Pago>> getAllPagos() {
        List<Pago> pagos = pagoRepository.findAll();
        return ResponseEntity.ok(pagos);
    }

    @PostMapping
    public ResponseEntity<Pago> createPago(@RequestBody Pago pago) {
        Pago savedPago = pagoRepository.save(pago);
        return new ResponseEntity<>(savedPago, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pago> getPagoById(@PathVariable String id) {
        return pagoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
