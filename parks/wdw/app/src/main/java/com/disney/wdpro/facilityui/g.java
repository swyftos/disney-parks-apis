package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<com.disney.wdpro.facilityui.manager.i> {
    private final jm0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final d module;
    private final jm0.j<oo.e0> schedulesRepositoryProvider;

    private g(d dVar, jm0.j<oo.e0> jVar, jm0.j<kotlinx.coroutines.l0> jVar2) {
        this.module = dVar;
        this.schedulesRepositoryProvider = jVar;
        this.ioDispatcherProvider = jVar2;
    }

    public static g a(d dVar, jm0.j<oo.e0> jVar, jm0.j<kotlinx.coroutines.l0> jVar2) {
        return new g(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.manager.i c(d dVar, oo.e0 e0Var, kotlinx.coroutines.l0 l0Var) {
        return (com.disney.wdpro.facilityui.manager.i) jm0.i.e(dVar.d(e0Var, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.manager.i get() {
        return c(this.module, (oo.e0) this.schedulesRepositoryProvider.get(), (kotlinx.coroutines.l0) this.ioDispatcherProvider.get());
    }
}
