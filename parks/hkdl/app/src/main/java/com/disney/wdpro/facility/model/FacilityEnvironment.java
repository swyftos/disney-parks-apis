package com.disney.wdpro.facility.model;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface FacilityEnvironment {
    default String getDiscoverySearchServiceUrl() {
        return "";
    }

    default String getMenuUrl() {
        return "";
    }

    default String getPreferenceUrl() {
        return "";
    }

    String getSearchServiceUrl();

    String getServiceBaseUrl();

    String getSite();
}
