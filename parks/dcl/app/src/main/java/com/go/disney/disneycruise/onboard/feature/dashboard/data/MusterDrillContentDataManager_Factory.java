package com.go.disney.disneycruise.onboard.feature.dashboard.data;

import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class MusterDrillContentDataManager_Factory implements Factory<MusterDrillContentDataManager> {
    private final Provider<ResourceProvider> resourceProvider;

    private MusterDrillContentDataManager_Factory(Provider<ResourceProvider> resourceProvider) {
        this.resourceProvider = resourceProvider;
    }

    @Override // javax.inject.Provider
    public MusterDrillContentDataManager get() {
        return newInstance(this.resourceProvider.get());
    }

    public static MusterDrillContentDataManager_Factory create(Provider<ResourceProvider> resourceProvider) {
        return new MusterDrillContentDataManager_Factory(resourceProvider);
    }

    public static MusterDrillContentDataManager newInstance(ResourceProvider resourceProvider) {
        return new MusterDrillContentDataManager(resourceProvider);
    }
}
