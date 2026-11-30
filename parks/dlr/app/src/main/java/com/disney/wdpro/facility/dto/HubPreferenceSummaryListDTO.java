package com.disney.wdpro.facility.dto;

import com.google.common.base.p;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class HubPreferenceSummaryListDTO {
    private boolean preferenceBooleanValue;
    private p<String> preferenceId = p.a();
    private p<String> preferenceTypeId = p.a();
    private p<String> preferenceDisplayName = p.a();
    private p<String> updateTime = p.a();

    public boolean getPreferenceBooleanValue() {
        return this.preferenceBooleanValue;
    }

    public String getPreferenceDisplayName() {
        return (String) this.preferenceDisplayName.h();
    }

    public String getPreferenceId() {
        return (String) this.preferenceId.h();
    }

    public String getPreferenceTypeId() {
        return (String) this.preferenceTypeId.h();
    }

    public String getUpdateTime() {
        return (String) this.updateTime.h();
    }
}
