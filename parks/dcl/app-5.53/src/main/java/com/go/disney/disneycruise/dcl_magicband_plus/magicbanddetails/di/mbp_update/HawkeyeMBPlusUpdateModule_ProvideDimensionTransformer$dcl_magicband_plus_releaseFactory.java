package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update;

import android.content.Context;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeMBPlusUpdateModule_ProvideDimensionTransformer$dcl_magicband_plus_releaseFactory implements Factory<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final Provider<Context> contextProvider;
    private final HawkeyeMBPlusUpdateModule module;

    private HawkeyeMBPlusUpdateModule_ProvideDimensionTransformer$dcl_magicband_plus_releaseFactory(HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule, Provider<Context> provider) {
        this.module = hawkeyeMBPlusUpdateModule;
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m997get() {
        return provideDimensionTransformer$dcl_magicband_plus_release(this.module, (Context) this.contextProvider.get());
    }

    public static HawkeyeMBPlusUpdateModule_ProvideDimensionTransformer$dcl_magicband_plus_releaseFactory create(HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule, Provider<Context> provider) {
        return new HawkeyeMBPlusUpdateModule_ProvideDimensionTransformer$dcl_magicband_plus_releaseFactory(hawkeyeMBPlusUpdateModule, provider);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$dcl_magicband_plus_release(HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule, Context context) {
        return (MADimensionSpecTransformer) Preconditions.checkNotNullFromProvides(hawkeyeMBPlusUpdateModule.provideDimensionTransformer$dcl_magicband_plus_release(context));
    }
}
