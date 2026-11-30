package com.disney.wdpro.dlr.di;

import com.disney.wdpro.magicble.manager.MbleManager;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class c2 implements tk0.e<com.disney.wdpro.park.util.m> {
    private final tk0.j<MbleManager> mbleManagerProvider;
    private final a1 module;

    private c2(a1 a1Var, tk0.j<MbleManager> jVar) {
        this.module = a1Var;
        this.mbleManagerProvider = jVar;
    }

    public static c2 a(a1 a1Var, tk0.j<MbleManager> jVar) {
        return new c2(a1Var, jVar);
    }

    public static com.disney.wdpro.park.util.m c(a1 a1Var, MbleManager mbleManager) {
        return (com.disney.wdpro.park.util.m) tk0.i.e(a1Var.D(mbleManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.util.m get() {
        return c(this.module, (MbleManager) this.mbleManagerProvider.get());
    }
}
