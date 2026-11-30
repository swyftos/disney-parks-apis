package com.go.disney.disneycruise.chat.cache;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class QueuePositionTimestampsSharedPreferences_Factory implements Factory<QueuePositionTimestampsSharedPreferences> {
    private final Provider<SharedPreferences> preferencesProvider;

    private QueuePositionTimestampsSharedPreferences_Factory(Provider<SharedPreferences> preferencesProvider) {
        this.preferencesProvider = preferencesProvider;
    }

    @Override // javax.inject.Provider
    public QueuePositionTimestampsSharedPreferences get() {
        return newInstance(this.preferencesProvider.get());
    }

    public static QueuePositionTimestampsSharedPreferences_Factory create(Provider<SharedPreferences> preferencesProvider) {
        return new QueuePositionTimestampsSharedPreferences_Factory(preferencesProvider);
    }

    public static QueuePositionTimestampsSharedPreferences newInstance(SharedPreferences preferences) {
        return new QueuePositionTimestampsSharedPreferences(preferences);
    }
}
