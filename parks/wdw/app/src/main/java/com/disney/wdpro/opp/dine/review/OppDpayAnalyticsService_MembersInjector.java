package com.disney.wdpro.opp.dine.review;

import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes15.dex */
public final class OppDpayAnalyticsService_MembersInjector implements im0.b<OppDpayAnalyticsService> {
    private final jm0.j<StickyEventBus> busProvider;

    private OppDpayAnalyticsService_MembersInjector(jm0.j<StickyEventBus> jVar) {
        this.busProvider = jVar;
    }

    public static im0.b<OppDpayAnalyticsService> create(jm0.j<StickyEventBus> jVar) {
        return new OppDpayAnalyticsService_MembersInjector(jVar);
    }

    public static void injectBus(OppDpayAnalyticsService oppDpayAnalyticsService, StickyEventBus stickyEventBus) {
        oppDpayAnalyticsService.bus = stickyEventBus;
    }

    public void injectMembers(OppDpayAnalyticsService oppDpayAnalyticsService) {
        injectBus(oppDpayAnalyticsService, (StickyEventBus) this.busProvider.get());
    }
}
