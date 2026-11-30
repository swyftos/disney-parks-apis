package com.disney.wdpro.facility.model;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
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
