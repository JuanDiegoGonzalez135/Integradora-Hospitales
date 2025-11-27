package utez.edu.mx.backhospitales.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utez.edu.mx.backhospitales.models.Cama;
import utez.edu.mx.backhospitales.models.Notificacion;
import utez.edu.mx.backhospitales.models.Paciente;
import utez.edu.mx.backhospitales.repositories.NotificacionRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {
    @Autowired
    private NotificacionRepository notificacionRepository;

    public Notificacion createNotification(Cama cama, Paciente paciente, String mensaje, boolean enviarAIsla, boolean enviarEnfermero){
        try {
            Notificacion n = new Notificacion();
            n.setCama(cama);
            n.setPaciente(paciente);
            n.setFecha(LocalDateTime.now());
            n.setLeida(false);
            n.setEnviadaAIsla(enviarAIsla);
            n.setEnviadaAEnfermero(enviarEnfermero);
            n.setMensaje(mensaje);
            notificacionRepository.save(n);
            // Aquí se podría integrar envío real (WebSocket, push, SMS...)
            return n;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public List<Notificacion> getNotificationsForCama(Long camaId){
        return notificacionRepository.findByCamaIdOrderByFechaDesc(camaId);
    }

    public Notificacion markAsRead(Long id){
        try {
            var opt = notificacionRepository.findById(id);
            if (opt.isPresent()){
                var n = opt.get();
                n.setLeida(true);
                notificacionRepository.save(n);
                return n;
            }
            return null;
        } catch (Exception ex){
            ex.printStackTrace();
            return null;
        }
    }
}