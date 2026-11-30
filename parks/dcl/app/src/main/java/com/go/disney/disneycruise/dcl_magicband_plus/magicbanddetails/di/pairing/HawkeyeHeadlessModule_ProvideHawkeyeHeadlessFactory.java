package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.pairing;

import android.content.Context;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeHeadlessModule_ProvideHawkeyeHeadlessFactory implements Factory<HawkeyeHeadless> {
    private final Provider<Context> contextProvider;
    private final HawkeyeHeadlessModule module;

    private HawkeyeHeadlessModule_ProvideHawkeyeHeadlessFactory(HawkeyeHeadlessModule hawkeyeHeadlessModule, Provider<Context> provider) {
        this.module = hawkeyeHeadlessModule;
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public HawkeyeHeadless get() {
        return provideHawkeyeHeadless(this.module, this.contextProvider.get());
    }

    public static HawkeyeHeadlessModule_ProvideHawkeyeHeadlessFactory create(HawkeyeHeadlessModule hawkeyeHeadlessModule, Provider<Context> provider) {
        return new HawkeyeHeadlessModule_ProvideHawkeyeHeadlessFactory(hawkeyeHeadlessModule, provider);
    }

    public static HawkeyeHeadless provideHawkeyeHeadless(HawkeyeHeadlessModule hawkeyeHeadlessModule, Context context) {
        return (HawkeyeHeadless) Preconditions.checkNotNullFromProvides(hawkeyeHeadlessModule.provideHawkeyeHeadless(context));
    }
}
