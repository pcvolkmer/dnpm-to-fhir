package dev.pcvolkmer.onco.datamapper.fhir.ngs;

import dev.pcvolkmer.mv64e.model.SomaticNgsReport;
import dev.pcvolkmer.onco.datamapper.fhir.ProcedureMapper;
import dev.pcvolkmer.onco.datamapper.fhir.builders.ReferenceBuilder;
import dev.pcvolkmer.onco.datamapper.fhir.filter.Filter;
import java.util.List;
import org.hl7.fhir.r4.model.*;

public class GenomicStudyAnalysisMapper extends ProcedureMapper<SomaticNgsReport> {

  public GenomicStudyAnalysisMapper(
      ReferenceBuilder referenceBuilder, List<Filter<? extends Type>> filters) {
    super(referenceBuilder, filters);
  }

  @Override
  public String getPatientId(SomaticNgsReport item) {
    return item.getPatient().getId();
  }

  @Override
  public String getId(SomaticNgsReport item) {
    return String.format("%s_ngsgsa", item.getId());
  }

  @Override
  public Procedure map(SomaticNgsReport sourceItem) {
    var result = new Procedure();

    result.addIdentifier().setSystem(this.getSystem()).setValue(this.getId(sourceItem));

    result.setMeta(
        new Meta()
            .setSource(this.fhirMetaSource)
            .addProfile(
                "https://www.medizininformatik-initiative.de/fhir/ext/modul-mtb/StructureDefinition/mii-pr-mtb-genomic-study-analysis"));

    result.setStatus(Procedure.ProcedureStatus.COMPLETED);

    result.setCategory(
        new CodeableConcept()
            .addCoding(
                new Coding()
                    .setSystem("http://terminology.hl7.org/CodeSystem/observation-category")
                    .setCode("laboratory")));

    result
        .addExtension()
        .setUrl(
            "http://hl7.org/fhir/uv/genomics-reporting/StructureDefinition/genomic-study-analysis-method-type")
        .setValue(
            new CodeableConcept()
                .addCoding(
                    new Coding()
                        .setSystem(
                            "http://hl7.org/fhir/uv/genomics-reporting/CodeSystem/genomic-study-method-type-cs")
                        .setCode("ngs-mps")
                        .setDisplay("Next-Generation (NGS)/Massively parallel sequencing (MPS)")));

    result
        .addExtension()
        .setUrl(
            "http://hl7.org/fhir/uv/genomics-reporting/StructureDefinition/genomic-study-analysis-focus")
        .setValue(this.getPatientReference(sourceItem));

    result
        .addExtension()
        .setUrl(
            "http://hl7.org/fhir/uv/genomics-reporting/StructureDefinition/genomic-study-analysis-genome-build")
        .setValue(this.getRefGenomeCoding(sourceItem));

    result.setSubject(this.getPatientReference(sourceItem));

    return result;
  }

  private Coding getRefGenomeCoding(SomaticNgsReport sourceItem) {
    switch (sourceItem.getMetadata().get(0).getReferenceGenome()) {
      case "HG19":
        return new CodeableConcept()
            .addCoding()
            .setSystem("http://loinc.org")
            .setCode("LA14029-5")
            .setDisplay("GRCh37");
      case "HG38":
        return new CodeableConcept()
            .addCoding()
            .setSystem("http://loinc.org")
            .setCode("LA26806-2")
            .setDisplay("GRCh38");
      default:
        throw new IllegalArgumentException(
            "Unknown reference genome: " + sourceItem.getMetadata().get(0).getReferenceGenome());
    }
  }
}
