package com.go.disney.disneycruise.onboard.feature.virtualqueue.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardVirtualQueueModule_ProvideVirtualQueueCardIntroAnimationCacheSPFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final DclOnBoardVirtualQueueModule module;

    private DclOnBoardVirtualQueueModule_ProvideVirtualQueueCardIntroAnimationCacheSPFactory(DclOnBoardVirtualQueueModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideVirtualQueueCardIntroAnimationCacheSP(this.module, this.contextProvider.get());
    }

    public static DclOnBoardVirtualQueueModule_ProvideVirtualQueueCardIntroAnimationCacheSPFactory create(DclOnBoardVirtualQueueModule module, Provider<Context> contextProvider) {
        return new DclOnBoardVirtualQueueModule_ProvideVirtualQueueCardIntroAnimationCacheSPFactory(module, contextProvider);
    }

    public static SharedPreferences provideVirtualQueueCardIntroAnimationCacheSP(DclOnBoardVirtualQueueModule instance, Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.provideVirtualQueueCardIntroAnimationCacheSP(context));
    }
}
