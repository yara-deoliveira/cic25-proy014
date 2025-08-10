package es.cic.curso25.proy014.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.cic.curso25.proy014.controller.NoEncontradoException;
import es.cic.curso25.proy014.controller.PlazaOcupadaException;
import es.cic.curso25.proy014.model.Coche;
import es.cic.curso25.proy014.model.Plaza;

import es.cic.curso25.proy014.repository.PlazaRepository;

@Service
@Transactional
public class PlazaService {

    private static final Logger LOGGER = LoggerFactory.getLogger(PlazaService.class);

    @Autowired
    private PlazaRepository plazaRepository;

    @Autowired
    private MultaService multaService;


    @Transactional(readOnly = true)
    public Plaza get(Long id) {
        LOGGER.info("Leyendo la plaza con id {}", id);
        return plazaRepository.findById(id).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<Plaza> getAll() {
        LOGGER.info("Leyendo el listado de plazas");
        return plazaRepository.findAll();
    }

    public Plaza createPlaza(Plaza plaza) {
        LOGGER.info("Creando plaza");
        return plazaRepository.save(plaza);
    }

    public void updatePlaza(Plaza plaza){
        LOGGER.info("Actualizando la plaza");
        plazaRepository.save(plaza);

    }
    public void deletePlaza(Long id) {
        LOGGER.info("Borrando la plaza con id {}", id);
        plazaRepository.deleteById(id);
    }

    //Lógica del ejercicio: aparcar coche en plaza y liberar plaza

    public void aparcarCocheEnPlaza(Long plazaId, Coche coche) {
        Plaza plaza = plazaRepository.findById(plazaId)
                .orElseThrow(() -> new NoEncontradoException("No se encuentra la plaza"));

        if (plaza.isOcupada()) {
            throw new PlazaOcupadaException("La plaza se encuentra ocupada");
        }

        // Poner multa si la plaza no es del propietario del coche
        if (plaza.getCocheAparcado() != null && !plaza.getCocheAparcado().getId().equals(coche.getId())) {
        multaService.createMultaAparcamiento(coche, "Aparcar en plaza ajena", 100.0);
        }


        plaza.setCocheAparcado(coche);
        plaza.setOcupada(true);
        plazaRepository.save(plaza);

        LOGGER.info("Coche {} aparcado en la plaza {}", coche.getId(), plaza.getId());
    }

    public void liberarPlaza(Long plazaId) {
        Plaza plaza = plazaRepository.findById(plazaId)
                .orElseThrow(() -> new NoEncontradoException("No se encuentra la plaza"));

        plaza.setCocheAparcado(null);
        plaza.setOcupada(false);
        plazaRepository.save(plaza);

        LOGGER.info("Plaza {} liberada", plaza.getId());
    }

}
