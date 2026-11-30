package com.disney.wdpro.opp.dine.review;

import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class OppDpayAnalyticsService_MembersInjector implements sk0.b<OppDpayAnalyticsService> {
    private final tk0.j<StickyEventBus> busProvider;

    private OppDpayAnalyticsService_MembersInjector(tk0.j<StickyEventBus> jVar) {
        this.busProvider = jVar;
    }

    public static sk0.b<OppDpayAnalyticsService> create(tk0.j<StickyEventBus> jVar) {
        return new OppDpayAnalyticsService_MembersInjector(jVar);
    }

    public static void injectBus(OppDpayAnalyticsService oppDpayAnalyticsService, StickyEventBus stickyEventBus) {
        oppDpayAnalyticsService.bus = stickyEventBus;
    }

    public void injectMembers(OppDpayAnalyticsService oppDpayAnalyticsService) {
        injectBus(oppDpayAnalyticsService, (StickyEventBus) this.busProvider.get());
    }
}
