package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.sag.data.configuration.ScanAndGoEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ia implements tk0.e<ScanAndGoEnvironment> {
    private final tk0.j<DLREnvironment> environmentProvider;
    private final ga module;

    private ia(ga gaVar, tk0.j<DLREnvironment> jVar) {
        this.module = gaVar;
        this.environmentProvider = jVar;
    }

    public static ia a(ga gaVar, tk0.j<DLREnvironment> jVar) {
        return new ia(gaVar, jVar);
    }

    public static ScanAndGoEnvironment c(ga gaVar, DLREnvironment dLREnvironment) {
        return (ScanAndGoEnvironment) tk0.i.e(gaVar.b(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScanAndGoEnvironment get() {
        return c(this.module, (DLREnvironment) this.environmentProvider.get());
    }
}
