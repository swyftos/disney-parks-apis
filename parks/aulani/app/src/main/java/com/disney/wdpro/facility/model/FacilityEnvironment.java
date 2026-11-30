package com.disney.wdpro.facility.model;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface FacilityEnvironment {
    String getSearchServiceUrl();

    String getServiceBaseUrl();

    String getSite();

    default String getPreferenceUrl() {
        return "";
    }

    default String getMenuUrl() {
        return "";
    }
}
