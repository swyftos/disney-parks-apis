package com.go.disney.disneycruise.util;

import android.security.keystore.KeyGenParameterSpec;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.security.KeyStore;

/* JADX INFO: loaded from: classes5.dex */
public final class KeyStoreHelper_Factory implements Factory<KeyStoreHelper> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<KeyStore> keyStoreProvider;
    private final Provider<KeyGenParameterSpec> specProvider;

    private KeyStoreHelper_Factory(Provider<KeyStore> provider, Provider<KeyGenParameterSpec> provider2, Provider<AppMetricsHelper> provider3) {
        this.keyStoreProvider = provider;
        this.specProvider = provider2;
        this.appMetricsHelperProvider = provider3;
    }

    @Override // javax.inject.Provider
    public KeyStoreHelper get() {
        return newInstance(this.keyStoreProvider.get(), this.specProvider.get(), this.appMetricsHelperProvider.get());
    }

    public static KeyStoreHelper_Factory create(Provider<KeyStore> provider, Provider<KeyGenParameterSpec> provider2, Provider<AppMetricsHelper> provider3) {
        return new KeyStoreHelper_Factory(provider, provider2, provider3);
    }

    public static KeyStoreHelper newInstance(KeyStore keyStore, KeyGenParameterSpec keyGenParameterSpec, AppMetricsHelper appMetricsHelper) {
        return new KeyStoreHelper(keyStore, keyGenParameterSpec, appMetricsHelper);
    }
}
