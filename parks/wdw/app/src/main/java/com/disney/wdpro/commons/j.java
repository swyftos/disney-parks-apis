package com.disney.wdpro.commons;

/* JADX INFO: loaded from: classes35.dex */
public interface j {
    default String a() {
        return getServiceBaseUrl();
    }

    String getServiceBaseUrl();

    default String getWebBaseUrl() {
        return null;
    }
}
