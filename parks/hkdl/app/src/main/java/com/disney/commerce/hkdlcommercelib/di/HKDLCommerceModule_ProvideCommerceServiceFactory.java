package com.disney.commerce.hkdlcommercelib.di;

import com.disney.commerce.hkdlcommercelib.repos.services.CommerceService;
import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCommerceModule_ProvideCommerceServiceFactory implements e<CommerceService> {
    private final HKDLCommerceModule module;
    private final j<HKDLRetrofitManager> retrofitManagerProvider;

    private HKDLCommerceModule_ProvideCommerceServiceFactory(HKDLCommerceModule hKDLCommerceModule, j<HKDLRetrofitManager> jVar) {
        this.module = hKDLCommerceModule;
        this.retrofitManagerProvider = jVar;
    }

    public static HKDLCommerceModule_ProvideCommerceServiceFactory create(HKDLCommerceModule hKDLCommerceModule, j<HKDLRetrofitManager> jVar) {
        return new HKDLCommerceModule_ProvideCommerceServiceFactory(hKDLCommerceModule, jVar);
    }

    public static CommerceService provideCommerceService(HKDLCommerceModule hKDLCommerceModule, HKDLRetrofitManager hKDLRetrofitManager) {
        return (CommerceService) i.e(hKDLCommerceModule.provideCommerceService(hKDLRetrofitManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceService m103get() {
        return provideCommerceService(this.module, (HKDLRetrofitManager) this.retrofitManagerProvider.get());
    }
}
