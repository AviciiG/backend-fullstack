package com.packt.cardatabase.owner;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {
    private final OwnerRepository repo;
    public OwnerController(OwnerRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Owner> getAll() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Owner> getOne(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Owner> create(@RequestBody Owner o) {
        Owner saved = repo.save(o);
        return ResponseEntity.created(URI.create("/api/owners/" + saved.getId())).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
