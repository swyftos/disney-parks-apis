package com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository;

import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueFeatureSettings;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler.VirtualQueueJobServiceHelper;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueCardIntroAnimationCache;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueDao;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class VirtualQueueRepository_Factory implements Factory<VirtualQueueRepository> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
    private final Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider;
    private final Provider<VirtualQueueCardIntroAnimationCache> virtualQueueCardIntroAnimationCacheProvider;
    private final Provider<VirtualQueueDao> virtualQueueDaoProvider;
    private final Provider<VirtualQueueFeatureSettings> virtualQueueFeatureSettingsProvider;
    private final Provider<VirtualQueueJobServiceHelper> vqJobServiceHelperProvider;

    private VirtualQueueRepository_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<VirtualQueueDao> virtualQueueDaoProvider, Provider<VirtualQueueJobServiceHelper> vqJobServiceHelperProvider, Provider<VirtualQueueFeatureSettings> virtualQueueFeatureSettingsProvider, Provider<VirtualQueueCardIntroAnimationCache> virtualQueueCardIntroAnimationCacheProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
        this.virtualQueueDaoProvider = virtualQueueDaoProvider;
        this.vqJobServiceHelperProvider = vqJobServiceHelperProvider;
        this.virtualQueueFeatureSettingsProvider = virtualQueueFeatureSettingsProvider;
        this.virtualQueueCardIntroAnimationCacheProvider = virtualQueueCardIntroAnimationCacheProvider;
        this.dclApplicationGlobalActionListenerProvider = dclApplicationGlobalActionListenerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueRepository m1478get() {
        return newInstance((AssemblyServiceApiClient) this.assemblyServiceApiClientProvider.get(), (VirtualQueueDao) this.virtualQueueDaoProvider.get(), (VirtualQueueJobServiceHelper) this.vqJobServiceHelperProvider.get(), (VirtualQueueFeatureSettings) this.virtualQueueFeatureSettingsProvider.get(), (VirtualQueueCardIntroAnimationCache) this.virtualQueueCardIntroAnimationCacheProvider.get(), (DclApplicationGlobalActionListener) this.dclApplicationGlobalActionListenerProvider.get());
    }

    public static VirtualQueueRepository_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<VirtualQueueDao> virtualQueueDaoProvider, Provider<VirtualQueueJobServiceHelper> vqJobServiceHelperProvider, Provider<VirtualQueueFeatureSettings> virtualQueueFeatureSettingsProvider, Provider<VirtualQueueCardIntroAnimationCache> virtualQueueCardIntroAnimationCacheProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider) {
        return new VirtualQueueRepository_Factory(assemblyServiceApiClientProvider, virtualQueueDaoProvider, vqJobServiceHelperProvider, virtualQueueFeatureSettingsProvider, virtualQueueCardIntroAnimationCacheProvider, dclApplicationGlobalActionListenerProvider);
    }

    public static VirtualQueueRepository newInstance(AssemblyServiceApiClient assemblyServiceApiClient, VirtualQueueDao virtualQueueDao, VirtualQueueJobServiceHelper vqJobServiceHelper, VirtualQueueFeatureSettings virtualQueueFeatureSettings, VirtualQueueCardIntroAnimationCache virtualQueueCardIntroAnimationCache, DclApplicationGlobalActionListener dclApplicationGlobalActionListener) {
        return new VirtualQueueRepository(assemblyServiceApiClient, virtualQueueDao, vqJobServiceHelper, virtualQueueFeatureSettings, virtualQueueCardIntroAnimationCache, dclApplicationGlobalActionListener);
    }
}
