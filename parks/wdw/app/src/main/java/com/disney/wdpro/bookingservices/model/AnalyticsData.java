package com.disney.wdpro.bookingservices.model;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public interface AnalyticsData {
    Map<String, String> getAnalyticsExtras();

    String getPartyMakeup();

    int getPartySize();

    String getProductString();

    int getTicketDays();

    List<String> getTicketOrderItemAffiliations();
}
