package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.payments.models.PaymentsEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class e implements tk0.e<PaymentsEnvironment> {
    private final tk0.j<DLREnvironment> environmentProvider;
    private final a module;

    private e(a aVar, tk0.j<DLREnvironment> jVar) {
        this.module = aVar;
        this.environmentProvider = jVar;
    }

    public static e a(a aVar, tk0.j<DLREnvironment> jVar) {
        return new e(aVar, jVar);
    }

    public static PaymentsEnvironment c(a aVar, DLREnvironment dLREnvironment) {
        return (PaymentsEnvironment) tk0.i.e(aVar.d(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PaymentsEnvironment get() {
        return c(this.module, (DLREnvironment) this.environmentProvider.get());
    }
}
