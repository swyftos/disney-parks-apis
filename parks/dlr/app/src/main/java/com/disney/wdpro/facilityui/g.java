package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class g implements tk0.e<com.disney.wdpro.facilityui.manager.g> {
    private final tk0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final d module;
    private final tk0.j<yn.c0> schedulesRepositoryProvider;

    private g(d dVar, tk0.j<yn.c0> jVar, tk0.j<kotlinx.coroutines.l0> jVar2) {
        this.module = dVar;
        this.schedulesRepositoryProvider = jVar;
        this.ioDispatcherProvider = jVar2;
    }

    public static g a(d dVar, tk0.j<yn.c0> jVar, tk0.j<kotlinx.coroutines.l0> jVar2) {
        return new g(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.manager.g c(d dVar, yn.c0 c0Var, kotlinx.coroutines.l0 l0Var) {
        return (com.disney.wdpro.facilityui.manager.g) tk0.i.e(dVar.d(c0Var, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.manager.g get() {
        return c(this.module, (yn.c0) this.schedulesRepositoryProvider.get(), (kotlinx.coroutines.l0) this.ioDispatcherProvider.get());
    }
}
