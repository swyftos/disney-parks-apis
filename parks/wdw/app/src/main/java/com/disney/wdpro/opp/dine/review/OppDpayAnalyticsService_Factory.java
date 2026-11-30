package com.disney.wdpro.opp.dine.review;

import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes15.dex */
public final class OppDpayAnalyticsService_Factory implements jm0.e<OppDpayAnalyticsService> {
    private final jm0.j<StickyEventBus> busProvider;

    private OppDpayAnalyticsService_Factory(jm0.j<StickyEventBus> jVar) {
        this.busProvider = jVar;
    }

    public static OppDpayAnalyticsService_Factory create(jm0.j<StickyEventBus> jVar) {
        return new OppDpayAnalyticsService_Factory(jVar);
    }

    public static OppDpayAnalyticsService newInstance() {
        return new OppDpayAnalyticsService();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppDpayAnalyticsService m371get() {
        OppDpayAnalyticsService oppDpayAnalyticsServiceNewInstance = newInstance();
        OppDpayAnalyticsService_MembersInjector.injectBus(oppDpayAnalyticsServiceNewInstance, (StickyEventBus) this.busProvider.get());
        return oppDpayAnalyticsServiceNewInstance;
    }
}
