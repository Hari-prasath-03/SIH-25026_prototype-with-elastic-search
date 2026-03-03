package tech.hariprasath.elasticsearchdemo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.hariprasath.elasticsearchdemo.model.HealthcareMapping;
import tech.hariprasath.elasticsearchdemo.service.HealthcareMappingService;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/healthcare")
@RequiredArgsConstructor
public class HealthcareMappingController {
    private final HealthcareMappingService service;

    @PostMapping()
    public ResponseEntity<HealthcareMapping> saveHealthcareMapping(@RequestBody HealthcareMapping healthcareMapping){
        return new ResponseEntity<>(service.save(healthcareMapping), HttpStatus.CREATED);
    }

    @PostMapping("/many")
    public ResponseEntity<Iterable<HealthcareMapping>> saveAllHealthcareMapping(@RequestBody List<HealthcareMapping> healthcareMapping){
        return new ResponseEntity<>(service.saveAll(healthcareMapping), HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<Set<HealthcareMapping>> searchHealthcareMapping(@RequestParam("q") String query){
        return new ResponseEntity<>(service.search(query), HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<Page<HealthcareMapping>> getAllHealthcareMapping(@RequestParam int page, @RequestParam int size){
        return new ResponseEntity<>(service.pagination(page, size), HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<Iterable<HealthcareMapping>> getAllHealthcareMapping(){
        return new ResponseEntity<>(service.findAll(), HttpStatus.OK);
    }

    @DeleteMapping("/clear")
    public ResponseEntity<?> deleteAllHealthcareMapping(){
        service.deleteAll();
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
