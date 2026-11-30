package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.ticketsandpasses.data.EntitlementsDataEvent;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.p;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public interface EntitlementsManager {
    void clearRequests();

    EntitlementsDataEvent fetchEntitlementsSynchronously(String str, p pVar, DisneyThemePark disneyThemePark);
}
