package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.virtualqueue.service.model.VirtualQueueEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class f5 implements tk0.e<VirtualQueueEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final d5 module;

    private f5(d5 d5Var, tk0.j<DLREnvironment> jVar) {
        this.module = d5Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static f5 a(d5 d5Var, tk0.j<DLREnvironment> jVar) {
        return new f5(d5Var, jVar);
    }

    public static VirtualQueueEnvironment c(d5 d5Var, DLREnvironment dLREnvironment) {
        return (VirtualQueueEnvironment) tk0.i.e(d5Var.b(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public VirtualQueueEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
