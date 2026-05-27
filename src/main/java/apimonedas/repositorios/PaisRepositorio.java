package apimonedas.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import apimonedas.entidades.Pais;

@Repository
public interface PaisRepositorio extends JpaRepository<Pais, Long> {
}