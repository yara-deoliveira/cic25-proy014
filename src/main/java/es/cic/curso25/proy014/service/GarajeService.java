package es.cic.curso25.proy014.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.cic.curso25.proy014.controller.NoEncontradoException;
import es.cic.curso25.proy014.controller.SecurityCreationException;
import es.cic.curso25.proy014.model.Garaje;
import es.cic.curso25.proy014.model.Plaza;
import es.cic.curso25.proy014.repository.GarajeRepository;
import es.cic.curso25.proy014.repository.PlazaRepository;

@Service
@Transactional
public class GarajeService {

    private static final Logger LOGGER = LoggerFactory.getLogger(GarajeService.class);

    @Autowired
    private GarajeRepository garajeRepository;

    @Autowired
    private PlazaRepository plazaRepository;


    @Transactional(readOnly = true)
    public Garaje get() {
        LOGGER.info("Leyendo un garaje");
        return garajeRepository.findTopByOrderByIdAsc();
    }

    @Transactional(readOnly = true)
    public List<Garaje> getAll() {
        LOGGER.info("Leyendo el listado de garajes"); //Debería existir solamente 1 garaje
        return garajeRepository.findAll();
    }

    public Garaje createGarajeConPlazas(Garaje garaje, List<Plaza> plazas) {
        LOGGER.info("Creando un garaje si no existe");
        if (garajeRepository.count() > 0) {
            throw new SecurityCreationException("Ya existe un garaje"); 
        }
        Garaje nuevoGaraje = garajeRepository.save(garaje);
        for (Plaza plaza : plazas) {
            plaza.setGaraje(nuevoGaraje);
            plazaRepository.save(plaza);
        }
        return nuevoGaraje;
    }

    public void updateGaraje(Garaje garajeActualizado) {
        LOGGER.info("Actualizando garaje con id " + garajeActualizado.getId());

        Garaje garajeExistente = garajeRepository.findById(garajeActualizado.getId())
            .orElseThrow(() -> new NoEncontradoException("Garaje no encontrado"));

        garajeExistente.setNombre(garajeActualizado.getNombre());
        garajeRepository.save(garajeExistente);
    }


    public void deleteGaraje(Long id) {
        LOGGER.info("Borrando el garaje con {}", id);
        garajeRepository.deleteById(id);
    }
}
