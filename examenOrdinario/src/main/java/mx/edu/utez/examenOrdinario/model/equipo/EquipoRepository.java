package mx.edu.utez.examenOrdinario.model.equipo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipoRepository extends JpaRepository<Equipo, Long>{

    List<Equipo> findByDisponibleTrueAndNombreContainingIgnoreCase(String nombre);

}
