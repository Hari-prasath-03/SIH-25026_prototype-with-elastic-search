package tech.hariprasath.elasticsearchdemo.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import tech.hariprasath.elasticsearchdemo.model.HealthcareMapping;
import tech.hariprasath.elasticsearchdemo.repository.HealthcareMappingRepository;

import java.util.List;
import java.util.Set;

@Service
@Slf4j
@RequiredArgsConstructor
public class HealthcareMappingService {
    private final HealthcareMappingRepository repository;

    public HealthcareMapping save(HealthcareMapping mapping) {
        return repository.save(mapping);
    }

    public Iterable<HealthcareMapping> saveAll(List<HealthcareMapping> mappings) {
        return repository.saveAll(mappings);
    }

    public Set<HealthcareMapping> search(String query) {
        log.info("Searching for healthcare mapping for query {}", query);
        Set<HealthcareMapping> result = repository.findByNamasteTermContainingIgnoreCase(query);
        result.addAll(repository.findByTm2TermContainingIgnoreCase(query));
        result.addAll(repository.findByIcd11TermContainingIgnoreCase(query));
        return result;
    }

    public Page<HealthcareMapping> pagination(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }

    public Iterable<HealthcareMapping> findAll() {
        return repository.findAll();
    }

    public void deleteAll() {
        repository.deleteAll();
    }
}
