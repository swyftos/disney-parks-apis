package com.disney.wdpro.my_plans_ui.ui.view;

import com.disney.wdpro.analytics.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class LinkHotelCTA_Factory implements tk0.e<LinkHotelCTA> {
    private final j<k> analyticsHelperProvider;
    private final j<LinkHotelCTA.LinkHotelCTANavigationEntry> linkHotelCTANavigationEntryProvider;

    private LinkHotelCTA_Factory(j<LinkHotelCTA.LinkHotelCTANavigationEntry> jVar, j<k> jVar2) {
        this.linkHotelCTANavigationEntryProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static LinkHotelCTA_Factory create(j<LinkHotelCTA.LinkHotelCTANavigationEntry> jVar, j<k> jVar2) {
        return new LinkHotelCTA_Factory(jVar, jVar2);
    }

    public static LinkHotelCTA newInstance(LinkHotelCTA.LinkHotelCTANavigationEntry linkHotelCTANavigationEntry, k kVar) {
        return new LinkHotelCTA(linkHotelCTANavigationEntry, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkHotelCTA m280get() {
        return newInstance((LinkHotelCTA.LinkHotelCTANavigationEntry) this.linkHotelCTANavigationEntryProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
