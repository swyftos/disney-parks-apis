package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.facilityui.fragments.detail.cta.CTAProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityCTADelegateAdapter_Factory implements Factory {
    private final Provider<CTAProvider> ctaProvider;

    public FacilityCTADelegateAdapter_Factory(Provider<CTAProvider> provider) {
        this.ctaProvider = provider;
    }

    public static FacilityCTADelegateAdapter_Factory create(Provider<CTAProvider> provider) {
        return new FacilityCTADelegateAdapter_Factory(provider);
    }

    public static FacilityCTADelegateAdapter newFacilityCTADelegateAdapter(CTAProvider cTAProvider) {
        return new FacilityCTADelegateAdapter(cTAProvider);
    }

    public static FacilityCTADelegateAdapter provideInstance(Provider<CTAProvider> provider) {
        return new FacilityCTADelegateAdapter(provider.get());
    }

    @Override // javax.inject.Provider
    public FacilityCTADelegateAdapter get() {
        return provideInstance(this.ctaProvider);
    }
}
