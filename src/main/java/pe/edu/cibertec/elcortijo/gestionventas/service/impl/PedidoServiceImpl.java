package pe.edu.cibertec.elcortijo.gestionventas.service.impl;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.elcortijo.gestionventas.entity.PedidoEntity;
import pe.edu.cibertec.elcortijo.gestionventas.service.PedidoService;

@Service
public class PedidoServiceImpl extends  GenericServiceImpl<PedidoEntity, Integer> implements PedidoService {
    public PedidoServiceImpl(JpaRepository<PedidoEntity, Integer> repository) {
        this.repository = repository;
    }
}
