package com.disney.wdpro.hybrid_framework.hybridactions.profile;

import com.disney.wdpro.hybrid_framework.services.HybridWebViewEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GetSourceInfoAction_Factory implements Factory {
    private final Provider<HybridWebViewEnvironment> environmentProvider;

    public GetSourceInfoAction_Factory(Provider<HybridWebViewEnvironment> provider) {
        this.environmentProvider = provider;
    }

    public static GetSourceInfoAction_Factory create(Provider<HybridWebViewEnvironment> provider) {
        return new GetSourceInfoAction_Factory(provider);
    }

    public static GetSourceInfoAction newGetSourceInfoAction(HybridWebViewEnvironment hybridWebViewEnvironment) {
        return new GetSourceInfoAction(hybridWebViewEnvironment);
    }

    public static GetSourceInfoAction provideInstance(Provider<HybridWebViewEnvironment> provider) {
        return new GetSourceInfoAction(provider.get());
    }

    @Override // javax.inject.Provider
    public GetSourceInfoAction get() {
        return provideInstance(this.environmentProvider);
    }
}
