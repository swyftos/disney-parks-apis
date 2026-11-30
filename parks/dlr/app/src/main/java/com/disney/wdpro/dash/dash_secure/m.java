package com.disney.wdpro.dash.dash_secure;

import com.squareup.otto.Bus;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class m implements tk0.e<l> {
    private final tk0.j<Bus> busProvider;
    private final tk0.j<l0> coroutineDispatcherProvider;
    private final tk0.j<f> dashSecureFactoryProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.session_sync.i> sessionSyncRegistrationProvider;

    private m(tk0.j<l0> jVar, tk0.j<f> jVar2, tk0.j<Bus> jVar3, tk0.j<com.disney.wdpro.dash.couchbase.session_sync.i> jVar4) {
        this.coroutineDispatcherProvider = jVar;
        this.dashSecureFactoryProvider = jVar2;
        this.busProvider = jVar3;
        this.sessionSyncRegistrationProvider = jVar4;
    }

    public static m a(tk0.j<l0> jVar, tk0.j<f> jVar2, tk0.j<Bus> jVar3, tk0.j<com.disney.wdpro.dash.couchbase.session_sync.i> jVar4) {
        return new m(jVar, jVar2, jVar3, jVar4);
    }

    public static l c(l0 l0Var, f fVar, Bus bus, sk0.a<com.disney.wdpro.dash.couchbase.session_sync.i> aVar) {
        return new l(l0Var, fVar, bus, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((l0) this.coroutineDispatcherProvider.get(), (f) this.dashSecureFactoryProvider.get(), (Bus) this.busProvider.get(), tk0.d.c(this.sessionSyncRegistrationProvider));
    }
}
