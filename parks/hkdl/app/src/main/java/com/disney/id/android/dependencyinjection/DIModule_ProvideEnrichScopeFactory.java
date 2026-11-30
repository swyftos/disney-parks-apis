package com.disney.id.android.dependencyinjection;

import dl0.e;
import dl0.i;
import dl0.j;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideEnrichScopeFactory implements e<p0> {
    private final j<p0> defaultScopeProvider;
    private final DIModule module;

    private DIModule_ProvideEnrichScopeFactory(DIModule dIModule, j<p0> jVar) {
        this.module = dIModule;
        this.defaultScopeProvider = jVar;
    }

    public static DIModule_ProvideEnrichScopeFactory create(DIModule dIModule, j<p0> jVar) {
        return new DIModule_ProvideEnrichScopeFactory(dIModule, jVar);
    }

    public static p0 provideEnrichScope(DIModule dIModule, p0 p0Var) {
        return (p0) i.e(dIModule.provideEnrichScope(p0Var));
    }

    public p0 get() {
        return provideEnrichScope(this.module, (p0) this.defaultScopeProvider.get());
    }
}
