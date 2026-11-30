package com.go.disney.disneycruise.network;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NetworkPreferences_Factory implements Factory<NetworkPreferences> {
    private final Provider<SharedPreferences> prefsProvider;

    private NetworkPreferences_Factory(Provider<SharedPreferences> provider) {
        this.prefsProvider = provider;
    }

    @Override // javax.inject.Provider
    public NetworkPreferences get() {
        return newInstance(this.prefsProvider.get());
    }

    public static NetworkPreferences_Factory create(Provider<SharedPreferences> provider) {
        return new NetworkPreferences_Factory(provider);
    }

    public static NetworkPreferences newInstance(SharedPreferences sharedPreferences) {
        return new NetworkPreferences(sharedPreferences);
    }
}
