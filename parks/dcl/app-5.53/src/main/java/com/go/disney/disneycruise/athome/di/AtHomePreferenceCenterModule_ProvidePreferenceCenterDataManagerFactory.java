package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.data.preferencecenter.PreferenceCenterDataManager;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactory implements Factory<PreferenceCenterDataManager> {
    private final AtHomePreferenceCenterModule module;
    private final Provider<ResourceProvider> resourceProvider;

    private AtHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactory(AtHomePreferenceCenterModule module, Provider<ResourceProvider> resourceProvider) {
        this.module = module;
        this.resourceProvider = resourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreferenceCenterDataManager m299get() {
        return providePreferenceCenterDataManager(this.module, (ResourceProvider) this.resourceProvider.get());
    }

    public static AtHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactory create(AtHomePreferenceCenterModule module, Provider<ResourceProvider> resourceProvider) {
        return new AtHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactory(module, resourceProvider);
    }

    public static PreferenceCenterDataManager providePreferenceCenterDataManager(AtHomePreferenceCenterModule instance, ResourceProvider resourceProvider) {
        return (PreferenceCenterDataManager) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterDataManager(resourceProvider));
    }
}
