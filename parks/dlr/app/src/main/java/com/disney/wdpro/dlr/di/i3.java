package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class i3 implements tk0.e<com.disney.wdpro.park.v> {
    private final tk0.j<com.disney.wdpro.dlr.h> finderNavigationEntriesProvider;
    private final a1 module;

    private i3(a1 a1Var, tk0.j<com.disney.wdpro.dlr.h> jVar) {
        this.module = a1Var;
        this.finderNavigationEntriesProvider = jVar;
    }

    public static i3 a(a1 a1Var, tk0.j<com.disney.wdpro.dlr.h> jVar) {
        return new i3(a1Var, jVar);
    }

    public static com.disney.wdpro.park.v c(a1 a1Var, com.disney.wdpro.dlr.h hVar) {
        return (com.disney.wdpro.park.v) tk0.i.e(a1Var.j0(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.v get() {
        return c(this.module, (com.disney.wdpro.dlr.h) this.finderNavigationEntriesProvider.get());
    }
}
