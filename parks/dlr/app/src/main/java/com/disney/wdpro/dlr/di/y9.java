package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class y9 implements tk0.e<ResortKeyEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final t9 module;

    private y9(t9 t9Var, tk0.j<DLREnvironment> jVar) {
        this.module = t9Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static y9 a(t9 t9Var, tk0.j<DLREnvironment> jVar) {
        return new y9(t9Var, jVar);
    }

    public static ResortKeyEnvironment c(t9 t9Var, DLREnvironment dLREnvironment) {
        return (ResortKeyEnvironment) tk0.i.e(t9Var.e(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortKeyEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
