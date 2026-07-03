package com.climalert.climalert.application;

import com.climalert.climalert.domain.DatoClima;
import com.climalert.climalert.infrastructure.DatoClimaRepository;
import com.climalert.climalert.infrastructure.dto.WeatherResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ClimaService {

  @Autowired
  private RestTemplate restTemplate;
  @Autowired
  private DatoClimaRepository repositorio;
  @Autowired
  private ClimaMapper climaMapper;

  @Value("${weather.api.key}")
  private String apiKey;
  @Value("${weather.api.url}")
  private String apiUrl;
  @Value("${weather.api.location}")
  private String ubicacion;

  @Scheduled(fixedRate = 300000)
  public void obtenerYGuardarClima() {

    String url = apiUrl + "?key=" + apiKey + "&q=" + ubicacion + "&lang=es";
    WeatherResponseDTO respuesta = restTemplate.getForObject(url, WeatherResponseDTO.class);

    if (respuesta != null) {
      DatoClima dato = climaMapper.toDomain(respuesta, ubicacion);
      repositorio.save(dato);

      System.out.println("[ClimaService] Dato guardado exitosamente: " + dato.getTemperatura() + "°C");
    }
  }
}