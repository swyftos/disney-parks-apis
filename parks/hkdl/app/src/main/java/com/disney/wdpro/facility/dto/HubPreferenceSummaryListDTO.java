package com.disney.wdpro.facility.dto;

import com.google.common.base.m;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class HubPreferenceSummaryListDTO {
    private boolean preferenceBooleanValue;
    private m<String> preferenceId = m.a();
    private m<String> preferenceTypeId = m.a();
    private m<String> preferenceDisplayName = m.a();
    private m<String> updateTime = m.a();

    public boolean getPreferenceBooleanValue() {
        return this.preferenceBooleanValue;
    }

    public String getPreferenceDisplayName() {
        return (String) this.preferenceDisplayName.g();
    }

    public String getPreferenceId() {
        return (String) this.preferenceId.g();
    }

    public String getPreferenceTypeId() {
        return (String) this.preferenceTypeId.g();
    }

    public String getUpdateTime() {
        return (String) this.updateTime.g();
    }
}
