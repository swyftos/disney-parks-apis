package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.ma.orion.services.environment.OrionEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class f9 implements tk0.e<OrionEnvironment> {
    private final tk0.j<DLREnvironment> environmentProvider;
    private final c9 module;

    private f9(c9 c9Var, tk0.j<DLREnvironment> jVar) {
        this.module = c9Var;
        this.environmentProvider = jVar;
    }

    public static f9 a(c9 c9Var, tk0.j<DLREnvironment> jVar) {
        return new f9(c9Var, jVar);
    }

    public static OrionEnvironment c(c9 c9Var, DLREnvironment dLREnvironment) {
        return (OrionEnvironment) tk0.i.e(c9Var.c(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OrionEnvironment get() {
        return c(this.module, (DLREnvironment) this.environmentProvider.get());
    }
}
