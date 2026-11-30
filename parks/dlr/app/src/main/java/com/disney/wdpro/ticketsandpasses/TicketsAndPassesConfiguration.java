package com.disney.wdpro.ticketsandpasses;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public interface TicketsAndPassesConfiguration {
    IntentNavigationEntry getAPRenewalNavigationEntry(ListOfEntitlementsResponse listOfEntitlementsResponse);

    IntentNavigationEntry getAPSalesNavigationEntry();

    IntentNavigationEntry getAPUpgradeNavigationEntry(ListOfEntitlementsResponse listOfEntitlementsResponse, String str, Fragment fragment);

    IntentNavigationEntry getAdmissionsOverviewNavigationEntry();

    IntentNavigationEntry getLinkingNavigationEntry();

    DisneyThemePark getThemePark();

    IntentNavigationEntry getTicketModificationNavigationEntry(ListOfEntitlementsResponse listOfEntitlementsResponse, String str);

    IntentNavigationEntry getTicketSalesNavigationEntry();

    IntentNavigationEntry getTicketSalesNavigationEntry(String str, String str2);

    Calendar getTicketSalesSellableDate();

    boolean isLinkPassesAvailable();

    boolean useEnv2();

    boolean useMockServices();
}
