package com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualQueueCardIntroAnimationCache_Factory implements Factory<VirtualQueueCardIntroAnimationCache> {
    private final Provider<SharedPreferences> sharedPreferencesProvider;

    private VirtualQueueCardIntroAnimationCache_Factory(Provider<SharedPreferences> sharedPreferencesProvider) {
        this.sharedPreferencesProvider = sharedPreferencesProvider;
    }

    @Override // javax.inject.Provider
    public VirtualQueueCardIntroAnimationCache get() {
        return newInstance(this.sharedPreferencesProvider.get());
    }

    public static VirtualQueueCardIntroAnimationCache_Factory create(Provider<SharedPreferences> sharedPreferencesProvider) {
        return new VirtualQueueCardIntroAnimationCache_Factory(sharedPreferencesProvider);
    }

    public static VirtualQueueCardIntroAnimationCache newInstance(SharedPreferences sharedPreferences) {
        return new VirtualQueueCardIntroAnimationCache(sharedPreferences);
    }
}
