package com.go.disney.disneycruise.onboard.feature.virtualqueue.di;

import android.content.Context;
import com.go.disney.disneycruise.navigation.DclRouter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardVirtualQueueModule_ProvideDclRouterFactory implements Factory<DclRouter> {
    private final Provider<Context> contextProvider;
    private final DclOnBoardVirtualQueueModule module;

    private DclOnBoardVirtualQueueModule_ProvideDclRouterFactory(DclOnBoardVirtualQueueModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public DclRouter get() {
        return provideDclRouter(this.module, this.contextProvider.get());
    }

    public static DclOnBoardVirtualQueueModule_ProvideDclRouterFactory create(DclOnBoardVirtualQueueModule module, Provider<Context> contextProvider) {
        return new DclOnBoardVirtualQueueModule_ProvideDclRouterFactory(module, contextProvider);
    }

    public static DclRouter provideDclRouter(DclOnBoardVirtualQueueModule instance, Context context) {
        return (DclRouter) Preconditions.checkNotNullFromProvides(instance.provideDclRouter(context));
    }
}
