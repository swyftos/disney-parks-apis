package com.go.disney.disneycruise.network;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ProxyConfigurations_Factory implements Factory<ProxyConfigurations> {
    private final Provider<SharedPreferences> prefsProvider;

    private ProxyConfigurations_Factory(Provider<SharedPreferences> provider) {
        this.prefsProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProxyConfigurations m1153get() {
        return newInstance((SharedPreferences) this.prefsProvider.get());
    }

    public static ProxyConfigurations_Factory create(Provider<SharedPreferences> provider) {
        return new ProxyConfigurations_Factory(provider);
    }

    public static ProxyConfigurations newInstance(SharedPreferences sharedPreferences) {
        return new ProxyConfigurations(sharedPreferences);
    }
}
