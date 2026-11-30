package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public interface TicketsAndPassesViewDelegate {

    public enum DelegateType {
        CALENDAR,
        DELETE,
        PASS_REMINDER,
        PASS_RENEWAL,
        REASSIGN,
        TICKET_MODIFICATION,
        ENTITLEMENT_OPTION,
        UPGRADE,
        MAGIC_MOBILE_BANNER,
        TICKET_USAGE,
        RESERVATION,
        NO_BLOCK_OUT,
        RESERVATION_OPTION,
        RESERVE_DAYS,
        ADMISSION_CALENDAR,
        NO_RESERVATION,
        MAGIC_MOBILE,
        BLOCKED,
        UPGRADE_PASS,
        MAKE_PARK_RESERVATION,
        TICKET_MODIFICATION_BANNER,
        PARK_RESERVATION,
        ADMISSION,
        MEDIA_READINESS_MODULE
    }

    DelegateType getType();

    void update(Entitlement entitlement);
}
