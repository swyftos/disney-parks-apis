package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.commons.security.AESDecryptionHandler;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PaymentsUIModule_ProvidePaymentsURLFactory implements Factory<String> {
    private final Provider<AESDecryptionHandler> decryptionHandlerProvider;
    private final Provider<PaymentsEnvironment> envProvider;
    private final PaymentsUIModule module;

    public PaymentsUIModule_ProvidePaymentsURLFactory(PaymentsUIModule paymentsUIModule, Provider<PaymentsEnvironment> provider, Provider<AESDecryptionHandler> provider2) {
        this.module = paymentsUIModule;
        this.envProvider = provider;
        this.decryptionHandlerProvider = provider2;
    }

    public String get() {
        return provideInstance(this.module, this.envProvider, this.decryptionHandlerProvider);
    }

    public static String provideInstance(PaymentsUIModule paymentsUIModule, Provider<PaymentsEnvironment> provider, Provider<AESDecryptionHandler> provider2) {
        return proxyProvidePaymentsURL(paymentsUIModule, (PaymentsEnvironment) provider.get(), (AESDecryptionHandler) provider2.get());
    }

    public static PaymentsUIModule_ProvidePaymentsURLFactory create(PaymentsUIModule paymentsUIModule, Provider<PaymentsEnvironment> provider, Provider<AESDecryptionHandler> provider2) {
        return new PaymentsUIModule_ProvidePaymentsURLFactory(paymentsUIModule, provider, provider2);
    }

    public static String proxyProvidePaymentsURL(PaymentsUIModule paymentsUIModule, PaymentsEnvironment paymentsEnvironment, AESDecryptionHandler aESDecryptionHandler) {
        return (String) Preconditions.checkNotNull(paymentsUIModule.providePaymentsURL(paymentsEnvironment, aESDecryptionHandler), "Cannot return null from a non-@Nullable @Provides method");
    }
}
