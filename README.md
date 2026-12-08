# Library/Anwendung zum Mapping des DNPM-Datenmodells 2.1 in ein FHIR-Bundle

Diese Library/Anwendung ermöglicht das Mapping des DNPM-Datenmodells 2.1 für das Modellvorhaben Genomsequenzierung in
ein FHIR-Bundle.

## Anwendung

Die Jar-Datei enthält alle Abhängigkeiten und lässt sich mit folgendem Befehl ausführen:

```
java -jar <dateiname>.jar --filename <file> 
```

Weitere Optionen:

```
 usage:  java -jar <dateiname>.jar [--filename <arg>] [--filter-atc]
    [--help] [--mtb-only]

     Options                         Description               
 --help               Hilfe anzeigen                           
 --filter-atc         Nur Wirkstoffe mit ATC-Code-System mappen
 --mtb-only           Nur Ressourcen mit MTB-Profilen mappen   
 --filename <arg>     Datei   
```

### Als Library

```java
var dnpmJsonString = IOUtils.toString(fis, StandardCharsets.UTF_8);
var dnpmDataObject = Converter.fromJsonString(dnpmJsonString);

var mapper = PatientRecordMapper.defaultInstance();
var fhirJsonString = FhirContext.forR4().newJsonParser().encodeToString(mapper.mapToBundle(dnpmDataObject));

// ... do something with FHIR JSON String
```

### Referenz-Builder

Es sind aktuell drei Referenz-Builder implementiert

