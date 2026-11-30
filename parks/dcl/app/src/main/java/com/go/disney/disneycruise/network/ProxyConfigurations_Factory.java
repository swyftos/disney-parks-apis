package com.go.disney.disneycruise.network;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ProxyConfigurations_Factory implements Factory<ProxyConfigurations> {
    private final Provider<SharedPreferences> prefsProvider;

    private ProxyConfigurations_Factory(Provider<SharedPreferences> provider) {
        this.prefsProvider = provider;
    }

    @Override // javax.inject.Provider
    public ProxyConfigurations get() {
        return newInstance(this.prefsProvider.get());
    }

    public static ProxyConfigurations_Factory create(Provider<SharedPreferences> provider) {
        return new ProxyConfigurations_Factory(provider);
    }

    public static ProxyConfigurations newInstance(SharedPreferences sharedPreferences) {
        return new ProxyConfigurations(sharedPreferences);
    }
}
