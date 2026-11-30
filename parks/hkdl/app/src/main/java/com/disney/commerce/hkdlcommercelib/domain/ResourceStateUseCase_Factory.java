package com.disney.commerce.hkdlcommercelib.domain;

import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ResourceStateUseCase_Factory implements dl0.e<ResourceStateUseCase> {
    private final j<HKDLCommonResourceManager> commonResourceManagerProvider;

    private ResourceStateUseCase_Factory(j<HKDLCommonResourceManager> jVar) {
        this.commonResourceManagerProvider = jVar;
    }

    public static ResourceStateUseCase_Factory create(j<HKDLCommonResourceManager> jVar) {
        return new ResourceStateUseCase_Factory(jVar);
    }

    public static ResourceStateUseCase newInstance(HKDLCommonResourceManager hKDLCommonResourceManager) {
        return new ResourceStateUseCase(hKDLCommonResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResourceStateUseCase m121get() {
        return newInstance((HKDLCommonResourceManager) this.commonResourceManagerProvider.get());
    }
}
