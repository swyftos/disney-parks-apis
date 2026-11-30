package com.disney.wdpro.commons;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface CommonsEnvironment {
    String getServiceBaseUrl();

    default String getWebBaseUrl() {
        return null;
    }

    default String getReachabilityUrl() {
        return getServiceBaseUrl();
    }
}
