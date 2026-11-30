package com.disney.wdpro.dash.dash_secure;

import com.squareup.otto.Bus;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j implements dl0.e<i> {
    private final dl0.j<Bus> busProvider;
    private final dl0.j<l0> coroutineDispatcherProvider;
    private final dl0.j<c> dashSecureFactoryProvider;
    private final dl0.j<fp.i> sessionSyncRegistrationProvider;

    private j(dl0.j<l0> jVar, dl0.j<c> jVar2, dl0.j<Bus> jVar3, dl0.j<fp.i> jVar4) {
        this.coroutineDispatcherProvider = jVar;
        this.dashSecureFactoryProvider = jVar2;
        this.busProvider = jVar3;
        this.sessionSyncRegistrationProvider = jVar4;
    }

    public static j a(dl0.j<l0> jVar, dl0.j<c> jVar2, dl0.j<Bus> jVar3, dl0.j<fp.i> jVar4) {
        return new j(jVar, jVar2, jVar3, jVar4);
    }

    public static i c(l0 l0Var, c cVar, Bus bus, bl0.a<fp.i> aVar) {
        return new i(l0Var, cVar, bus, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((l0) this.coroutineDispatcherProvider.get(), (c) this.dashSecureFactoryProvider.get(), (Bus) this.busProvider.get(), dl0.d.b(this.sessionSyncRegistrationProvider));
    }
}
