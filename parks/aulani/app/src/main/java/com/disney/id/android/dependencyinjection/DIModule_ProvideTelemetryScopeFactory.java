package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.logging.Stumper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideTelemetryScopeFactory implements Factory<CoroutineScope> {
    private final Provider<CoroutineScope> defaultScopeProvider;
    private final DIModule module;
    private final Provider<Stumper> stumperProvider;

    private DIModule_ProvideTelemetryScopeFactory(DIModule module, Provider<Stumper> stumperProvider, Provider<CoroutineScope> defaultScopeProvider) {
        this.module = module;
        this.stumperProvider = stumperProvider;
        this.defaultScopeProvider = defaultScopeProvider;
    }

    public CoroutineScope get() {
        return provideTelemetryScope(this.module, (Stumper) this.stumperProvider.get(), (CoroutineScope) this.defaultScopeProvider.get());
    }

    public static DIModule_ProvideTelemetryScopeFactory create(DIModule module, Provider<Stumper> stumperProvider, Provider<CoroutineScope> defaultScopeProvider) {
        return new DIModule_ProvideTelemetryScopeFactory(module, stumperProvider, defaultScopeProvider);
    }

    public static CoroutineScope provideTelemetryScope(DIModule instance, Stumper stumper, CoroutineScope defaultScope) {
        return (CoroutineScope) Preconditions.checkNotNullFromProvides(instance.provideTelemetryScope(stumper, defaultScope));
    }
}
