package com.disney.wdpro.facilityui.manager;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 implements jm0.e<l0> {
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<oo.c0> nextBusRepositoryProvider;

    private m0(jm0.j<oo.c0> jVar, jm0.j<oo.m> jVar2) {
        this.nextBusRepositoryProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
    }

    public static m0 a(jm0.j<oo.c0> jVar, jm0.j<oo.m> jVar2) {
        return new m0(jVar, jVar2);
    }

    public static l0 c(oo.c0 c0Var, oo.m mVar) {
        return new l0(c0Var, mVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l0 get() {
        return c((oo.c0) this.nextBusRepositoryProvider.get(), (oo.m) this.facilityRepositoryProvider.get());
    }
}
