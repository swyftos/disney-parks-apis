package com.disney.hkdlcore.di.managers;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.couchbase.HKDLConfigInfoRepository;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.domain.StandardRemoteAssetsUseCase;
import com.disney.hkdlcore.domain.StoreTypeUseCase;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/hkdlcore/di/managers/HKDLCoreManager;", C4Constants.LogDomain.DEFAULT, "commonResource", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "configInfoRepository", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;", "maintenanceUseCase", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "standardRemoteAssetsUseCase", "Lcom/disney/hkdlcore/domain/StandardRemoteAssetsUseCase;", "storeTypeUseCase", "Lcom/disney/hkdlcore/domain/StoreTypeUseCase;", "<init>", "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;Lcom/disney/hkdlcore/domain/MaintenanceUseCase;Lcom/disney/hkdlcore/domain/StandardRemoteAssetsUseCase;Lcom/disney/hkdlcore/domain/StoreTypeUseCase;)V", "getCommonResource", "()Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "getConfigInfoRepository", "()Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;", "getMaintenanceUseCase", "()Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "getStandardRemoteAssetsUseCase", "()Lcom/disney/hkdlcore/domain/StandardRemoteAssetsUseCase;", "getStoreTypeUseCase", "()Lcom/disney/hkdlcore/domain/StoreTypeUseCase;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLCoreManager {
    public static final int $stable = 8;
    private final HKDLCommonResourceManager commonResource;
    private final HKDLConfigInfoRepository configInfoRepository;
    private final MaintenanceUseCase maintenanceUseCase;
    private final StandardRemoteAssetsUseCase standardRemoteAssetsUseCase;
    private final StoreTypeUseCase storeTypeUseCase;

    @Inject
    public HKDLCoreManager(HKDLCommonResourceManager hKDLCommonResourceManager, HKDLConfigInfoRepository hKDLConfigInfoRepository, MaintenanceUseCase maintenanceUseCase, StandardRemoteAssetsUseCase standardRemoteAssetsUseCase, StoreTypeUseCase storeTypeUseCase) {
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResource");
        Intrinsics.checkNotNullParameter(hKDLConfigInfoRepository, "configInfoRepository");
        Intrinsics.checkNotNullParameter(maintenanceUseCase, "maintenanceUseCase");
        Intrinsics.checkNotNullParameter(standardRemoteAssetsUseCase, "standardRemoteAssetsUseCase");
        Intrinsics.checkNotNullParameter(storeTypeUseCase, "storeTypeUseCase");
        this.commonResource = hKDLCommonResourceManager;
        this.configInfoRepository = hKDLConfigInfoRepository;
        this.maintenanceUseCase = maintenanceUseCase;
        this.standardRemoteAssetsUseCase = standardRemoteAssetsUseCase;
        this.storeTypeUseCase = storeTypeUseCase;
    }

    public final HKDLCommonResourceManager getCommonResource() {
        return this.commonResource;
    }

    public final HKDLConfigInfoRepository getConfigInfoRepository() {
        return this.configInfoRepository;
    }

    public final MaintenanceUseCase getMaintenanceUseCase() {
        return this.maintenanceUseCase;
    }

    public final StandardRemoteAssetsUseCase getStandardRemoteAssetsUseCase() {
        return this.standardRemoteAssetsUseCase;
    }

    public final StoreTypeUseCase getStoreTypeUseCase() {
        return this.storeTypeUseCase;
    }
}
