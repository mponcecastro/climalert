package com.climalert.climalert.infrastructure;

import com.climalert.climalert.domain.DatoClima;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface DatoClimaRepository extends JpaRepository<DatoClima, Long> {

  Optional<DatoClima> findTopByOrderByRegistradoEnDesc();
}