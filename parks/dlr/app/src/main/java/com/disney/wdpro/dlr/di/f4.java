package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class f4 implements tk0.e<com.disney.wdpro.commons.j> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private f4(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static f4 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new f4(a4Var, jVar);
    }

    public static com.disney.wdpro.commons.j c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (com.disney.wdpro.commons.j) tk0.i.e(a4Var.f(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.j get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
