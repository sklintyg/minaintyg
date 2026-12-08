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
package se.inera.intyg.minaintyg.integration.webcert.client.dto.config;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import se.inera.intyg.minaintyg.integration.api.certificate.model.value.CertificateQuestionValueText;
import se.inera.intyg.minaintyg.integration.webcert.client.dto.CertificateDataElement;
import se.inera.intyg.minaintyg.integration.webcert.converter.data.value.DoubleValueConverter;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.json.JsonMapper;

class CertificateDataConfigDoubleTest {

  private final JsonMapper jsonMapper =
      JsonMapper.builder().disable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES).build();

  @Test
  void shallDeserializeDoubleConfigWithAllFieldsFromWireJson() {
    final var json =
        """
        {
          "type": "UE_DOUBLE",
          "id": "1.1",
          "text": "Hur många timmar?",
          "label": "Antal timmar",
          "unitOfMeasurement": "timmar",
          "min": 0.1,
          "max": 12.0,
          "maxDecimals": 1
        }
        """;
    final var expected =
        CertificateDataConfigDouble.builder()
            .id("1.1")
            .text("Hur många timmar?")
            .label("Antal timmar")
            .unitOfMeasurement("timmar")
            .min(0.1)
            .max(12.0)
            .maxDecimals(1)
            .build();

    final var actual = jsonMapper.readValue(json, CertificateDataConfig.class);

    assertEquals(expected, actual);
  }

  @Test
  void shallDeserializeDoubleConfigWithoutUnitOfMeasurementAsNullUnit() {
    final var json =
        """
        {
          "type": "UE_DOUBLE",
          "id": "1.1",
          "text": "Hur många timmar?",
          "label": "Antal timmar",
          "min": 0.1,
          "max": 12.0,
          "maxDecimals": 1
        }
        """;
    final var expected =
        CertificateDataConfigDouble.builder()
            .id("1.1")
            .text("Hur många timmar?")
            .label("Antal timmar")
            .min(0.1)
            .max(12.0)
            .maxDecimals(1)
            .build();

    final var actual = jsonMapper.readValue(json, CertificateDataConfig.class);

    assertEquals(expected, actual);
  }

  @Test
  void shallConvertDoubleElementFromWireJsonToNumberWithConfiguredUnit() {
    final var json =
        """
        {
          "id": "1.1",
          "parent": "KAT_1",
          "index": 1,
          "config": {
            "type": "UE_DOUBLE",
            "id": "1.1",
            "text": "Hur många timmar?",
            "unitOfMeasurement": "timmar",
            "min": 0.1,
            "max": 12.0,
            "maxDecimals": 1
          },
          "value": {
            "type": "DOUBLE",
            "id": "1.1",
            "value": 2.5
          }
        }
        """;
    final var element = jsonMapper.readValue(json, CertificateDataElement.class);

    final var actual = new DoubleValueConverter().convert(element);

    assertEquals(CertificateQuestionValueText.builder().value("2,5 timmar").build(), actual);
  }
}
