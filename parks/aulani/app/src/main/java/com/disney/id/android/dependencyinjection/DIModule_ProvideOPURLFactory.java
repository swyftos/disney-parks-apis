package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.configuration.IdentityConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideOPURLFactory implements Factory<String> {
    private final Provider<IdentityConfig> identityConfigProvider;
    private final DIModule module;

    private DIModule_ProvideOPURLFactory(DIModule module, Provider<IdentityConfig> identityConfigProvider) {
        this.module = module;
        this.identityConfigProvider = identityConfigProvider;
    }

    public String get() {
        return provideOPURL(this.module, (IdentityConfig) this.identityConfigProvider.get());
    }

    public static DIModule_ProvideOPURLFactory create(DIModule module, Provider<IdentityConfig> identityConfigProvider) {
        return new DIModule_ProvideOPURLFactory(module, identityConfigProvider);
    }

    public static String provideOPURL(DIModule instance, IdentityConfig identityConfig) {
        return (String) Preconditions.checkNotNullFromProvides(instance.provideOPURL(identityConfig));
    }
}
