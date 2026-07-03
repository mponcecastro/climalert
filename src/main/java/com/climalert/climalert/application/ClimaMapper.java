package com.climalert.climalert.application;

import com.climalert.climalert.domain.DatoClima;
import com.climalert.climalert.infrastructure.dto.WeatherResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class ClimaMapper {

  public DatoClima toDomain(WeatherResponseDTO dto, String ubicacion) {
    if (dto == null || dto.getCurrent() == null) {
      return null;
    }

    double temperatura = dto.getCurrent().getTempC();
    double humedad = dto.getCurrent().getHumidity();
    String condicion = "Desconocido";

    if (dto.getCurrent().getCondition() != null) {
      condicion = dto.getCurrent().getCondition().getText();
    }

    return new DatoClima(temperatura, humedad, condicion, ubicacion);
  }
}