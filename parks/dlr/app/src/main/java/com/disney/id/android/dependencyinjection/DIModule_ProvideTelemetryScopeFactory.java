package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.logging.Stumper;
import kotlinx.coroutines.p0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideTelemetryScopeFactory implements e<p0> {
    private final j<p0> defaultScopeProvider;
    private final DIModule module;
    private final j<Stumper> stumperProvider;

    private DIModule_ProvideTelemetryScopeFactory(DIModule dIModule, j<Stumper> jVar, j<p0> jVar2) {
        this.module = dIModule;
        this.stumperProvider = jVar;
        this.defaultScopeProvider = jVar2;
    }

    public static DIModule_ProvideTelemetryScopeFactory create(DIModule dIModule, j<Stumper> jVar, j<p0> jVar2) {
        return new DIModule_ProvideTelemetryScopeFactory(dIModule, jVar, jVar2);
    }

    public static p0 provideTelemetryScope(DIModule dIModule, Stumper stumper, p0 p0Var) {
        return (p0) i.e(dIModule.provideTelemetryScope(stumper, p0Var));
    }

    public p0 get() {
        return provideTelemetryScope(this.module, (Stumper) this.stumperProvider.get(), (p0) this.defaultScopeProvider.get());
    }
}
