package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.payments.models.PaymentsEnvironment;
import lm.a;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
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
