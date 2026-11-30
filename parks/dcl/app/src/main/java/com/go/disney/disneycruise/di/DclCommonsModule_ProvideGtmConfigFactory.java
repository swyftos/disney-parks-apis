package com.go.disney.disneycruise.di;

import android.content.Context;
import com.disney.wdpro.commons.security.DecryptionHandler;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore;
import com.google.android.gms.tagmanager.TagManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideGtmConfigFactory implements Factory<GtmConfig> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DclSettings> dclSettingsProvider;
    private final Provider<DecryptionHandler> decryptionHandlerProvider;
    private final DclCommonsModule module;
    private final Provider<RemoteGtmKeysRepeatingStore> remoteGtmKeysRepeatingStoreProvider;
    private final Provider<TagManager> tagManagerProvider;

    private DclCommonsModule_ProvideGtmConfigFactory(DclCommonsModule dclCommonsModule, Provider<TagManager> provider, Provider<DclSettings> provider2, Provider<Context> provider3, Provider<DecryptionHandler> provider4, Provider<AppMetricsHelper> provider5, Provider<RemoteGtmKeysRepeatingStore> provider6) {
        this.module = dclCommonsModule;
        this.tagManagerProvider = provider;
        this.dclSettingsProvider = provider2;
        this.contextProvider = provider3;
        this.decryptionHandlerProvider = provider4;
        this.appMetricsHelperProvider = provider5;
        this.remoteGtmKeysRepeatingStoreProvider = provider6;
    }

    @Override // javax.inject.Provider
    public GtmConfig get() {
        return provideGtmConfig(this.module, this.tagManagerProvider.get(), this.dclSettingsProvider.get(), this.contextProvider.get(), this.decryptionHandlerProvider.get(), this.appMetricsHelperProvider.get(), this.remoteGtmKeysRepeatingStoreProvider.get());
    }

    public static DclCommonsModule_ProvideGtmConfigFactory create(DclCommonsModule dclCommonsModule, Provider<TagManager> provider, Provider<DclSettings> provider2, Provider<Context> provider3, Provider<DecryptionHandler> provider4, Provider<AppMetricsHelper> provider5, Provider<RemoteGtmKeysRepeatingStore> provider6) {
        return new DclCommonsModule_ProvideGtmConfigFactory(dclCommonsModule, provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static GtmConfig provideGtmConfig(DclCommonsModule dclCommonsModule, TagManager tagManager, DclSettings dclSettings, Context context, DecryptionHandler decryptionHandler, AppMetricsHelper appMetricsHelper, RemoteGtmKeysRepeatingStore remoteGtmKeysRepeatingStore) {
        return (GtmConfig) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideGtmConfig(tagManager, dclSettings, context, decryptionHandler, appMetricsHelper, remoteGtmKeysRepeatingStore));
    }
}
