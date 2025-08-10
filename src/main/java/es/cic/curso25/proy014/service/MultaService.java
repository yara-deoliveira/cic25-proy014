package es.cic.curso25.proy014.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.cic.curso25.proy014.model.Coche;
import es.cic.curso25.proy014.model.Multa;
import es.cic.curso25.proy014.repository.MultaRepository;

@Service
@Transactional
public class MultaService {

    private static final Logger LOGGER = LoggerFactory.getLogger(MultaService.class);

    @Autowired
    private MultaRepository multaRepository;

    @Transactional(readOnly = true)
    public Multa get(Long id) {
        LOGGER.info("Leyendo la multa con id {}", id);
        return multaRepository.findById(id).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<Multa> getAll() {
        LOGGER.info("Leyendo todas las multas");
        return multaRepository.findAll();
    }

    public Multa createMulta(Multa multa) {
        LOGGER.info("Creando una multa");
        return multaRepository.save(multa);
    }

    public Multa updateMulta(Multa multa){
        LOGGER.info("Actualizando multa");
        return multaRepository.save(multa);
    }

    public void deleteMulta(Long id) {
        LOGGER.info("Borrando la multa con id " + id);
        multaRepository.deleteById(id);
    }

    //Lógica del ejercicio: 
    //crear multa por aparcamiento
    //leer todas las multas que tiene un coche

    public Multa createMultaAparcamiento(Coche coche, String motivo, double importe) {
        Multa multa = new Multa();
        multa.setCoche(coche);
        multa.setMotivo(motivo);
        multa.setImporte(importe);
        return multaRepository.save(multa);
    }

    @Transactional(readOnly = true)
    public List<Multa> getMultasPorCoche(Long cocheId) {
        return multaRepository.findByCocheId(cocheId);
    }

}
