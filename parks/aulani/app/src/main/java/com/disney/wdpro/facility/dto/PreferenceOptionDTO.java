package com.disney.wdpro.facility.dto;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class PreferenceOptionDTO {
    private String displayName;
    private String id;
    private boolean isPreferenceOptionActive;
    private String preferenceOptionTypeId;
    private String sampleId;
    private String value;

    public String getId() {
        return this.id;
    }

    public String getSampleId() {
        return this.sampleId;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getPreferenceOptionTypeId() {
        return this.preferenceOptionTypeId;
    }

    public String getValue() {
        return this.value;
    }

    public boolean isPreferenceOptionActive() {
        return this.isPreferenceOptionActive;
    }
}
