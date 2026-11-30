package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.data.preferencecenter.PreferenceCenterDataManager;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactory implements Factory<PreferenceCenterDataManager> {
    private final AtHomePreferenceCenterModule module;
    private final Provider<ResourceProvider> resourceProvider;

    private AtHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactory(AtHomePreferenceCenterModule module, Provider<ResourceProvider> resourceProvider) {
        this.module = module;
        this.resourceProvider = resourceProvider;
    }

    @Override // javax.inject.Provider
    public PreferenceCenterDataManager get() {
        return providePreferenceCenterDataManager(this.module, this.resourceProvider.get());
    }

    public static AtHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactory create(AtHomePreferenceCenterModule module, Provider<ResourceProvider> resourceProvider) {
        return new AtHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactory(module, resourceProvider);
    }

    public static PreferenceCenterDataManager providePreferenceCenterDataManager(AtHomePreferenceCenterModule instance, ResourceProvider resourceProvider) {
        return (PreferenceCenterDataManager) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterDataManager(resourceProvider));
    }
}
