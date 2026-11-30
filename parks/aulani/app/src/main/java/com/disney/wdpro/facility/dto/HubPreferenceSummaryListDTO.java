package com.disney.wdpro.facility.dto;

import com.google.common.base.Optional;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class HubPreferenceSummaryListDTO {
    private boolean preferenceBooleanValue;
    private Optional<String> preferenceId = Optional.absent();
    private Optional<String> preferenceTypeId = Optional.absent();
    private Optional<String> preferenceDisplayName = Optional.absent();
    private Optional<String> updateTime = Optional.absent();

    public String getPreferenceId() {
        return (String) this.preferenceId.orNull();
    }

    public String getPreferenceTypeId() {
        return (String) this.preferenceTypeId.orNull();
    }

    public String getPreferenceDisplayName() {
        return (String) this.preferenceDisplayName.orNull();
    }

    public boolean getPreferenceBooleanValue() {
        return this.preferenceBooleanValue;
    }

    public String getUpdateTime() {
        return (String) this.updateTime.orNull();
    }
}
