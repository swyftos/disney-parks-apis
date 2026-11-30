package com.disney.wdpro.facilityui.viewmodels;

import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements jm0.e<n> {
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> facilityManagerProvider;
    private final jm0.j<gp.y> finderItemSorterProvider;

    private o(jm0.j<gp.y> jVar, jm0.j<StickyEventBus> jVar2, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar3) {
        this.finderItemSorterProvider = jVar;
        this.busProvider = jVar2;
        this.facilityManagerProvider = jVar3;
    }

    public static o a(jm0.j<gp.y> jVar, jm0.j<StickyEventBus> jVar2, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar3) {
        return new o(jVar, jVar2, jVar3);
    }

    public static n c(gp.y yVar, StickyEventBus stickyEventBus, com.disney.wdpro.facilityui.manager.p pVar) {
        return new n(yVar, stickyEventBus, pVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((gp.y) this.finderItemSorterProvider.get(), (StickyEventBus) this.busProvider.get(), (com.disney.wdpro.facilityui.manager.p) this.facilityManagerProvider.get());
    }
}
