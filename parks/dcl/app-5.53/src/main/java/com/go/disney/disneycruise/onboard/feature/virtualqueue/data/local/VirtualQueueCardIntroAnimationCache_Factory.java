package com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class VirtualQueueCardIntroAnimationCache_Factory implements Factory<VirtualQueueCardIntroAnimationCache> {
    private final Provider<SharedPreferences> sharedPreferencesProvider;

    private VirtualQueueCardIntroAnimationCache_Factory(Provider<SharedPreferences> sharedPreferencesProvider) {
        this.sharedPreferencesProvider = sharedPreferencesProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueCardIntroAnimationCache m1475get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get());
    }

    public static VirtualQueueCardIntroAnimationCache_Factory create(Provider<SharedPreferences> sharedPreferencesProvider) {
        return new VirtualQueueCardIntroAnimationCache_Factory(sharedPreferencesProvider);
    }

    public static VirtualQueueCardIntroAnimationCache newInstance(SharedPreferences sharedPreferences) {
        return new VirtualQueueCardIntroAnimationCache(sharedPreferences);
    }
}
