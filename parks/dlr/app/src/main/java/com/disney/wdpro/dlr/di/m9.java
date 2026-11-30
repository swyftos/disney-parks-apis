package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.photopass.services.configuration.PhotoPassEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class m9 implements tk0.e<PhotoPassEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final l9 module;

    private m9(l9 l9Var, tk0.j<DLREnvironment> jVar) {
        this.module = l9Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static m9 a(l9 l9Var, tk0.j<DLREnvironment> jVar) {
        return new m9(l9Var, jVar);
    }

    public static PhotoPassEnvironment c(l9 l9Var, DLREnvironment dLREnvironment) {
        return (PhotoPassEnvironment) tk0.i.e(l9Var.b(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoPassEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
