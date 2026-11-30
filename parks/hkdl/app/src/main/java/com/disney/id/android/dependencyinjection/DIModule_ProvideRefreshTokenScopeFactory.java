package com.disney.id.android.dependencyinjection;

import dl0.e;
import dl0.i;
import dl0.j;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideRefreshTokenScopeFactory implements e<p0> {
    private final j<p0> defaultScopeProvider;
    private final DIModule module;

    private DIModule_ProvideRefreshTokenScopeFactory(DIModule dIModule, j<p0> jVar) {
        this.module = dIModule;
        this.defaultScopeProvider = jVar;
    }

    public static DIModule_ProvideRefreshTokenScopeFactory create(DIModule dIModule, j<p0> jVar) {
        return new DIModule_ProvideRefreshTokenScopeFactory(dIModule, jVar);
    }

    public static p0 provideRefreshTokenScope(DIModule dIModule, p0 p0Var) {
        return (p0) i.e(dIModule.provideRefreshTokenScope(p0Var));
    }

    public p0 get() {
        return provideRefreshTokenScope(this.module, (p0) this.defaultScopeProvider.get());
    }
}
