package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.network.UnauthorizedHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclNetworkModule_ProvideUnauthorizedHelperFactory implements Factory<UnauthorizedHelper> {
    private final DclNetworkModule module;

    private DclNetworkModule_ProvideUnauthorizedHelperFactory(DclNetworkModule dclNetworkModule) {
        this.module = dclNetworkModule;
    }

    @Override // javax.inject.Provider
    public UnauthorizedHelper get() {
        return provideUnauthorizedHelper(this.module);
    }

    public static DclNetworkModule_ProvideUnauthorizedHelperFactory create(DclNetworkModule dclNetworkModule) {
        return new DclNetworkModule_ProvideUnauthorizedHelperFactory(dclNetworkModule);
    }

    public static UnauthorizedHelper provideUnauthorizedHelper(DclNetworkModule dclNetworkModule) {
        return (UnauthorizedHelper) Preconditions.checkNotNullFromProvides(dclNetworkModule.getUnauthorizedHelper());
    }
}
