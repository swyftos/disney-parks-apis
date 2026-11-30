package com.go.disney.disneycruise.di;

import android.content.Context;
import android.content.SharedPreferences;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideAtHomeToOnboardPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final Provider<CryptoSecurityUtils> cryptoSecurityUtilsProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideAtHomeToOnboardPreferencesFactory(DclCommonsModule dclCommonsModule, Provider<Context> provider, Provider<CryptoSecurityUtils> provider2) {
        this.module = dclCommonsModule;
        this.contextProvider = provider;
        this.cryptoSecurityUtilsProvider = provider2;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideAtHomeToOnboardPreferences(this.module, this.contextProvider.get(), this.cryptoSecurityUtilsProvider.get());
    }

    public static DclCommonsModule_ProvideAtHomeToOnboardPreferencesFactory create(DclCommonsModule dclCommonsModule, Provider<Context> provider, Provider<CryptoSecurityUtils> provider2) {
        return new DclCommonsModule_ProvideAtHomeToOnboardPreferencesFactory(dclCommonsModule, provider, provider2);
    }

    public static SharedPreferences provideAtHomeToOnboardPreferences(DclCommonsModule dclCommonsModule, Context context, CryptoSecurityUtils cryptoSecurityUtils) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideAtHomeToOnboardPreferences(context, cryptoSecurityUtils));
    }
}
