package com.disney.wdpro.ticketsandpasses.data.entitlements.features;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public interface FormattedDate {

    public enum DateType {
        START,
        END,
        ADMISSION
    }

    String getFormattedDate();
}
