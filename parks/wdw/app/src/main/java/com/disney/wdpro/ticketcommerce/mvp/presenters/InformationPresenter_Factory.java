package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public final class InformationPresenter_Factory implements jm0.e<InformationPresenter> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Bus> busProvider;

    private InformationPresenter_Factory(jm0.j<Bus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static InformationPresenter_Factory create(jm0.j<Bus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new InformationPresenter_Factory(jVar, jVar2);
    }

    public static InformationPresenter newInstance(Bus bus, com.disney.wdpro.analytics.k kVar) {
        return new InformationPresenter(bus, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InformationPresenter m69get() {
        return newInstance((Bus) this.busProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
