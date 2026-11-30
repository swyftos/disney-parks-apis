package com.go.disney.disneycruise.athome.di;

import android.content.Context;
import android.content.SharedPreferences;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeModule_ProvideAtHomeGuestDataPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final Provider<CryptoSecurityUtils> cryptoSecurityUtilsProvider;
    private final AtHomeModule module;

    private AtHomeModule_ProvideAtHomeGuestDataPreferencesFactory(AtHomeModule module, Provider<Context> contextProvider, Provider<CryptoSecurityUtils> cryptoSecurityUtilsProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
        this.cryptoSecurityUtilsProvider = cryptoSecurityUtilsProvider;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideAtHomeGuestDataPreferences(this.module, this.contextProvider.get(), this.cryptoSecurityUtilsProvider.get());
    }

    public static AtHomeModule_ProvideAtHomeGuestDataPreferencesFactory create(AtHomeModule module, Provider<Context> contextProvider, Provider<CryptoSecurityUtils> cryptoSecurityUtilsProvider) {
        return new AtHomeModule_ProvideAtHomeGuestDataPreferencesFactory(module, contextProvider, cryptoSecurityUtilsProvider);
    }

    public static SharedPreferences provideAtHomeGuestDataPreferences(AtHomeModule instance, Context context, CryptoSecurityUtils cryptoSecurityUtils) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.provideAtHomeGuestDataPreferences(context, cryptoSecurityUtils));
    }
}
