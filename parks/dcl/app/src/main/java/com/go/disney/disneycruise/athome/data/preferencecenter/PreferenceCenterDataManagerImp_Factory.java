package com.go.disney.disneycruise.athome.data.preferencecenter;

import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PreferenceCenterDataManagerImp_Factory implements Factory<PreferenceCenterDataManagerImp> {
    private final Provider<ResourceProvider> resourceProvider;

    private PreferenceCenterDataManagerImp_Factory(Provider<ResourceProvider> resourceProvider) {
        this.resourceProvider = resourceProvider;
    }

    @Override // javax.inject.Provider
    public PreferenceCenterDataManagerImp get() {
        return newInstance(this.resourceProvider.get());
    }

    public static PreferenceCenterDataManagerImp_Factory create(Provider<ResourceProvider> resourceProvider) {
        return new PreferenceCenterDataManagerImp_Factory(resourceProvider);
    }

    public static PreferenceCenterDataManagerImp newInstance(ResourceProvider resourceProvider) {
        return new PreferenceCenterDataManagerImp(resourceProvider);
    }
}
