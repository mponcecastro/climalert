package com.climalert.climalert.application;

import com.climalert.climalert.domain.DatoClima;
import com.climalert.climalert.infrastructure.DatoClimaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AlertasService {

  @Autowired
  private DatoClimaRepository repositorio;
  @Autowired
  private NotificacionesService servicioNotificaciones;

  @Scheduled(fixedRate = 60000)
  public void verificarAlertas() {
    Optional<DatoClima> ultimo = repositorio.findTopByOrderByRegistradoEnDesc();

    if (ultimo.isEmpty()) {
      System.out.println("[AlertasService] Sin datos climáticos aún.");
      return;
    }

    DatoClima dato = ultimo.get();

    if (dato.esCritico()) {
      System.out.println("[AlertasService] Condición crítica. Enviando alerta...");
      servicioNotificaciones.enviarAlerta(dato);
    } else {
      System.out.println("[AlertasService] Sin alertas. " + dato);
    }
  }
}