package utez.edu.mx.backhospitales.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import utez.edu.mx.backhospitales.Utils.APIResponse;
import utez.edu.mx.backhospitales.models.Cama;
import utez.edu.mx.backhospitales.models.Enfermero;
import utez.edu.mx.backhospitales.models.Paciente;
import utez.edu.mx.backhospitales.repositories.CamaRepository;
import utez.edu.mx.backhospitales.repositories.EnfermeroRepository;
import utez.edu.mx.backhospitales.repositories.PacienteRepository;

import java.util.*;

@Service
public class EnfermeroService {
    @Autowired
    private EnfermeroRepository enfermeroRepository;

    @Autowired
    private CamaRepository camaRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    public APIResponse FindAll(){
        try {
            List<Enfermero> lista = enfermeroRepository.findAll();
            return new APIResponse(lista,false, "peticion exitosa :D" , HttpStatus.OK);
        } catch (Exception ex){
            ex.printStackTrace();
            return new APIResponse(true,"Error interno",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public APIResponse FindById(Long id){
        try {
            Optional<Enfermero> found = enfermeroRepository.findById(id);
            if (found.isPresent()){
                return new APIResponse(found.get(), false, "Operacion exitosa :D", HttpStatus.OK);
            }
            return new APIResponse( true, "Enfermero no encontrado", HttpStatus.OK);
        } catch (Exception ex){
            ex.printStackTrace();
            return new APIResponse(true ,"Ha ocurrido un error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public APIResponse Create(Enfermero enfermero){
        try {
            enfermeroRepository.save(enfermero);
            return new APIResponse(false, "Enfermero guardado con exito", HttpStatus.OK);
        } catch (Exception ex){
            ex.printStackTrace();
            return new APIResponse(true, "Error al registrar el enfermero", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public APIResponse Update(Long id, Enfermero act){
        try {
            Optional<Enfermero> found = enfermeroRepository.findById(id);
            if (found.isEmpty()){
                return new APIResponse(true, "No se encontro el enfermero", HttpStatus.INTERNAL_SERVER_ERROR);
            }
            Enfermero e = found.get();
            e.setNombre(act.getNombre());
            e.setApellido(act.getApellido());
            e.setCorreo(act.getCorreo());
            e.setTelefono(act.getTelefono());
            enfermeroRepository.save(e);
            return new APIResponse(false, "Enfermero actualizado con exito", HttpStatus.OK);
        } catch (Exception ex){
            ex.printStackTrace();
            return new APIResponse(true, "Error al actualizar el enfermero", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public APIResponse Eliminar(Long id){
        try {
            if (id == null){
                return new APIResponse(true, "No se encontro el enfermero", HttpStatus.INTERNAL_SERVER_ERROR);
            }
            enfermeroRepository.deleteById(id);
            return new APIResponse(false, "Operacion exitosa", HttpStatus.OK);
        } catch (Exception ex){
            ex.printStackTrace();
            return new APIResponse(true, "Error al eliminar el enfermero", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public APIResponse setNotificaciones(Long idEnfermero, boolean activar){
        try {
            Optional<Enfermero> opt = enfermeroRepository.findById(idEnfermero);
            if (opt.isEmpty()){
                return new APIResponse(true, "Enfermero no encontrado", HttpStatus.OK);
            }
            Enfermero e = opt.get();
            e.setNotificacionesActivas(activar);
            enfermeroRepository.save(e);
            return new APIResponse(false, "Configuración guardada", HttpStatus.OK);
        } catch (Exception ex){
            ex.printStackTrace();
            return new APIResponse(true, "Error interno", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public APIResponse verCamasAsignadas(Long idEnfermero){
        try {
            Optional<Enfermero> opt = enfermeroRepository.findById(idEnfermero);
            if (opt.isEmpty()){
                return new APIResponse(true, "Enfermero no encontrado", HttpStatus.OK);
            }
            Enfermero e = opt.get();
            Set<Cama> camas = e.getCamas();
            return new APIResponse(camas, false, "Camas obtenidas", HttpStatus.OK);
        } catch (Exception ex){
            ex.printStackTrace();
            return new APIResponse(true, "Error interno", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public APIResponse verDatosBasicosPaciente(Long camaId){
        try {
            Optional<Cama> opt = camaRepository.findById(camaId);
            if (opt.isEmpty()){
                return new APIResponse(true, "Cama no encontrada", HttpStatus.OK);
            }
            Cama cama = opt.get();
            if (cama.getPaciente() == null){
                return new APIResponse(true, "No hay paciente asignado", HttpStatus.OK);
            }
            Paciente p = cama.getPaciente();
            Map<String,Object> data = new HashMap<>();
            data.put("id", p.getId());
            data.put("nombre", p.getNombre());
            data.put("apellido", p.getApellido());
            data.put("edad", p.getEdad());
            data.put("diagnostico", p.getDiagnostico());
            return new APIResponse(data, false, "Datos del paciente", HttpStatus.OK);
        } catch (Exception ex){
            ex.printStackTrace();
            return new APIResponse(true, "Error interno", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
