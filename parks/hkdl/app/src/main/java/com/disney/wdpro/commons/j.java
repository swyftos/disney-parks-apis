package com.disney.wdpro.commons;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface j {
    default String getReachabilityUrl() {
        return getServiceBaseUrl();
    }

    String getServiceBaseUrl();

    default String getWebBaseUrl() {
        return null;
    }
}
