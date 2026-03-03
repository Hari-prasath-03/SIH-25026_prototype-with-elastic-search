package tech.hariprasath.elasticsearchdemo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Setting;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(indexName = "healthcare_mapping")
@Setting(settingPath = "/es-settings/healthcare-mapping-settings.json")
public class HealthcareMapping {

    @Id
    private String id;

    private String namasteCode;
    private String namasteTerm;

    private String tm2Code;
    private String tm2Term;

    private String icd11Code;
    private String icd11Term;
}

/* *
    Eg Data:
    "namasteCode": "N001",
    "namasteTerm": "Nadi Pariksha 5",
    "tm2Code": "TM2-001",
    "tm2Term": "Pulse diagnosis",
    "icd11Code": "MB23.41",
    "icd11Term": "Other specified headache"
* */