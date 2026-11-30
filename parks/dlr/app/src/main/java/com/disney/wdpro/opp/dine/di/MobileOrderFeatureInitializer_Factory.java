package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.common.kaleidoscope.KaleidoscopeProvider;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderFeatureInitializer_Factory implements tk0.e<MobileOrderFeatureInitializer> {
    private final tk0.j<KaleidoscopeProvider> kaleidoscopeProvider;

    private MobileOrderFeatureInitializer_Factory(tk0.j<KaleidoscopeProvider> jVar) {
        this.kaleidoscopeProvider = jVar;
    }

    public static MobileOrderFeatureInitializer_Factory create(tk0.j<KaleidoscopeProvider> jVar) {
        return new MobileOrderFeatureInitializer_Factory(jVar);
    }

    public static MobileOrderFeatureInitializer newInstance(KaleidoscopeProvider kaleidoscopeProvider) {
        return new MobileOrderFeatureInitializer(kaleidoscopeProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderFeatureInitializer m1247get() {
        return newInstance((KaleidoscopeProvider) this.kaleidoscopeProvider.get());
    }
}
