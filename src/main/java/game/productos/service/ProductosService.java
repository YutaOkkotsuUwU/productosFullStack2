package game.productos.service;

import game.productos.dto.Productos;
import game.productos.repository.ProductosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductosService {

    @Autowired
    private ProductosRepository repository;

    public List<Productos> getAll() {
        return repository.findAll();
    }

    public Productos save(Productos producto) {
        return repository.save(producto);
    }

    public Productos findById(int id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}