package edu.umg.programacion3.repaso.service;

import edu.umg.programacion3.repaso.api.dto.AjusteStockRequest;
import edu.umg.programacion3.repaso.api.dto.ProductoRequest;
import edu.umg.programacion3.repaso.api.dto.ProductoResponse;
import edu.umg.programacion3.repaso.persistence.MarcaRepository;
import edu.umg.programacion3.repaso.persistence.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Parte 2 (mas desafiante): CRUD de productos ligados a una marca, reglas de negocio y ajuste de stock.
 */
@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final MarcaRepository marcaRepository;

    public ProductoService(ProductoRepository productoRepository, MarcaRepository marcaRepository) {
        this.productoRepository = productoRepository;
        this.marcaRepository = marcaRepository;
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> listarTodos() {
        throw new UnsupportedOperationException("TODO: todos los productos ordenados por nombre o por sku");
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> listarPorMarca(Long marcaId) {
        throw new UnsupportedOperationException("TODO: verificar que la marca exista; listar con findByMarcaIdOrderByNombreAsc");
    }

    @Transactional(readOnly = true)
    public ProductoResponse obtenerPorId(Long id) {
        throw new UnsupportedOperationException("TODO: buscar o 404; incluir nombre de marca en la respuesta");
    }

    @Transactional
    public ProductoResponse crear(ProductoRequest request) {
        throw new UnsupportedOperationException(
                "TODO: marca debe existir; precioUnitario > 0; sku unico; stock >= 0");
    }

    @Transactional
    public ProductoResponse actualizar(Long id, ProductoRequest request) {
        throw new UnsupportedOperationException(
                "TODO: actualizar campos; respetar sku unico si cambia; marca debe existir; precio > 0; stock >= 0");
    }

    @Transactional
    public void eliminar(Long id) {
        throw new UnsupportedOperationException("TODO: borrar solo si existe");
    }

    /**
     * Suma {@code delta} al stock. El stock final no puede ser negativo.
     */
    @Transactional
    public ProductoResponse ajustarStock(Long id, AjusteStockRequest request) {
        throw new UnsupportedOperationException("TODO: aplicar delta; validar stock >= 0 tras el cambio");
    }
}
