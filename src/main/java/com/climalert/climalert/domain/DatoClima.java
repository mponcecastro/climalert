package com.climalert.climalert.domain;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Entity
public class DatoClima {

  private static final double UMBRAL_TEMPERATURA = 35.0;
  private static final double UMBRAL_HUMEDAD = 60.0;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private double temperatura;
  private double humedad;
  private String condicion;
  private String ubicacion;
  private LocalDateTime registradoEn;

  public DatoClima(){}

  public DatoClima(double temperatura, double humedad, String condicion, String ubicacion) {
    this.temperatura = temperatura;
    this.humedad = humedad;
    this.condicion = condicion;
    this.ubicacion = ubicacion;
    this.registradoEn = LocalDateTime.now();
  }

  public boolean esCritico() {
    return temperatura > UMBRAL_TEMPERATURA && humedad > UMBRAL_HUMEDAD;
  }

  @Override
  public String toString() {
    return String.format("Ubicación: %s | Temp: %.1f°C | Humedad: %.1f%% | Condición: %s | Hora: %s",
        ubicacion, temperatura, humedad, condicion, registradoEn);
  }
}