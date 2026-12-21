package com.go.disney.disneycruise.athome.ewcs.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.ewcs.ConsentTokenProvider;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class EWCSModule_ProvideConsentTokenProviderFactory implements Factory<ConsentTokenProvider> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<CoroutineDispatcherProvider> dispatcherProvider;
    private final Provider<Gson> gsonProvider;
    private final EWCSModule module;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;

    private EWCSModule_ProvideConsentTokenProviderFactory(EWCSModule module, Provider<Gson> gsonProvider, Provider<CoroutineDispatcherProvider> dispatcherProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider) {
        this.module = module;
        this.gsonProvider = gsonProvider;
        this.dispatcherProvider = dispatcherProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConsentTokenProvider m320get() {
        return provideConsentTokenProvider(this.module, (Gson) this.gsonProvider.get(), (CoroutineDispatcherProvider) this.dispatcherProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get());
    }

    public static EWCSModule_ProvideConsentTokenProviderFactory create(EWCSModule module, Provider<Gson> gsonProvider, Provider<CoroutineDispatcherProvider> dispatcherProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider) {
        return new EWCSModule_ProvideConsentTokenProviderFactory(module, gsonProvider, dispatcherProvider, parkAppConfigurationProvider, atHomeConfigPreferenceProvider);
    }

    public static ConsentTokenProvider provideConsentTokenProvider(EWCSModule instance, Gson gson, CoroutineDispatcherProvider dispatcherProvider, ParkAppConfiguration parkAppConfiguration, AtHomeConfigPreference atHomeConfigPreference) {
        return (ConsentTokenProvider) Preconditions.checkNotNullFromProvides(instance.provideConsentTokenProvider(gson, dispatcherProvider, parkAppConfiguration, atHomeConfigPreference));
    }
}
