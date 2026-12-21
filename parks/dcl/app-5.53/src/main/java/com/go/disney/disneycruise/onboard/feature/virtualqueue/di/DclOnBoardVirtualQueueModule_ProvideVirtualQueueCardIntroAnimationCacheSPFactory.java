package com.go.disney.disneycruise.onboard.feature.virtualqueue.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardVirtualQueueModule_ProvideVirtualQueueCardIntroAnimationCacheSPFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final DclOnBoardVirtualQueueModule module;

    private DclOnBoardVirtualQueueModule_ProvideVirtualQueueCardIntroAnimationCacheSPFactory(DclOnBoardVirtualQueueModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferences m1491get() {
        return provideVirtualQueueCardIntroAnimationCacheSP(this.module, (Context) this.contextProvider.get());
    }

    public static DclOnBoardVirtualQueueModule_ProvideVirtualQueueCardIntroAnimationCacheSPFactory create(DclOnBoardVirtualQueueModule module, Provider<Context> contextProvider) {
        return new DclOnBoardVirtualQueueModule_ProvideVirtualQueueCardIntroAnimationCacheSPFactory(module, contextProvider);
    }

    public static SharedPreferences provideVirtualQueueCardIntroAnimationCacheSP(DclOnBoardVirtualQueueModule instance, Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.provideVirtualQueueCardIntroAnimationCacheSP(context));
    }
}
