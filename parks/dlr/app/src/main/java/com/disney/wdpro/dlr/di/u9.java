package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.eservices_ui.commons.business.DTREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class u9 implements tk0.e<DTREnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final t9 module;

    private u9(t9 t9Var, tk0.j<DLREnvironment> jVar) {
        this.module = t9Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static u9 a(t9 t9Var, tk0.j<DLREnvironment> jVar) {
        return new u9(t9Var, jVar);
    }

    public static DTREnvironment c(t9 t9Var, DLREnvironment dLREnvironment) {
        return (DTREnvironment) tk0.i.e(t9Var.a(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DTREnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
