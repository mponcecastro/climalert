package com.climalert.climalert.application;

import com.climalert.climalert.domain.DatoClima;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificacionesService {

  @Autowired
  private JavaMailSender mailSender;

  private static final String[] DESTINATARIOS = {
      "admin@clima.com",
      "emergencias@clima.com",
      "meteorologia@clima.com"
  };

  public void enviarAlerta(DatoClima dato) {
    SimpleMailMessage mensaje = new SimpleMailMessage();
    mensaje.setTo(DESTINATARIOS);
    mensaje.setSubject("ALERTA CLIMÁTICA");
    mensaje.setText(construirCuerpo(dato));

    mailSender.send(mensaje);
    System.out.println("[NotificacionesService] Correo de alerta enviado.");
  }

  private String construirCuerpo(DatoClima dato) {
    return """
                ALERTA CLIMÁTICA - CLIMALERT
                ==============================
                Se han detectado condiciones climáticas peligrosas:
                
                Ubicación:   %s
                Temperatura: %.1f°C
                Humedad:     %.1f%%
                Condición:   %s
                Registrado:  %s
                
                """.formatted(
        dato.getUbicacion(),
        dato.getTemperatura(),
        dato.getHumedad(),
        dato.getCondicion(),
        dato.getRegistradoEn()
    );
  }
}