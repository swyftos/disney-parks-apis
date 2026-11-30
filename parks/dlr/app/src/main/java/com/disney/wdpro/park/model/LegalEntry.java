package com.disney.wdpro.park.model;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public interface LegalEntry {
    default String getAnalyticsAction() {
        return null;
    }

    int getTitleResourceId();

    int getUrlResourceId();
}
