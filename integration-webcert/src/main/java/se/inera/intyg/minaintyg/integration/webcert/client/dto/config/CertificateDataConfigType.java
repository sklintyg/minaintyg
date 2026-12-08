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

public enum CertificateDataConfigType {
  CATEGORY,
  UE_RADIO_BOOLEAN,
  UE_CHECKBOX_BOOLEAN,
  UE_CHECKBOX_MULTIPLE_DATE,
  UE_CHECKBOX_MULTIPLE_CODE,
  UE_RADIO_MULTIPLE_CODE,
  UE_RADIO_MULTIPLE_CODE_OPTIONAL_DROPDOWN,
  UE_DIAGNOSES,
  UE_CHECKBOX_DATE_RANGE_LIST,
  UE_TEXTAREA,
  UE_DROPDOWN,
  UE_ICF,
  UE_DATE,
  UE_UNCERTAIN_DATE,
  UE_MESSAGE,
  UE_TEXTFIELD,
  UE_TYPE_AHEAD,
  UE_HEADER,
  UE_CAUSE_OF_DEATH,
  UE_MEDICAL_INVESTIGATION,
  UE_VISUAL_ACUITY,
  UE_VIEW_TEXT,
  UE_VIEW_LIST,
  UE_VIEW_TABLE,
  UE_YEAR,
  UE_INTEGER,
  UE_DOUBLE,
  UE_DATE_RANGE,
  UE_CAUSE_OF_DEATH_LIST,
  UE_DIAGNOSES_WITH_TEXT
}
