package pe.edu.cibertec.elcortijo.gestionventas.service.impl;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.elcortijo.gestionventas.entity.EmpleadoEntity;
import pe.edu.cibertec.elcortijo.gestionventas.service.EmpleadoService;

@Service
public class EmpleadoServiceImpl extends  GenericServiceImpl<EmpleadoEntity, Integer> implements EmpleadoService {
    public EmpleadoServiceImpl(JpaRepository<EmpleadoEntity, Integer> repository) {
        this.repository = repository;
    }
}
