package com.disney.wdpro.facilityui.datasources.fetchers;

import com.disney.wdpro.facilityui.manager.p;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<l> {
    private final jm0.j<Bus> busProvider;
    private final jm0.j<p> facilityManagerProvider;

    private m(jm0.j<p> jVar, jm0.j<Bus> jVar2) {
        this.facilityManagerProvider = jVar;
        this.busProvider = jVar2;
    }

    public static m a(jm0.j<p> jVar, jm0.j<Bus> jVar2) {
        return new m(jVar, jVar2);
    }

    public static l c(p pVar, Bus bus) {
        return new l(pVar, bus);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((p) this.facilityManagerProvider.get(), (Bus) this.busProvider.get());
    }
}
