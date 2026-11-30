package com.disney.wdpro.dash.dash_secure;

import com.squareup.otto.Bus;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes35.dex */
public final class m implements jm0.e<l> {
    private final jm0.j<Bus> busProvider;
    private final jm0.j<l0> coroutineDispatcherProvider;
    private final jm0.j<f> dashSecureFactoryProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.session_sync.i> sessionSyncRegistrationProvider;

    private m(jm0.j<l0> jVar, jm0.j<f> jVar2, jm0.j<Bus> jVar3, jm0.j<com.disney.wdpro.dash.couchbase.session_sync.i> jVar4) {
        this.coroutineDispatcherProvider = jVar;
        this.dashSecureFactoryProvider = jVar2;
        this.busProvider = jVar3;
        this.sessionSyncRegistrationProvider = jVar4;
    }

    public static m a(jm0.j<l0> jVar, jm0.j<f> jVar2, jm0.j<Bus> jVar3, jm0.j<com.disney.wdpro.dash.couchbase.session_sync.i> jVar4) {
        return new m(jVar, jVar2, jVar3, jVar4);
    }

    public static l c(l0 l0Var, f fVar, Bus bus, im0.a<com.disney.wdpro.dash.couchbase.session_sync.i> aVar) {
        return new l(l0Var, fVar, bus, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((l0) this.coroutineDispatcherProvider.get(), (f) this.dashSecureFactoryProvider.get(), (Bus) this.busProvider.get(), jm0.d.c(this.sessionSyncRegistrationProvider));
    }
}
