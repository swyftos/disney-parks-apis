package com.disney.wdpro.commons;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface CommonsEnvironment {
    String getServiceBaseUrl();

    default String getWebBaseUrl() {
        return null;
    }

    default String getReachabilityUrl() {
        return getServiceBaseUrl();
    }
}
