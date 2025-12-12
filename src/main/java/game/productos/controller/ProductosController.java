package game.productos.controller;

import game.productos.dto.Productos;
import game.productos.service.ProductosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
@CrossOrigin(origins = "*") // <--- SOLUCIÓN AL ERROR DE CONEXIÓN (CORS)
public class ProductosController {

    @Autowired
    private ProductosService service;

    @GetMapping
    public List<Productos> getAll() {
        return service.getAll();
    }

    @PostMapping("/add")
    public ResponseEntity<Productos> create(@RequestBody Productos producto) {
        Productos nuevo = service.save(producto);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Productos> getById(@PathVariable int id) {
        Productos prod = service.findById(id);
        if (prod != null) {
            return ResponseEntity.ok(prod);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Productos> update(@PathVariable int id, @RequestBody Productos detalles) {
        Productos prod = service.findById(id);

        if (prod != null) {
            prod.setNombre(detalles.getNombre());
            prod.setPrecio(detalles.getPrecio());
            prod.setStock(detalles.getStock());
            prod.setImagen(detalles.getImagen());

            Productos actualizado = service.save(prod);
            return ResponseEntity.ok(actualizado);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        Productos prod = service.findById(id);
        if (prod != null) {
            service.delete(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
