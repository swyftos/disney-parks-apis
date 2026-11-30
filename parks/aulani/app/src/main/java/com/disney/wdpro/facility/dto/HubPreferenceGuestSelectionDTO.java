package com.disney.wdpro.facility.dto;

import com.google.common.base.Optional;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class HubPreferenceGuestSelectionDTO {
    private String id;
    private List<HubPreferenceSummaryListDTO> preferenceSummaryList;
    private Optional<String> preferenceIds = Optional.absent();
    private Optional<String> preferenceSampleIds = Optional.absent();
    private Optional<String> preferenceOptionIds = Optional.absent();
    private Optional<String> preferenceOptionSampleIds = Optional.absent();

    public String getId() {
        return this.id;
    }

    public String getPreferenceIds() {
        return (String) this.preferenceIds.orNull();
    }

    public String getPreferenceSampleIds() {
        return (String) this.preferenceSampleIds.orNull();
    }

    public String getPreferenceOptionIds() {
        return (String) this.preferenceOptionIds.orNull();
    }

    public String getPreferenceOptionSampleIds() {
        return (String) this.preferenceOptionSampleIds.orNull();
    }

    public List<HubPreferenceSummaryListDTO> getPreferenceSummaryList() {
        return this.preferenceSummaryList;
    }
}
