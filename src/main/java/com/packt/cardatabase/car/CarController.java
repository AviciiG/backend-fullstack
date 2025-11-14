package com.packt.cardatabase.car;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarRepository repo;

    public CarController(CarRepository repo) {
        this.repo = repo;
    }

    // GET /api/cars
    @GetMapping
    public List<Car> getAll() {
        return repo.findAll();
    }

    // GET /api/cars/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Car> getOne(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/cars
    @PostMapping
    public ResponseEntity<Car> create(@RequestBody Car car) {
        Car saved = repo.save(car);
        return ResponseEntity.created(URI.create("/api/cars/" + saved.getId()))
                .body(saved);
    }

    // PUT /api/cars/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Car> update(@PathVariable Long id, @RequestBody Car car) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        car.setId(id);
        return ResponseEntity.ok(repo.save(car));
    }

    // DELETE /api/cars/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
