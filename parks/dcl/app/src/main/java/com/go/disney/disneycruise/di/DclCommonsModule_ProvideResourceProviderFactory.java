package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ResourceProviderImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideResourceProviderFactory implements Factory<ResourceProvider> {
    private final DclCommonsModule module;
    private final Provider<ResourceProviderImpl> resourceProvider;

    private DclCommonsModule_ProvideResourceProviderFactory(DclCommonsModule dclCommonsModule, Provider<ResourceProviderImpl> provider) {
        this.module = dclCommonsModule;
        this.resourceProvider = provider;
    }

    @Override // javax.inject.Provider
    public ResourceProvider get() {
        return provideResourceProvider(this.module, this.resourceProvider.get());
    }

    public static DclCommonsModule_ProvideResourceProviderFactory create(DclCommonsModule dclCommonsModule, Provider<ResourceProviderImpl> provider) {
        return new DclCommonsModule_ProvideResourceProviderFactory(dclCommonsModule, provider);
    }

    public static ResourceProvider provideResourceProvider(DclCommonsModule dclCommonsModule, ResourceProviderImpl resourceProviderImpl) {
        return (ResourceProvider) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideResourceProvider(resourceProviderImpl));
    }
}
