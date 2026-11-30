package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.logging.Stumper;
import dl0.e;
import dl0.i;
import dl0.j;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideSenderScopeFactory implements e<p0> {
    private final j<p0> defaultScopeProvider;
    private final DIModule module;
    private final j<Stumper> stumperProvider;

    private DIModule_ProvideSenderScopeFactory(DIModule dIModule, j<Stumper> jVar, j<p0> jVar2) {
        this.module = dIModule;
        this.stumperProvider = jVar;
        this.defaultScopeProvider = jVar2;
    }

    public static DIModule_ProvideSenderScopeFactory create(DIModule dIModule, j<Stumper> jVar, j<p0> jVar2) {
        return new DIModule_ProvideSenderScopeFactory(dIModule, jVar, jVar2);
    }

    public static p0 provideSenderScope(DIModule dIModule, Stumper stumper, p0 p0Var) {
        return (p0) i.e(dIModule.provideSenderScope(stumper, p0Var));
    }

    public p0 get() {
        return provideSenderScope(this.module, (Stumper) this.stumperProvider.get(), (p0) this.defaultScopeProvider.get());
    }
}
