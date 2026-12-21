package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ResourceProviderImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideResourceProviderFactory implements Factory<ResourceProvider> {
    private final DclCommonsModule module;
    private final Provider<ResourceProviderImpl> resourceProvider;

    private DclCommonsModule_ProvideResourceProviderFactory(DclCommonsModule dclCommonsModule, Provider<ResourceProviderImpl> provider) {
        this.module = dclCommonsModule;
        this.resourceProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResourceProvider m1088get() {
        return provideResourceProvider(this.module, (ResourceProviderImpl) this.resourceProvider.get());
    }

    public static DclCommonsModule_ProvideResourceProviderFactory create(DclCommonsModule dclCommonsModule, Provider<ResourceProviderImpl> provider) {
        return new DclCommonsModule_ProvideResourceProviderFactory(dclCommonsModule, provider);
    }

    public static ResourceProvider provideResourceProvider(DclCommonsModule dclCommonsModule, ResourceProviderImpl resourceProviderImpl) {
        return (ResourceProvider) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideResourceProvider(resourceProviderImpl));
    }
}
