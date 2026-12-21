package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.pairing;

import android.content.Context;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeHeadlessModule_ProvideHawkeyeHeadlessFactory implements Factory<HawkeyeHeadless> {
    private final Provider<Context> contextProvider;
    private final HawkeyeHeadlessModule module;

    private HawkeyeHeadlessModule_ProvideHawkeyeHeadlessFactory(HawkeyeHeadlessModule hawkeyeHeadlessModule, Provider<Context> provider) {
        this.module = hawkeyeHeadlessModule;
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeHeadless m1003get() {
        return provideHawkeyeHeadless(this.module, (Context) this.contextProvider.get());
    }

    public static HawkeyeHeadlessModule_ProvideHawkeyeHeadlessFactory create(HawkeyeHeadlessModule hawkeyeHeadlessModule, Provider<Context> provider) {
        return new HawkeyeHeadlessModule_ProvideHawkeyeHeadlessFactory(hawkeyeHeadlessModule, provider);
    }

    public static HawkeyeHeadless provideHawkeyeHeadless(HawkeyeHeadlessModule hawkeyeHeadlessModule, Context context) {
        return (HawkeyeHeadless) Preconditions.checkNotNullFromProvides(hawkeyeHeadlessModule.provideHawkeyeHeadless(context));
    }
}
