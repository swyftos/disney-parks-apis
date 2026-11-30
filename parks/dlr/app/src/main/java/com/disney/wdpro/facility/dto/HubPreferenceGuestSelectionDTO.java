package com.disney.wdpro.facility.dto;

import com.google.common.base.p;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class HubPreferenceGuestSelectionDTO {
    private String id;
    private List<HubPreferenceSummaryListDTO> preferenceSummaryList;
    private p<String> preferenceIds = p.a();
    private p<String> preferenceSampleIds = p.a();
    private p<String> preferenceOptionIds = p.a();
    private p<String> preferenceOptionSampleIds = p.a();

    public String getId() {
        return this.id;
    }

    public String getPreferenceIds() {
        return (String) this.preferenceIds.h();
    }

    public String getPreferenceOptionIds() {
        return (String) this.preferenceOptionIds.h();
    }

    public String getPreferenceOptionSampleIds() {
        return (String) this.preferenceOptionSampleIds.h();
    }

    public String getPreferenceSampleIds() {
        return (String) this.preferenceSampleIds.h();
    }

    public List<HubPreferenceSummaryListDTO> getPreferenceSummaryList() {
        return this.preferenceSummaryList;
    }
}
