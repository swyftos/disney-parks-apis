package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.aligator.IntentNavigationEntry;

/* JADX INFO: loaded from: classes28.dex */
public interface TicketsAndPassesNavigationEntriesProvider {
    IntentNavigationEntry getAPSalesNavigationEntry();

    IntentNavigationEntry getBuyAnnualPassesNavigationEntry();

    IntentNavigationEntry getBuyTicketsAndPassesNavigationEntry();

    IntentNavigationEntry getLinkTicketsAndPassesNavigationEntry();

    IntentNavigationEntry getSpecialEventsNavigationEntry(String str);

    IntentNavigationEntry getTicketSalesNavigationEntry();

    IntentNavigationEntry getTicketSalesNavigationEntry(String str, String str2);

    IntentNavigationEntry getTicketsAndPassesNavigationEntry();
}
