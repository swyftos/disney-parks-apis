package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PaymentsUIModule_ProvideClientApplicationVersionFactory implements Factory<String> {
    private final Provider<ParkAppConfiguration> configurationProvider;
    private final PaymentsUIModule module;

    public PaymentsUIModule_ProvideClientApplicationVersionFactory(PaymentsUIModule paymentsUIModule, Provider<ParkAppConfiguration> provider) {
        this.module = paymentsUIModule;
        this.configurationProvider = provider;
    }

    public String get() {
        return provideInstance(this.module, this.configurationProvider);
    }

    public static String provideInstance(PaymentsUIModule paymentsUIModule, Provider<ParkAppConfiguration> provider) {
        return proxyProvideClientApplicationVersion(paymentsUIModule, (ParkAppConfiguration) provider.get());
    }

    public static PaymentsUIModule_ProvideClientApplicationVersionFactory create(PaymentsUIModule paymentsUIModule, Provider<ParkAppConfiguration> provider) {
        return new PaymentsUIModule_ProvideClientApplicationVersionFactory(paymentsUIModule, provider);
    }

    public static String proxyProvideClientApplicationVersion(PaymentsUIModule paymentsUIModule, ParkAppConfiguration parkAppConfiguration) {
        return (String) Preconditions.checkNotNull(paymentsUIModule.provideClientApplicationVersion(parkAppConfiguration), "Cannot return null from a non-@Nullable @Provides method");
    }
}
