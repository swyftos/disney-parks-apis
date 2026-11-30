package com.disney.wdpro.facility.dto;

import com.google.common.base.m;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class HubPreferenceGuestSelectionDTO {
    private String id;
    private List<HubPreferenceSummaryListDTO> preferenceSummaryList;
    private m<String> preferenceIds = m.a();
    private m<String> preferenceSampleIds = m.a();
    private m<String> preferenceOptionIds = m.a();
    private m<String> preferenceOptionSampleIds = m.a();

    public String getId() {
        return this.id;
    }

    public String getPreferenceIds() {
        return (String) this.preferenceIds.g();
    }

    public String getPreferenceOptionIds() {
        return (String) this.preferenceOptionIds.g();
    }

    public String getPreferenceOptionSampleIds() {
        return (String) this.preferenceOptionSampleIds.g();
    }

    public String getPreferenceSampleIds() {
        return (String) this.preferenceSampleIds.g();
    }

    public List<HubPreferenceSummaryListDTO> getPreferenceSummaryList() {
        return this.preferenceSummaryList;
    }
}