* `DefaultReferenceBuilder`: Die Standardimplementierung, nutzbar von zahlreichen Standorten
* `DizUniMrReferenceBuilder`: Implementierung für das DIZ der Universität Marburg
* `ToFhirReferenceBuilder`: Generierung von FHIR-Ressourcen-IDs und Referenzen via [to-fhir](https://github.com/diz-uker/to-fhir)-Library.

Über FhirProperties können Identifier-Systeme und meta.source standortspezifisch konfiguriert werden.

Weitere Implementierungen müssen das Interface `ReferenceBuilder` implementieren.

### Filter

Es gibt die Möglichkeit, bestimmte Inhalte zu filtern.

```java

var mapper = PatientRecordMapper.customInstance(
        new DefaultReferenceBuilder(),
        List.of(
                // Nur Wirkstoffe mit System 'http://fhir.de/CodeSystem/bfarm/atc' werden berücksichtigt
                new AtcCodeFilter()
        ),
        false
);
var fhirJsonString = FhirContext.forR4().newJsonParser().encodeToString(mapper.mapToBundle(dnpmDataObject));

```

Implementiert ist:

| Name          | Beschreibung                                                             |
|---------------|--------------------------------------------------------------------------|
| AtcCodeFilter | Filtert nach ATC-Code. Nur Wirkstoffe mit ATC-Code werden berücksichtigt |

## Umsetzung

### MII-MTB – Bereich: Behandlungsepisode

| FHIR-Profil                         | Status | 
|-------------------------------------|--------|
| Diagnose - Diagnose Primärtumor     | ⛅     |
| Diagnose - Tumorausbreitung         | ⛅ (1) |
| Diagnose - WHO-Grad ZNS             | ⛅ (2) |
| Diagnose - Oncotree                 | ⛅     |
| Probe - Tumorzellgehalt             | ⛅     |
| Therapieplan - CarePlan             | ☔ (3) |
| Therapieplan - Therapieempfehlung   | ⛅     |
| Therapieplan - Studieneinschluss    | ⛅     |
| Therapieplan - Weitere Empfehlungen | ☔ (4) |

1. Wird aktuell aus `otherClassifications` entnommen und ignoriert, wenn nur TNM angegeben ist.
2. Eingefügt nur, wenn DNPM-System `dnpm-dip/mtb/who-grading-cns-tumors` gegeben.
3. Aktuell nur mit Wirkstoffempfehlungen, Studieneinschlussempfehlungen und humangenetischen Beratungen
4. Aktuell nur humangenetische Beratung

### MII-MTB – Bereich: NGS-Bericht

| FHIR-Profil                      | Status           | MII Förderkriterien |
|----------------------------------|------------------|---------------------|
| Genomic Study                    | ⛅               |                     |
| Genomic Study Analysis         | ☔ (2)         | Verpflichtend (1)|
| Genomic Study Device           | ☔ (3)       |                     |
| Variante - Einfache Variante     | ⛅               | Verpflichtend       |
| Variante - Copy Number Variant   | ⛅               | Verpflichtend       |
| Variante - DNA-Fusion            | ⛅               | ~~Verpflichtend~~ (1)|
| Variante - RNA-Fusion            | ⛅               | ~~Verpflichtend~~ (1) |
| Gen. Implikation - diagnostisch  | ⛅               |                     |
| Gen. Implikation - therapeutisch | -                |                     |
| Mol Biomarker - TMB              | ⛅               | Verpflichtend       |
| Mol Biomarker - MSI              | ⛅               | Verpflichtend       |
| Mol Biomarker - HRD-Score        | ⛅               | Verpflichtend       |
| Mol Biomarker - BRCAness         | ⛅               | Verpflichtend       |
| RNA-Seq                          | Nicht vorgesehen | ~~Verpflichtend~~ (1)|

(1) offener Vorschlag zur Anpassung der Förderkriterien

(2) folgende Punkt sind noch offen / zu diskutieren:
- Focus referenziert aktuell Patient, IG empfiehlt diagnose
- Specimen Referenz wird noch nicht gesetzt
- Sequencer wird schon referenziert, aber Kits und Pipelines noch nicht

(3) Kits und Pipelines (device.type (function)) noch nicht implementiert.

### MII-MTB – Bereich: Molekular-Pathologie-Befund

| FHIR-Profil                    | Status | 
|--------------------------------|--------|
| DiagnosticReport               | -      |
| Immunhistochemie - Observation | ⛅     |
| P-Immunhistochemie             | -      |
| Immunhistochemie MMR MSI       | -      |
| Immunhistochemie PDL1          | -      |

### MII-MTB – Bereich: FollowUp

| FHIR-Profil            | Status | 
|------------------------|--------|
| Clinical Impression    | -      |
| Systemische Therapie   | -      |
| Antrag Kostenübernahme | -      |

### MII-Onco - Bereich: Diagnosen

| FHIR-Profil                          | Status | MII Förderkriterien |
|--------------------------------------|--------|---------------------|
| Diagnose: Condition                  | ⛅ (1) | Verpflichtend       |
| Frühere Tumorerkrankungen: Condition | -      |                     |
| Extension: ICD-O-3 Morphologie       | -      |                     |
| Erstdiagnose Evidenz: List           | -      |                     |

1. Aktuell ohne Morphologie. Verfikationsstatus ist im § MV 64e immer gesichert.

### MII-Onco - Bereich: TNM-Klassifikation

| FHIR-Profil                   | Status               | MII Förderkriterien |
|-------------------------------|----------------------|---------------------|
| TNM-Kategorie-T: Observation  | ⛅                   | Verpflichtend       |
| TNM-Kategorie-N: Observation  | ⛅                   | Verpflichtend       |
| TNM-Kategorie-M: Observation  | ⛅                   | Verpflichtend       |
| Extension: TNM-Prefix(c/p)    | ⛅ (1)               |                     |
| TNM-Symbol-a: Observation     | Nicht vorgesehen (2) |                     |
| TNM-Symbol-m: Observation     | Nicht vorgesehen (2) |                     |
| TNM-Kategorie-L: Observation  | Nicht vorgesehen (2) |                     |
| TNM-Kategorie-Pn: Observation | Nicht vorgesehen (2) |                     |
| TNM-Symbol-r: Observation     | Nicht vorgesehen (2) |                     |
| TNM-Kategorie-S: Observation  | Nicht vorgesehen (2) |                     |
| TNM-Kategorie-V: Observation  | Nicht vorgesehen (2) |                     |
| TNM-Symbol-y: Observation     | Nicht vorgesehen (2) |                     |

1. Jeweils in T, N und M enthalten
2. DNPM-Datenmodell enthält nicht alle erforderlichen Angaben

### MII-Onco - Bereich: Fernmetastasen

| FHIR-Profil                 | Status               | MII Förderkriterien |
|-----------------------------|----------------------|---------------------|
| Fernmetastasen: Observation | Nicht vorgesehen (1) | Verpflichtend       |

1. DNPM-Datenmodell enthält nicht alle erforderlichen Angaben

### MII-Onco - Bereich: Allgemeiner Leistungszustand

| FHIR-Profil                       | Status |
|-----------------------------------|--------|
| Allgemeiner Leistungszustand ECOG | ⛅     |

## Weitere Hinweise

Diese Software enthält eine Oncotree-Ontologie-Tabelle
aus https://github.com/cBioPortal/oncotree/blob/master/scripts/ontology_to_ontology_mapping_tool/ontology_mappings.txt.
Die Quelle ist unter der CC-BY-4.0 license veröffentlicht worden.
