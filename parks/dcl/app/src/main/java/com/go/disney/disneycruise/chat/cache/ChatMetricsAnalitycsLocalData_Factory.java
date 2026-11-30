package com.go.disney.disneycruise.chat.cache;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatMetricsAnalitycsLocalData_Factory implements Factory<ChatMetricsAnalitycsLocalData> {
    private final Provider<SharedPreferences> preferencesProvider;

    private ChatMetricsAnalitycsLocalData_Factory(Provider<SharedPreferences> preferencesProvider) {
        this.preferencesProvider = preferencesProvider;
    }

    @Override // javax.inject.Provider
    public ChatMetricsAnalitycsLocalData get() {
        return newInstance(this.preferencesProvider.get());
    }

    public static ChatMetricsAnalitycsLocalData_Factory create(Provider<SharedPreferences> preferencesProvider) {
        return new ChatMetricsAnalitycsLocalData_Factory(preferencesProvider);
    }

    public static ChatMetricsAnalitycsLocalData newInstance(SharedPreferences preferences) {
        return new ChatMetricsAnalitycsLocalData(preferences);
    }
}
