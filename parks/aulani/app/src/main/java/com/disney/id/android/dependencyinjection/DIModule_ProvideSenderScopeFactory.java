package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.logging.Stumper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideSenderScopeFactory implements Factory<CoroutineScope> {
    private final Provider<CoroutineScope> defaultScopeProvider;
    private final DIModule module;
    private final Provider<Stumper> stumperProvider;

    private DIModule_ProvideSenderScopeFactory(DIModule module, Provider<Stumper> stumperProvider, Provider<CoroutineScope> defaultScopeProvider) {
        this.module = module;
        this.stumperProvider = stumperProvider;
        this.defaultScopeProvider = defaultScopeProvider;
    }

    public CoroutineScope get() {
        return provideSenderScope(this.module, (Stumper) this.stumperProvider.get(), (CoroutineScope) this.defaultScopeProvider.get());
    }

    public static DIModule_ProvideSenderScopeFactory create(DIModule module, Provider<Stumper> stumperProvider, Provider<CoroutineScope> defaultScopeProvider) {
        return new DIModule_ProvideSenderScopeFactory(module, stumperProvider, defaultScopeProvider);
    }

    public static CoroutineScope provideSenderScope(DIModule instance, Stumper stumper, CoroutineScope defaultScope) {
        return (CoroutineScope) Preconditions.checkNotNullFromProvides(instance.provideSenderScope(stumper, defaultScope));
    }
}
