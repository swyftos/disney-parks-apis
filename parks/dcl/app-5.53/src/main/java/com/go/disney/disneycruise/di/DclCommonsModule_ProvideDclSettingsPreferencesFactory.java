package com.go.disney.disneycruise.di;

import android.content.Context;
import android.content.SharedPreferences;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideDclSettingsPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final Provider<CryptoSecurityUtils> cryptoSecurityUtilsProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideDclSettingsPreferencesFactory(DclCommonsModule dclCommonsModule, Provider<Context> provider, Provider<CryptoSecurityUtils> provider2) {
        this.module = dclCommonsModule;
        this.contextProvider = provider;
        this.cryptoSecurityUtilsProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferences m1068get() {
        return provideDclSettingsPreferences(this.module, (Context) this.contextProvider.get(), (CryptoSecurityUtils) this.cryptoSecurityUtilsProvider.get());
    }

    public static DclCommonsModule_ProvideDclSettingsPreferencesFactory create(DclCommonsModule dclCommonsModule, Provider<Context> provider, Provider<CryptoSecurityUtils> provider2) {
        return new DclCommonsModule_ProvideDclSettingsPreferencesFactory(dclCommonsModule, provider, provider2);
    }

    public static SharedPreferences provideDclSettingsPreferences(DclCommonsModule dclCommonsModule, Context context, CryptoSecurityUtils cryptoSecurityUtils) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideDclSettingsPreferences(context, cryptoSecurityUtils));
    }
}
