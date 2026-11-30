package com.disney.hkdlcore.di;

import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import com.disney.hkdlcore.services.CommonResourceService;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreModule_ProvideCommonResourceServiceFactory implements e<CommonResourceService> {
    private final HKDLCoreModule module;
    private final j<HKDLRetrofitManager> retrofitProvider;

    private HKDLCoreModule_ProvideCommonResourceServiceFactory(HKDLCoreModule hKDLCoreModule, j<HKDLRetrofitManager> jVar) {
        this.module = hKDLCoreModule;
        this.retrofitProvider = jVar;
    }

    public static HKDLCoreModule_ProvideCommonResourceServiceFactory create(HKDLCoreModule hKDLCoreModule, j<HKDLRetrofitManager> jVar) {
        return new HKDLCoreModule_ProvideCommonResourceServiceFactory(hKDLCoreModule, jVar);
    }

    public static CommonResourceService provideCommonResourceService(HKDLCoreModule hKDLCoreModule, HKDLRetrofitManager hKDLRetrofitManager) {
        return (CommonResourceService) i.e(hKDLCoreModule.provideCommonResourceService(hKDLRetrofitManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommonResourceService m302get() {
        return provideCommonResourceService(this.module, (HKDLRetrofitManager) this.retrofitProvider.get());
    }
}
