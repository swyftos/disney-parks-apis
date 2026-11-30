package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.configuration.IdentityConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideFEETUrlFactory implements Factory<HttpUrl> {
    private final Provider<IdentityConfig> identityConfigProvider;
    private final DIModule module;

    private DIModule_ProvideFEETUrlFactory(DIModule module, Provider<IdentityConfig> identityConfigProvider) {
        this.module = module;
        this.identityConfigProvider = identityConfigProvider;
    }

    public HttpUrl get() {
        return provideFEETUrl(this.module, (IdentityConfig) this.identityConfigProvider.get());
    }

    public static DIModule_ProvideFEETUrlFactory create(DIModule module, Provider<IdentityConfig> identityConfigProvider) {
        return new DIModule_ProvideFEETUrlFactory(module, identityConfigProvider);
    }

    public static HttpUrl provideFEETUrl(DIModule instance, IdentityConfig identityConfig) {
        return (HttpUrl) Preconditions.checkNotNullFromProvides(instance.provideFEETUrl(identityConfig));
    }
}
