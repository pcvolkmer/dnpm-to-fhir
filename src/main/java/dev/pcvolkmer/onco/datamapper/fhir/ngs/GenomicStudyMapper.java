package dev.pcvolkmer.onco.datamapper.fhir.ngs;

import dev.pcvolkmer.mv64e.model.PatientRecord;
import dev.pcvolkmer.mv64e.model.SomaticNgsReport;
import dev.pcvolkmer.onco.datamapper.fhir.ProcedureMapper;
import dev.pcvolkmer.onco.datamapper.fhir.builders.ReferenceBuilder;
import dev.pcvolkmer.onco.datamapper.fhir.filter.Filter;
import java.util.List;
import org.hl7.fhir.r4.model.*;

public class GenomicStudyMapper extends ProcedureMapper<PatientRecord> {

  private final GenomicStudyAnalysisMapper genomicStudyAnalysisMapper;

  public GenomicStudyMapper(
      GenomicStudyAnalysisMapper genomicStudyAnalysisMapper,
      ReferenceBuilder referenceBuilder,
      List<Filter<? extends Type>> filters) {
    super(referenceBuilder, filters);
    this.genomicStudyAnalysisMapper = genomicStudyAnalysisMapper;
  }

  @Override
  public String getPatientId(PatientRecord item) {
    return item.getPatient().getId();
  }

  @Override
  public String getId(PatientRecord item) {
    return String.format("%s_ngsgs", item.getPatient().getId());
  }

  @Override
  public Procedure map(PatientRecord sourceItem) {
    var result = new Procedure();

    this.setResourceId(
        result,
        result.addIdentifier().setSystem(this.getSystem()).setValue(this.getId(sourceItem)));

    result.setMeta(
        new Meta()
            .setSource(this.fhirMetaSource)
            .addProfile(
                "https://www.medizininformatik-initiative.de/fhir/ext/modul-mtb/StructureDefinition/mii-pr-mtb-genomic-study"));

    result.setStatus(Procedure.ProcedureStatus.COMPLETED);

    result.setCategory(
        new CodeableConcept()
            .addCoding(
                new Coding()
                    .setSystem("http://terminology.hl7.org/CodeSystem/observation-category")
                    .setCode("laboratory")));

    if (null != sourceItem.getNgsReports()) {
      for (SomaticNgsReport item : sourceItem.getNgsReports()) {
        genomicStudyAnalysisMapper
            .getAnalysisReferences(item)
            .forEach(
                reference ->
                    result.addExtension(
                        new Extension(
                            "http://hl7.org/fhir/uv/genomics-reporting/StructureDefinition/genomic-study-analysis-ext",
                            reference)));
      }
    }

    result.setSubject(this.getPatientReference(sourceItem));

    return result;
  }
}
