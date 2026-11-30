package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class h implements tk0.e<SpecialEventsEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a module;

    private h(a aVar, tk0.j<DLREnvironment> jVar) {
        this.module = aVar;
        this.dlrEnvironmentProvider = jVar;
    }

    public static h a(a aVar, tk0.j<DLREnvironment> jVar) {
        return new h(aVar, jVar);
    }

    public static SpecialEventsEnvironment c(a aVar, DLREnvironment dLREnvironment) {
        return (SpecialEventsEnvironment) tk0.i.e(aVar.g(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SpecialEventsEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
