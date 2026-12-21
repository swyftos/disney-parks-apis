package com.go.disney.disneycruise.util;

import android.security.keystore.KeyGenParameterSpec;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.security.KeyStore;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class KeyStoreHelper_Factory implements Factory<KeyStoreHelper> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<KeyStore> keyStoreProvider;
    private final Provider<KeyGenParameterSpec> specProvider;

    private KeyStoreHelper_Factory(Provider<KeyStore> provider, Provider<KeyGenParameterSpec> provider2, Provider<AppMetricsHelper> provider3) {
        this.keyStoreProvider = provider;
        this.specProvider = provider2;
        this.appMetricsHelperProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KeyStoreHelper m1718get() {
        return newInstance((KeyStore) this.keyStoreProvider.get(), (KeyGenParameterSpec) this.specProvider.get(), (AppMetricsHelper) this.appMetricsHelperProvider.get());
    }

    public static KeyStoreHelper_Factory create(Provider<KeyStore> provider, Provider<KeyGenParameterSpec> provider2, Provider<AppMetricsHelper> provider3) {
        return new KeyStoreHelper_Factory(provider, provider2, provider3);
    }

    public static KeyStoreHelper newInstance(KeyStore keyStore, KeyGenParameterSpec keyGenParameterSpec, AppMetricsHelper appMetricsHelper) {
        return new KeyStoreHelper(keyStore, keyGenParameterSpec, appMetricsHelper);
    }
}
