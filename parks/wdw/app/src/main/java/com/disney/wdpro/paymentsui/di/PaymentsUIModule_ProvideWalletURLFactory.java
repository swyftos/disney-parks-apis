package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.payments.models.PaymentsEnvironment;
import en.a;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class PaymentsUIModule_ProvideWalletURLFactory implements e<String> {
    private final j<a> decryptionHandlerProvider;
    private final j<PaymentsEnvironment> envProvider;
    private final PaymentsUIModule module;

    private PaymentsUIModule_ProvideWalletURLFactory(PaymentsUIModule paymentsUIModule, j<PaymentsEnvironment> jVar, j<a> jVar2) {
        this.module = paymentsUIModule;
        this.envProvider = jVar;
        this.decryptionHandlerProvider = jVar2;
    }

    public static PaymentsUIModule_ProvideWalletURLFactory create(PaymentsUIModule paymentsUIModule, j<PaymentsEnvironment> jVar, j<a> jVar2) {
        return new PaymentsUIModule_ProvideWalletURLFactory(paymentsUIModule, jVar, jVar2);
    }

    public static String provideWalletURL(PaymentsUIModule paymentsUIModule, PaymentsEnvironment paymentsEnvironment, a aVar) {
        return (String) i.e(paymentsUIModule.provideWalletURL(paymentsEnvironment, aVar));
    }

    public String get() {
        return provideWalletURL(this.module, (PaymentsEnvironment) this.envProvider.get(), (a) this.decryptionHandlerProvider.get());
    }
}
