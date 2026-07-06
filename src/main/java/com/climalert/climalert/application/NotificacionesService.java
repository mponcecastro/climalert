package com.climalert.climalert.application;

import com.climalert.climalert.domain.DatoClima;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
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

    try {
      mailSender.send(mensaje);
      System.out.println("[NotificacionesService] [EXITO] Correo de alerta enviado a los destinatarios.");

    } catch (MailException e) {
      // si falla el envío atrapamos la excepción para que no corte la ejecución
      // en 1 minuto va a volver a intentar enviar el mail
      System.err.println("[NotificacionesService] [ERROR GRAVE] No se pudo enviar el correo de alerta.");
      System.err.println("[NotificacionesService] [DETALLE] Motivo: " + e.getMessage());
    }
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