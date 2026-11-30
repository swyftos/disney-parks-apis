package com.disney.wdpro.ticketsandpasses.ui.listeners;

import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public interface TicketsAndPassesDelegateCallbackListener {
    boolean isOfflineCopy();

    void onAPUpgradeListener(String str);

    void onAdmissionCalendarClicked(String str);

    void onCancelDeleteClickedListener(Entitlement entitlement);

    void onDeleteClickedListener(Entitlement entitlement);

    void onDeleteConfirmationListener(Entitlement entitlement);

    void onMEPAccessCalendarClicked();

    void onMagicMobileClicked();

    void onMagicMobileClicked(String str);

    void onMakeParkReservationClicked(String str);

    void onPassRenewalListener(String str);

    void onReserveDaysClicked(String str);

    void onTicketCommerceListener(String str, String str2);

    void onTicketsAndPassesTransferClick(Entitlement entitlement);

    void onUpgradePassClicked();

    void onViewOrCancelReservationClicked(String str, String str2);
}
