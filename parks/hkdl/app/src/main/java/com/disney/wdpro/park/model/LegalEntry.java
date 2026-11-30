package com.disney.wdpro.park.model;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public interface LegalEntry {
    default String getAnalyticsAction() {
        return null;
    }

    int getTitleResourceId();

    int getUrlResourceId();
}
