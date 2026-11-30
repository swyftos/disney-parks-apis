package com.disney.wdpro.ticketsandpasses.data.entitlements.features;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public interface BlockoutCalendar {

    public enum FetchType {
        SCHEDULE_DAO,
        SERVICE
    }

    String getCalendarId();

    FetchType getFetchType();
}
