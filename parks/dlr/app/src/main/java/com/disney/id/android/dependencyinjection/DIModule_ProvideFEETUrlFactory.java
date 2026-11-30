package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.configuration.IdentityConfig;
import okhttp3.HttpUrl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideFEETUrlFactory implements e<HttpUrl> {
    private final j<IdentityConfig> identityConfigProvider;
    private final DIModule module;

    private DIModule_ProvideFEETUrlFactory(DIModule dIModule, j<IdentityConfig> jVar) {
        this.module = dIModule;
        this.identityConfigProvider = jVar;
    }

    public static DIModule_ProvideFEETUrlFactory create(DIModule dIModule, j<IdentityConfig> jVar) {
        return new DIModule_ProvideFEETUrlFactory(dIModule, jVar);
    }

    public static HttpUrl provideFEETUrl(DIModule dIModule, IdentityConfig identityConfig) {
        return (HttpUrl) i.e(dIModule.provideFEETUrl(identityConfig));
    }

    public HttpUrl get() {
        return provideFEETUrl(this.module, (IdentityConfig) this.identityConfigProvider.get());
    }
}
