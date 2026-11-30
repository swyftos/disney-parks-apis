package com.disney.wdpro.facilityui.datasources.fetchers;

import com.squareup.otto.Bus;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class m implements tk0.e<l> {
    private final tk0.j<Bus> busProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityManagerProvider;

    private m(tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<Bus> jVar2) {
        this.facilityManagerProvider = jVar;
        this.busProvider = jVar2;
    }

    public static m a(tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<Bus> jVar2) {
        return new m(jVar, jVar2);
    }

    public static l c(com.disney.wdpro.facilityui.manager.n nVar, Bus bus) {
        return new l(nVar, bus);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((com.disney.wdpro.facilityui.manager.n) this.facilityManagerProvider.get(), (Bus) this.busProvider.get());
    }
}
