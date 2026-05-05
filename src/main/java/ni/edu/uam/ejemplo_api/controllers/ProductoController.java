package ni.edu.uam.ejemplo_api.controllers;

import ni.edu.uam.ejemplo_api.models.Producto;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private List<Producto> listaProductos = new ArrayList<>();

    // 🔽 Obtener todos los productos (incluye descuento)
    @GetMapping
    public List<Producto> obtenerProductos() {
        return listaProductos;
    }

    // 🔽 Obtener por ID
    @GetMapping("/{id}")
    public Producto obtenerPorId(@PathVariable Long id) {
        return listaProductos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // 🔽 Crear producto
    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        listaProductos.add(producto);
        return producto;
    }

    // 🔽 Actualizar producto
    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Long id,
                                       @RequestBody Producto productoActualizado) {
        for (Producto p : listaProductos) {
            if (p.getId().equals(id)) {
                p.setNombre(productoActualizado.getNombre());
                p.setPrecio(productoActualizado.getPrecio());
                p.setStock(productoActualizado.getStock());
                return p;
            }
        }
        return null;
    }

    // 🔽 Eliminar producto
    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        listaProductos.removeIf(p -> p.getId().equals(id));
        return "Producto eliminado";
    }
}