package com.disney.commerce.hkdlcommercelib.repos.services;

import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceService_Factory implements e<CommerceService> {
    private final j<HKDLRetrofitManager> retrofitManagerProvider;

    private CommerceService_Factory(j<HKDLRetrofitManager> jVar) {
        this.retrofitManagerProvider = jVar;
    }

    public static CommerceService_Factory create(j<HKDLRetrofitManager> jVar) {
        return new CommerceService_Factory(jVar);
    }

    public static CommerceService newInstance(HKDLRetrofitManager hKDLRetrofitManager) {
        return new CommerceService(hKDLRetrofitManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceService m244get() {
        return newInstance((HKDLRetrofitManager) this.retrofitManagerProvider.get());
    }
}
