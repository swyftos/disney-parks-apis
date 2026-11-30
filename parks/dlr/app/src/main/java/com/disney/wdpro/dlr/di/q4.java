package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.service.model.ProfileEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class q4 implements tk0.e<ProfileEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private q4(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static q4 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new q4(a4Var, jVar);
    }

    public static ProfileEnvironment c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (ProfileEnvironment) tk0.i.e(a4Var.q(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfileEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
