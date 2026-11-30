package com.disney.wdpro.park.model;

/* JADX INFO: loaded from: classes22.dex */
public interface LegalEntry {
    default String getAnalyticsAction() {
        return null;
    }

    int getTitleResourceId();

    int getUrlResourceId();
}
