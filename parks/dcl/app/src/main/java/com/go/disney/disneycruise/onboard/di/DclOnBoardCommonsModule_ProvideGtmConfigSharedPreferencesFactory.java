package com.go.disney.disneycruise.onboard.di;

import android.content.Context;
import android.content.SharedPreferences;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideGtmConfigSharedPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final Provider<CryptoSecurityUtils> cryptoSecurityUtilsProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideGtmConfigSharedPreferencesFactory(DclOnBoardCommonsModule module, Provider<Context> contextProvider, Provider<CryptoSecurityUtils> cryptoSecurityUtilsProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
        this.cryptoSecurityUtilsProvider = cryptoSecurityUtilsProvider;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideGtmConfigSharedPreferences(this.module, this.contextProvider.get(), this.cryptoSecurityUtilsProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGtmConfigSharedPreferencesFactory create(DclOnBoardCommonsModule module, Provider<Context> contextProvider, Provider<CryptoSecurityUtils> cryptoSecurityUtilsProvider) {
        return new DclOnBoardCommonsModule_ProvideGtmConfigSharedPreferencesFactory(module, contextProvider, cryptoSecurityUtilsProvider);
    }

    public static SharedPreferences provideGtmConfigSharedPreferences(DclOnBoardCommonsModule instance, Context context, CryptoSecurityUtils cryptoSecurityUtils) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.provideGtmConfigSharedPreferences(context, cryptoSecurityUtils));
    }
}
