package com.disney.cruise.disneycruise.di;

import android.content.Context;
import com.go.disney.disneycruise.deeplink.config.DeepLinkNavigationProvider;
import com.go.disney.disneycruise.settings.DclSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DCLDeepLinksModule_ProvideDefaultNavigationProviderFactory implements Factory<DeepLinkNavigationProvider> {
    private final Provider<Context> contextProvider;
    private final Provider<DclSettings> settingsProvider;

    private DCLDeepLinksModule_ProvideDefaultNavigationProviderFactory(Provider<Context> contextProvider, Provider<DclSettings> settingsProvider) {
        this.contextProvider = contextProvider;
        this.settingsProvider = settingsProvider;
    }

    @Override // javax.inject.Provider
    public DeepLinkNavigationProvider get() {
        return provideDefaultNavigationProvider(this.contextProvider.get(), this.settingsProvider.get());
    }

    public static DCLDeepLinksModule_ProvideDefaultNavigationProviderFactory create(Provider<Context> contextProvider, Provider<DclSettings> settingsProvider) {
        return new DCLDeepLinksModule_ProvideDefaultNavigationProviderFactory(contextProvider, settingsProvider);
    }

    public static DeepLinkNavigationProvider provideDefaultNavigationProvider(Context context, DclSettings settings) {
        return (DeepLinkNavigationProvider) Preconditions.checkNotNullFromProvides(DCLDeepLinksModule.provideDefaultNavigationProvider(context, settings));
    }
}
