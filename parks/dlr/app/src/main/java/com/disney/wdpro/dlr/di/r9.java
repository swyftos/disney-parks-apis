package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.ticket_sales_base_lib.business.PhotoPassPlusEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class r9 implements tk0.e<PhotoPassPlusEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final q9 module;

    private r9(q9 q9Var, tk0.j<DLREnvironment> jVar) {
        this.module = q9Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static r9 a(q9 q9Var, tk0.j<DLREnvironment> jVar) {
        return new r9(q9Var, jVar);
    }

    public static PhotoPassPlusEnvironment c(q9 q9Var, DLREnvironment dLREnvironment) {
        return (PhotoPassPlusEnvironment) tk0.i.e(q9Var.b(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoPassPlusEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
