package com.disney.wdpro.facilityui.viewmodels;

import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class o implements tk0.e<n> {
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityManagerProvider;
    private final tk0.j<ro.y> finderItemSorterProvider;

    private o(tk0.j<ro.y> jVar, tk0.j<StickyEventBus> jVar2, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar3) {
        this.finderItemSorterProvider = jVar;
        this.busProvider = jVar2;
        this.facilityManagerProvider = jVar3;
    }

    public static o a(tk0.j<ro.y> jVar, tk0.j<StickyEventBus> jVar2, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar3) {
        return new o(jVar, jVar2, jVar3);
    }

    public static n c(ro.y yVar, StickyEventBus stickyEventBus, com.disney.wdpro.facilityui.manager.n nVar) {
        return new n(yVar, stickyEventBus, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((ro.y) this.finderItemSorterProvider.get(), (StickyEventBus) this.busProvider.get(), (com.disney.wdpro.facilityui.manager.n) this.facilityManagerProvider.get());
    }
}
