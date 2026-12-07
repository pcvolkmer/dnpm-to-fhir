package dev.pcvolkmer.onco.datamapper.fhir.ngs;

import dev.pcvolkmer.mv64e.model.Converter;
import dev.pcvolkmer.onco.datamapper.fhir.DnpmToFhirTest;
import dev.pcvolkmer.onco.datamapper.fhir.builders.DizUniMrReferenceBuilder;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class GenomicStudyMapperTest extends DnpmToFhirTest {

  @ParameterizedTest
  @ValueSource(strings = {"mv64e-mtb-fake-patient.json"})
  void shouldMapDiagnostischeImplikation(String filename) throws IOException {
    var inputStream =
        Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream(filename));

    var mtb = Converter.fromJsonString(new String(inputStream.readAllBytes()));

    var mapper =
        new GenomicStudyMapper(
            new GenomicStudyAnalysisMapper(new DizUniMrReferenceBuilder(), List.of()),
            new DizUniMrReferenceBuilder(),
            List.of());

    var fhir = mapper.map(mtb);

    verify(fhir, filename);
  }
}
