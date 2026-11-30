package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.commons.n;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class PaymentsUIModule_ProvideClientApplicationVersionFactory implements e<String> {
    private final j<n> configurationProvider;
    private final PaymentsUIModule module;

    private PaymentsUIModule_ProvideClientApplicationVersionFactory(PaymentsUIModule paymentsUIModule, j<n> jVar) {
        this.module = paymentsUIModule;
        this.configurationProvider = jVar;
    }

    public static PaymentsUIModule_ProvideClientApplicationVersionFactory create(PaymentsUIModule paymentsUIModule, j<n> jVar) {
        return new PaymentsUIModule_ProvideClientApplicationVersionFactory(paymentsUIModule, jVar);
    }

    public static String provideClientApplicationVersion(PaymentsUIModule paymentsUIModule, n nVar) {
        return (String) i.e(paymentsUIModule.provideClientApplicationVersion(nVar));
    }

    public String get() {
        return provideClientApplicationVersion(this.module, (n) this.configurationProvider.get());
    }
}
