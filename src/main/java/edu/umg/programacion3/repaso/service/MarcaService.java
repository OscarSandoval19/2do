package edu.umg.programacion3.repaso.service;

import edu.umg.programacion3.repaso.api.dto.MarcaRequest;
import edu.umg.programacion3.repaso.api.dto.MarcaResponse;
import edu.umg.programacion3.repaso.api.exception.RecursoNoEncontradoException;
import edu.umg.programacion3.repaso.domain.model.Marca;
import edu.umg.programacion3.repaso.persistence.MarcaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MarcaService {

    private final MarcaRepository marcaRepository;

    public MarcaService(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    @Transactional(readOnly = true)
    public List<MarcaResponse> listarTodas() {
        return marcaRepository.findAllByOrderByNombreAsc().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public MarcaResponse obtenerPorId(Long id) {
        Marca marca = marcaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe marca con id " + id));
        return toResponse(marca);
    }

    @Transactional
    public MarcaResponse crear(MarcaRequest request) {
        String nombre = request.nombre().trim();
        if (marcaRepository.findByNombreIgnoreCase(nombre).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe una marca con el mismo nombre (sin distinguir mayúsculas/minúsculas)");
        }
        Marca nueva = new Marca();
        nueva.setNombre(nombre);
        Marca guardada = marcaRepository.save(nueva);
        return toResponse(guardada);
    }

    private MarcaResponse toResponse(Marca marca) {
        return new MarcaResponse(marca.getId(), marca.getNombre());
    }
}
