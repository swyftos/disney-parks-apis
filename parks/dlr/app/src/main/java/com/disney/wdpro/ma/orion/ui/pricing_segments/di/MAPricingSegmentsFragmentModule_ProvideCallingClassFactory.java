package com.disney.wdpro.ma.orion.ui.pricing_segments.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAPricingSegmentsFragmentModule_ProvideCallingClassFactory implements e<String> {
    private final MAPricingSegmentsFragmentModule module;

    private MAPricingSegmentsFragmentModule_ProvideCallingClassFactory(MAPricingSegmentsFragmentModule mAPricingSegmentsFragmentModule) {
        this.module = mAPricingSegmentsFragmentModule;
    }

    public static MAPricingSegmentsFragmentModule_ProvideCallingClassFactory create(MAPricingSegmentsFragmentModule mAPricingSegmentsFragmentModule) {
        return new MAPricingSegmentsFragmentModule_ProvideCallingClassFactory(mAPricingSegmentsFragmentModule);
    }

    public static String provideCallingClass(MAPricingSegmentsFragmentModule mAPricingSegmentsFragmentModule) {
        return (String) i.e(mAPricingSegmentsFragmentModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
