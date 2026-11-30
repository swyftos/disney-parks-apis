package com.disney.hkdlcore.di.managers;

import com.disney.hkdlcore.couchbase.HKDLConfigInfoRepository;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.domain.StandardRemoteAssetsUseCase;
import com.disney.hkdlcore.domain.StoreTypeUseCase;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreManager_Factory implements dl0.e<HKDLCoreManager> {
    private final j<HKDLCommonResourceManager> commonResourceProvider;
    private final j<HKDLConfigInfoRepository> configInfoRepositoryProvider;
    private final j<MaintenanceUseCase> maintenanceUseCaseProvider;
    private final j<StandardRemoteAssetsUseCase> standardRemoteAssetsUseCaseProvider;
    private final j<StoreTypeUseCase> storeTypeUseCaseProvider;

    private HKDLCoreManager_Factory(j<HKDLCommonResourceManager> jVar, j<HKDLConfigInfoRepository> jVar2, j<MaintenanceUseCase> jVar3, j<StandardRemoteAssetsUseCase> jVar4, j<StoreTypeUseCase> jVar5) {
        this.commonResourceProvider = jVar;
        this.configInfoRepositoryProvider = jVar2;
        this.maintenanceUseCaseProvider = jVar3;
        this.standardRemoteAssetsUseCaseProvider = jVar4;
        this.storeTypeUseCaseProvider = jVar5;
    }

    public static HKDLCoreManager_Factory create(j<HKDLCommonResourceManager> jVar, j<HKDLConfigInfoRepository> jVar2, j<MaintenanceUseCase> jVar3, j<StandardRemoteAssetsUseCase> jVar4, j<StoreTypeUseCase> jVar5) {
        return new HKDLCoreManager_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static HKDLCoreManager newInstance(HKDLCommonResourceManager hKDLCommonResourceManager, HKDLConfigInfoRepository hKDLConfigInfoRepository, MaintenanceUseCase maintenanceUseCase, StandardRemoteAssetsUseCase standardRemoteAssetsUseCase, StoreTypeUseCase storeTypeUseCase) {
        return new HKDLCoreManager(hKDLCommonResourceManager, hKDLConfigInfoRepository, maintenanceUseCase, standardRemoteAssetsUseCase, storeTypeUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLCoreManager m320get() {
        return newInstance((HKDLCommonResourceManager) this.commonResourceProvider.get(), (HKDLConfigInfoRepository) this.configInfoRepositoryProvider.get(), (MaintenanceUseCase) this.maintenanceUseCaseProvider.get(), (StandardRemoteAssetsUseCase) this.standardRemoteAssetsUseCaseProvider.get(), (StoreTypeUseCase) this.storeTypeUseCaseProvider.get());
    }
}
