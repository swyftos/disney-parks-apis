package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class v1 implements tk0.e<com.disney.wdpro.facilityui.fragments.y0> {
    private final tk0.j<DLRConfig> configProvider;
    private final a1 module;

    private v1(a1 a1Var, tk0.j<DLRConfig> jVar) {
        this.module = a1Var;
        this.configProvider = jVar;
    }

    public static v1 a(a1 a1Var, tk0.j<DLRConfig> jVar) {
        return new v1(a1Var, jVar);
    }

    public static com.disney.wdpro.facilityui.fragments.y0 c(a1 a1Var, DLRConfig dLRConfig) {
        return (com.disney.wdpro.facilityui.fragments.y0) tk0.i.e(a1Var.w(dLRConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.y0 get() {
        return c(this.module, (DLRConfig) this.configProvider.get());
    }
}
