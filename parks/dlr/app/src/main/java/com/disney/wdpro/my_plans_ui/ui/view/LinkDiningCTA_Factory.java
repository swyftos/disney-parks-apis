package com.disney.wdpro.my_plans_ui.ui.view;

import com.disney.wdpro.analytics.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class LinkDiningCTA_Factory implements tk0.e<LinkDiningCTA> {
    private final j<k> analyticsHelperProvider;
    private final j<LinkDiningCTA.LinkDiningCTANavigationEntry> linkDiningCTANavigationEntryProvider;

    private LinkDiningCTA_Factory(j<LinkDiningCTA.LinkDiningCTANavigationEntry> jVar, j<k> jVar2) {
        this.linkDiningCTANavigationEntryProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static LinkDiningCTA_Factory create(j<LinkDiningCTA.LinkDiningCTANavigationEntry> jVar, j<k> jVar2) {
        return new LinkDiningCTA_Factory(jVar, jVar2);
    }

    public static LinkDiningCTA newInstance(LinkDiningCTA.LinkDiningCTANavigationEntry linkDiningCTANavigationEntry, k kVar) {
        return new LinkDiningCTA(linkDiningCTANavigationEntry, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkDiningCTA m279get() {
        return newInstance((LinkDiningCTA.LinkDiningCTANavigationEntry) this.linkDiningCTANavigationEntryProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
