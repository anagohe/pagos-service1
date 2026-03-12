package mx.anapaola.microservices.pagos.repository;

import mx.anapaola.microservices.pagos.model.Pago;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PagoRepository extends MongoRepository<Pago, String> {
}
