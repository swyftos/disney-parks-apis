package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public final class BlockoutCalendarPresenter_Factory implements jm0.e<BlockoutCalendarPresenter> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Bus> busProvider;

    private BlockoutCalendarPresenter_Factory(jm0.j<Bus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static BlockoutCalendarPresenter_Factory create(jm0.j<Bus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new BlockoutCalendarPresenter_Factory(jVar, jVar2);
    }

    public static BlockoutCalendarPresenter newInstance(Bus bus, com.disney.wdpro.analytics.k kVar) {
        return new BlockoutCalendarPresenter(bus, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BlockoutCalendarPresenter m63get() {
        return newInstance((Bus) this.busProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
