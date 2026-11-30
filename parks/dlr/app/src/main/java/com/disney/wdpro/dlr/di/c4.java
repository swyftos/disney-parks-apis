package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class c4 implements tk0.e<com.disney.wdpro.httpclient.authentication.b> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private c4(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static c4 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new c4(a4Var, jVar);
    }

    public static com.disney.wdpro.httpclient.authentication.b c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (com.disney.wdpro.httpclient.authentication.b) tk0.i.e(a4Var.c(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.httpclient.authentication.b get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
