package apimonedas.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import apimonedas.entidades.Moneda;

@Repository
public interface MonedaRepositorio extends JpaRepository<Moneda, Long> {
    Moneda findBySigla(String sigla);
}