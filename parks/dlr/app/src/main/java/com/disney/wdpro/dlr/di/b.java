package com.disney.wdpro.dlr.di;

import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b implements tk0.e<CommerceCheckoutEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a module;

    private b(a aVar, tk0.j<DLREnvironment> jVar) {
        this.module = aVar;
        this.dlrEnvironmentProvider = jVar;
    }

    public static b a(a aVar, tk0.j<DLREnvironment> jVar) {
        return new b(aVar, jVar);
    }

    public static CommerceCheckoutEnvironment c(a aVar, DLREnvironment dLREnvironment) {
        return (CommerceCheckoutEnvironment) tk0.i.e(aVar.a(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CommerceCheckoutEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
