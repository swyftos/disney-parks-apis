package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class h4 implements tk0.e<DLREnvironment> {
    private final tk0.j<com.disney.wdpro.commons.settings.b> appSettingsProvider;
    private final a4 module;

    private h4(a4 a4Var, tk0.j<com.disney.wdpro.commons.settings.b> jVar) {
        this.module = a4Var;
        this.appSettingsProvider = jVar;
    }

    public static h4 a(a4 a4Var, tk0.j<com.disney.wdpro.commons.settings.b> jVar) {
        return new h4(a4Var, jVar);
    }

    public static DLREnvironment c(a4 a4Var, com.disney.wdpro.commons.settings.b bVar) {
        return (DLREnvironment) tk0.i.e(a4Var.h(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DLREnvironment get() {
        return c(this.module, (com.disney.wdpro.commons.settings.b) this.appSettingsProvider.get());
    }
}
