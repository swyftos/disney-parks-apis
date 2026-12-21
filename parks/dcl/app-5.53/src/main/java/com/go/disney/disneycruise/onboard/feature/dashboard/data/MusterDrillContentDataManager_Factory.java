package com.go.disney.disneycruise.onboard.feature.dashboard.data;

import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class MusterDrillContentDataManager_Factory implements Factory<MusterDrillContentDataManager> {
    private final Provider<ResourceProvider> resourceProvider;

    private MusterDrillContentDataManager_Factory(Provider<ResourceProvider> resourceProvider) {
        this.resourceProvider = resourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MusterDrillContentDataManager m1431get() {
        return newInstance((ResourceProvider) this.resourceProvider.get());
    }

    public static MusterDrillContentDataManager_Factory create(Provider<ResourceProvider> resourceProvider) {
        return new MusterDrillContentDataManager_Factory(resourceProvider);
    }

    public static MusterDrillContentDataManager newInstance(ResourceProvider resourceProvider) {
        return new MusterDrillContentDataManager(resourceProvider);
    }
}
