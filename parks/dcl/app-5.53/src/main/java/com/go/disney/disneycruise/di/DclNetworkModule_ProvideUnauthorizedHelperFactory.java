package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.network.UnauthorizedHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclNetworkModule_ProvideUnauthorizedHelperFactory implements Factory<UnauthorizedHelper> {
    private final DclNetworkModule module;

    private DclNetworkModule_ProvideUnauthorizedHelperFactory(DclNetworkModule dclNetworkModule) {
        this.module = dclNetworkModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UnauthorizedHelper m1094get() {
        return provideUnauthorizedHelper(this.module);
    }

    public static DclNetworkModule_ProvideUnauthorizedHelperFactory create(DclNetworkModule dclNetworkModule) {
        return new DclNetworkModule_ProvideUnauthorizedHelperFactory(dclNetworkModule);
    }

    public static UnauthorizedHelper provideUnauthorizedHelper(DclNetworkModule dclNetworkModule) {
        return (UnauthorizedHelper) Preconditions.checkNotNullFromProvides(dclNetworkModule.getUnauthorizedHelper());
    }
}
