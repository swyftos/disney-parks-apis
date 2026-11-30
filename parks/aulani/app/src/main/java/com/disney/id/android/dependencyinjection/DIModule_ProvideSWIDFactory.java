package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.swid.SWID;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideSWIDFactory implements Factory<SWID> {
    private final Provider<IdentityConfig> identityConfigProvider;
    private final DIModule module;

    private DIModule_ProvideSWIDFactory(DIModule module, Provider<IdentityConfig> identityConfigProvider) {
        this.module = module;
        this.identityConfigProvider = identityConfigProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SWID m364get() {
        return provideSWID(this.module, (IdentityConfig) this.identityConfigProvider.get());
    }

    public static DIModule_ProvideSWIDFactory create(DIModule module, Provider<IdentityConfig> identityConfigProvider) {
        return new DIModule_ProvideSWIDFactory(module, identityConfigProvider);
    }

    public static SWID provideSWID(DIModule instance, IdentityConfig identityConfig) {
        return (SWID) Preconditions.checkNotNullFromProvides(instance.provideSWID(identityConfig));
    }
}
