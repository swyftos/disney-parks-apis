package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class c5 implements tk0.e<RemoteConfigEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private c5(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static c5 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new c5(a4Var, jVar);
    }

    public static RemoteConfigEnvironment c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (RemoteConfigEnvironment) tk0.i.e(a4Var.C(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfigEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
