package com.go.disney.disneycruise.chat.cache;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class QueuePositionTimestampsSharedPreferences_Factory implements Factory<QueuePositionTimestampsSharedPreferences> {
    private final Provider<SharedPreferences> preferencesProvider;

    private QueuePositionTimestampsSharedPreferences_Factory(Provider<SharedPreferences> preferencesProvider) {
        this.preferencesProvider = preferencesProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QueuePositionTimestampsSharedPreferences m572get() {
        return newInstance((SharedPreferences) this.preferencesProvider.get());
    }

    public static QueuePositionTimestampsSharedPreferences_Factory create(Provider<SharedPreferences> preferencesProvider) {
        return new QueuePositionTimestampsSharedPreferences_Factory(preferencesProvider);
    }

    public static QueuePositionTimestampsSharedPreferences newInstance(SharedPreferences preferences) {
        return new QueuePositionTimestampsSharedPreferences(preferences);
    }
}
