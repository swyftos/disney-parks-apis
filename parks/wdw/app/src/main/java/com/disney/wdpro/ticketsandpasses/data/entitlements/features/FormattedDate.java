package com.disney.wdpro.ticketsandpasses.data.entitlements.features;

/* JADX INFO: loaded from: classes28.dex */
public interface FormattedDate {

    public enum DateType {
        START,
        END,
        ADMISSION
    }

    String getFormattedDate();
}
