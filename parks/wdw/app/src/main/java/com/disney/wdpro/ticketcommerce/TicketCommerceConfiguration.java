package com.disney.wdpro.ticketcommerce;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import java.util.Calendar;

/* JADX INFO: loaded from: classes28.dex */
public interface TicketCommerceConfiguration {
    IntentNavigationEntry getAPUpgradeNavigationEntry(ListOfEntitlementsResponse listOfEntitlementsResponse, String str, Fragment fragment);

    String getButtonTextForMobileWebUrl();

    NavigationEntry getFastPassNavigationEntry();

    DisneyThemePark getThemePark();

    NavigationEntry getTicketAndPassesNavigationEntry();

    String getTicketCommerceHelpDeskPhoneNumber();

    String getTicketCommerceMobileWebTicketsURL();

    Calendar getTicketSalesSellableDate();

    boolean isNewRelicAnalyticsTrackerEnabled();

    boolean isScreenRecordingEnabled();

    boolean useEnv2();
}
