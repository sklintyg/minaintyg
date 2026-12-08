/*
 * Copyright (C) 2026 Inera AB (http://www.inera.se)
 *
 * This file is part of sklintyg (https://github.com/sklintyg).
 *
 * sklintyg is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * sklintyg is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package se.inera.intyg.minaintyg.integration.webcert.converter.data.value;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static se.inera.intyg.minaintyg.integration.webcert.converter.data.value.ValueConverter.NOT_PROVIDED_VALUE;

import org.junit.jupiter.api.Test;
import se.inera.intyg.minaintyg.integration.api.certificate.model.value.CertificateQuestionValueText;
import se.inera.intyg.minaintyg.integration.webcert.client.dto.CertificateDataElement;
import se.inera.intyg.minaintyg.integration.webcert.client.dto.config.CertificateDataConfig;
import se.inera.intyg.minaintyg.integration.webcert.client.dto.config.CertificateDataConfigDouble;
import se.inera.intyg.minaintyg.integration.webcert.client.dto.config.CertificateDataConfigInteger;
import se.inera.intyg.minaintyg.integration.webcert.client.dto.value.CertificateDataValueDouble;
import se.inera.intyg.minaintyg.integration.webcert.client.dto.value.CertificateDataValueText;
import se.inera.intyg.minaintyg.integration.webcert.client.dto.value.CertificateDataValueType;

class DoubleValueConverterTest {

  private final ValueConverter doubleValueConverter = new DoubleValueConverter();

  @Test
  void shallReturnDoubleValueType() {
    assertEquals(CertificateDataValueType.DOUBLE, doubleValueConverter.getType());
  }

  @Test
  void shallReturnNotProvidedValueIfNull() {
    final var element =
        CertificateDataElement.builder()
            .value(CertificateDataValueDouble.builder().build())
            .build();

    final var actualValue = doubleValueConverter.convert(element);
    assertEquals(NOT_PROVIDED_VALUE, actualValue);
  }

  @Test
  void shallReturnTextValueWithDoubleIfDoubleExists() {
    final var expectedValue = CertificateQuestionValueText.builder().value("1,0").build();

    final var element =
        CertificateDataElement.builder()
            .value(
                CertificateDataValueDouble.builder()
                    .value(Double.valueOf(expectedValue.getValue().replace(",", ".")))
                    .build())
            .build();

    final var actualValue = doubleValueConverter.convert(element);
    assertEquals(expectedValue, actualValue);
  }

  @Test
  void shallThrowIllegalArgumentIfWrongType() {
    final var element =
        CertificateDataElement.builder().value(CertificateDataValueText.builder().build()).build();

    assertThrows(IllegalArgumentException.class, () -> doubleValueConverter.convert(element));
  }

  @Test
  void shallAppendUnitWithSpaceIfDoubleConfigHasUnit() {
    final var element = element(doubleConfigWithUnit("timmar"), 2.5);

    final var actualValue = doubleValueConverter.convert(element);
    assertEquals(text("2,5 timmar"), actualValue);
  }

  @Test
  void shallKeepTrailingZeroBeforeUnit() {
    final var element = element(doubleConfigWithUnit("timmar"), 12.0);

    final var actualValue = doubleValueConverter.convert(element);
    assertEquals(text("12,0 timmar"), actualValue);
  }

  @Test
  void shallReturnNumberAloneIfDoubleConfigHasNoUnit() {
    final var element = element(doubleConfigWithUnit(null), 2.5);

    final var actualValue = doubleValueConverter.convert(element);
    assertEquals(text("2,5"), actualValue);
  }

  @Test
  void shallReturnNumberAloneIfDoubleConfigHasEmptyUnit() {
    final var element = element(doubleConfigWithUnit(""), 2.5);

    final var actualValue = doubleValueConverter.convert(element);
    assertEquals(text("2,5"), actualValue);
  }

  @Test
  void shallReturnNumberAloneIfDoubleConfigHasBlankUnit() {
    final var element = element(doubleConfigWithUnit(" "), 2.5);

    final var actualValue = doubleValueConverter.convert(element);
    assertEquals(text("2,5"), actualValue);
  }

  @Test
  void shallReturnNumberAloneIfConfigIsNotDoubleConfig() {
    final var element =
        element(CertificateDataConfigInteger.builder().unitOfMeasurement("st").build(), 2.5);

    final var actualValue = doubleValueConverter.convert(element);
    assertEquals(text("2,5"), actualValue);
  }

  @Test
  void shallReturnNotProvidedValueIfNullEvenIfDoubleConfigHasUnit() {
    final var element = element(doubleConfigWithUnit("timmar"), null);

    final var actualValue = doubleValueConverter.convert(element);
    assertEquals(NOT_PROVIDED_VALUE, actualValue);
  }

  @Test
  void shallKeepExponentNotationFromToStringForTenMillionAsKnownLimit() {
    final var element = element(null, 1.0E7);

    final var actualValue = doubleValueConverter.convert(element);
    assertEquals(text("1,0E7"), actualValue);
  }

  private static CertificateDataConfigDouble doubleConfigWithUnit(String unitOfMeasurement) {
    return CertificateDataConfigDouble.builder().unitOfMeasurement(unitOfMeasurement).build();
  }

  private static CertificateDataElement element(CertificateDataConfig config, Double value) {
    return CertificateDataElement.builder()
        .config(config)
        .value(CertificateDataValueDouble.builder().value(value).build())
        .build();
  }

  private static CertificateQuestionValueText text(String value) {
    return CertificateQuestionValueText.builder().value(value).build();
  }
}
