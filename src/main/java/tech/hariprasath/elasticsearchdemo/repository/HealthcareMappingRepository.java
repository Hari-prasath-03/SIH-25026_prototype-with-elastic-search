package tech.hariprasath.elasticsearchdemo.repository;

import lombok.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;
import tech.hariprasath.elasticsearchdemo.model.HealthcareMapping;

import java.util.Set;

@Repository
public interface HealthcareMappingRepository extends ElasticsearchRepository<HealthcareMapping ,String> {

    Page<HealthcareMapping> findAll(@NonNull Pageable pageable);

    Set<HealthcareMapping> findByNamasteTermContainingIgnoreCase(String namasteTerm);

    Set<HealthcareMapping> findByTm2TermContainingIgnoreCase(String tm2Term);

    Set<HealthcareMapping> findByIcd11TermContainingIgnoreCase(String icd11Term);
}
