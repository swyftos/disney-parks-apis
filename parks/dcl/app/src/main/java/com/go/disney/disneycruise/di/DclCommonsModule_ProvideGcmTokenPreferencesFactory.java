package com.go.disney.disneycruise.di;

import android.content.Context;
import android.content.SharedPreferences;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideGcmTokenPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final Provider<CryptoSecurityUtils> cryptoSecurityUtilsProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideGcmTokenPreferencesFactory(DclCommonsModule dclCommonsModule, Provider<Context> provider, Provider<CryptoSecurityUtils> provider2) {
        this.module = dclCommonsModule;
        this.contextProvider = provider;
        this.cryptoSecurityUtilsProvider = provider2;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideGcmTokenPreferences(this.module, this.contextProvider.get(), this.cryptoSecurityUtilsProvider.get());
    }

    public static DclCommonsModule_ProvideGcmTokenPreferencesFactory create(DclCommonsModule dclCommonsModule, Provider<Context> provider, Provider<CryptoSecurityUtils> provider2) {
        return new DclCommonsModule_ProvideGcmTokenPreferencesFactory(dclCommonsModule, provider, provider2);
    }

    public static SharedPreferences provideGcmTokenPreferences(DclCommonsModule dclCommonsModule, Context context, CryptoSecurityUtils cryptoSecurityUtils) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideGcmTokenPreferences(context, cryptoSecurityUtils));
    }
}
