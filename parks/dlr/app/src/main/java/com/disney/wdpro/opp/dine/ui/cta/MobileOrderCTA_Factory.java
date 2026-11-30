package com.disney.wdpro.opp.dine.ui.cta;

import com.disney.wdpro.opp.dine.common.OppAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class MobileOrderCTA_Factory implements e<MobileOrderCTA> {
    private final j<MobileOrderCTA.MobileOrderNavigationEntry> mobileOrderNavigationEntryProvider;
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;

    private MobileOrderCTA_Factory(j<MobileOrderCTA.MobileOrderNavigationEntry> jVar, j<OppAnalyticsHelper> jVar2) {
        this.mobileOrderNavigationEntryProvider = jVar;
        this.oppAnalyticsHelperProvider = jVar2;
    }

    public static MobileOrderCTA_Factory create(j<MobileOrderCTA.MobileOrderNavigationEntry> jVar, j<OppAnalyticsHelper> jVar2) {
        return new MobileOrderCTA_Factory(jVar, jVar2);
    }

    public static MobileOrderCTA newInstance(MobileOrderCTA.MobileOrderNavigationEntry mobileOrderNavigationEntry, OppAnalyticsHelper oppAnalyticsHelper) {
        return new MobileOrderCTA(mobileOrderNavigationEntry, oppAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCTA m39get() {
        return newInstance((MobileOrderCTA.MobileOrderNavigationEntry) this.mobileOrderNavigationEntryProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get());
    }
}
