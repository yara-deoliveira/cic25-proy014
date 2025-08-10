package es.cic.curso25.proy014.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.cic.curso25.proy014.controller.NoEncontradoException;
import es.cic.curso25.proy014.model.Coche;
import es.cic.curso25.proy014.repository.CocheRepository;

@Service
@Transactional
public class CocheService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CocheService.class);

    @Autowired
    private CocheRepository cocheRepository;

    @Transactional(readOnly = true)
    public Coche getUnCoche(Long id) {
        LOGGER.info("Leyendo un coche con id " + id);
        return cocheRepository.findById(id).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<Coche> getAll() {
        LOGGER.info("Leyendo el listado de coches");
        return cocheRepository.findAll();
    }

    public Coche createCoche(Coche coche) {
        LOGGER.info("Creando un coche");
        return cocheRepository.save(coche);
    }

    public void actualizarCoche(Coche coche) {
        LOGGER.info("Actualizando un coche");
        
        Coche cocheExistente = cocheRepository.findById(coche.getId())
                .orElseThrow(() -> new NoEncontradoException("Coche no encontrado"));

        cocheExistente.setMatricula(coche.getMatricula());
        cocheExistente.setModelo(coche.getModelo());
        cocheExistente.setPropietario(coche.getPropietario());

        cocheRepository.save(cocheExistente);
    }

    public void deleteCoche(Long id) {
        LOGGER.info("Borrando un coche con el id " + id);
        cocheRepository.deleteById(id);
    }
}
