package com.go.disney.disneycruise.athome.data.preferencecenter;

import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PreferenceCenterDataManagerImp_Factory implements Factory<PreferenceCenterDataManagerImp> {
    private final Provider<ResourceProvider> resourceProvider;

    private PreferenceCenterDataManagerImp_Factory(Provider<ResourceProvider> resourceProvider) {
        this.resourceProvider = resourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreferenceCenterDataManagerImp m233get() {
        return newInstance((ResourceProvider) this.resourceProvider.get());
    }

    public static PreferenceCenterDataManagerImp_Factory create(Provider<ResourceProvider> resourceProvider) {
        return new PreferenceCenterDataManagerImp_Factory(resourceProvider);
    }

    public static PreferenceCenterDataManagerImp newInstance(ResourceProvider resourceProvider) {
        return new PreferenceCenterDataManagerImp(resourceProvider);
    }
}
