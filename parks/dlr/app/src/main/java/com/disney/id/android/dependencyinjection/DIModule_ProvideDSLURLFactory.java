package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.configuration.IdentityConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideDSLURLFactory implements e<String> {
    private final j<IdentityConfig> identityConfigProvider;
    private final DIModule module;

    private DIModule_ProvideDSLURLFactory(DIModule dIModule, j<IdentityConfig> jVar) {
        this.module = dIModule;
        this.identityConfigProvider = jVar;
    }

    public static DIModule_ProvideDSLURLFactory create(DIModule dIModule, j<IdentityConfig> jVar) {
        return new DIModule_ProvideDSLURLFactory(dIModule, jVar);
    }

    public static String provideDSLURL(DIModule dIModule, IdentityConfig identityConfig) {
        return (String) i.e(dIModule.provideDSLURL(identityConfig));
    }

    public String get() {
        return provideDSLURL(this.module, (IdentityConfig) this.identityConfigProvider.get());
    }
}
