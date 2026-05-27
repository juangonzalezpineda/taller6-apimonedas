package apimonedas.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import apimonedas.entidades.CambioMoneda;
import apimonedas.entidades.CambioMonedaId;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface CambioMonedaRepositorio extends JpaRepository<CambioMoneda, CambioMonedaId> {
    @Query("SELECT c FROM CambioMoneda c WHERE c.idmoneda.sigla = :sigla AND c.fecha BETWEEN :desde AND :hasta")
    List<CambioMoneda> findBySiglaAndFechaBetween(@Param("sigla") String sigla, @Param("desde") LocalDate desde, @Param("hasta") LocalDate hasta);
}