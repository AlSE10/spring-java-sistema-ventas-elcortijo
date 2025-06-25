package pe.edu.cibertec.elcortijo.gestionventas.service.impl;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.elcortijo.gestionventas.entity.ClienteEntity;
import pe.edu.cibertec.elcortijo.gestionventas.service.ClienteService;

@Service
public class ClienteServiceImpl extends GenericServiceImpl<ClienteEntity, Integer> implements ClienteService {
    public ClienteServiceImpl(JpaRepository<ClienteEntity, Integer> repository) {
        this.repository = repository;
    }
}
