package com.disney.id.android.dependencyinjection;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideRefreshTokenScopeFactory implements Factory<CoroutineScope> {
    private final Provider<CoroutineScope> defaultScopeProvider;
    private final DIModule module;

    private DIModule_ProvideRefreshTokenScopeFactory(DIModule module, Provider<CoroutineScope> defaultScopeProvider) {
        this.module = module;
        this.defaultScopeProvider = defaultScopeProvider;
    }

    public CoroutineScope get() {
        return provideRefreshTokenScope(this.module, (CoroutineScope) this.defaultScopeProvider.get());
    }

    public static DIModule_ProvideRefreshTokenScopeFactory create(DIModule module, Provider<CoroutineScope> defaultScopeProvider) {
        return new DIModule_ProvideRefreshTokenScopeFactory(module, defaultScopeProvider);
    }

    public static CoroutineScope provideRefreshTokenScope(DIModule instance, CoroutineScope defaultScope) {
        return (CoroutineScope) Preconditions.checkNotNullFromProvides(instance.provideRefreshTokenScope(defaultScope));
    }
}
