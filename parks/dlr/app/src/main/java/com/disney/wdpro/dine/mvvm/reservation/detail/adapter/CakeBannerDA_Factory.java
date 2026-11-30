package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CakeBannerDA_Factory implements tk0.e<CakeBannerDA> {
    private final j<CakeBannerDA.ActionsListener> actionsListenerProvider;
    private final j<CakeBannerDA.AnalyticsListener> analyticsListenerProvider;

    private CakeBannerDA_Factory(j<CakeBannerDA.ActionsListener> jVar, j<CakeBannerDA.AnalyticsListener> jVar2) {
        this.actionsListenerProvider = jVar;
        this.analyticsListenerProvider = jVar2;
    }

    public static CakeBannerDA_Factory create(j<CakeBannerDA.ActionsListener> jVar, j<CakeBannerDA.AnalyticsListener> jVar2) {
        return new CakeBannerDA_Factory(jVar, jVar2);
    }

    public static CakeBannerDA newInstance(CakeBannerDA.ActionsListener actionsListener, CakeBannerDA.AnalyticsListener analyticsListener) {
        return new CakeBannerDA(actionsListener, analyticsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CakeBannerDA m376get() {
        return newInstance((CakeBannerDA.ActionsListener) this.actionsListenerProvider.get(), (CakeBannerDA.AnalyticsListener) this.analyticsListenerProvider.get());
    }
}
