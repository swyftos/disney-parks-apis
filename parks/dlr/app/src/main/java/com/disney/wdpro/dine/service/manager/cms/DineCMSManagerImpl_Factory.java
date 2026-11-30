package com.disney.wdpro.dine.service.manager.cms;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineCMSManagerImpl_Factory implements e<DineCMSManagerImpl> {
    private final j<DineCMSApiClient> dineCMSApiClientProvider;

    private DineCMSManagerImpl_Factory(j<DineCMSApiClient> jVar) {
        this.dineCMSApiClientProvider = jVar;
    }

    public static DineCMSManagerImpl_Factory create(j<DineCMSApiClient> jVar) {
        return new DineCMSManagerImpl_Factory(jVar);
    }

    public static DineCMSManagerImpl newInstance(DineCMSApiClient dineCMSApiClient) {
        return new DineCMSManagerImpl(dineCMSApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCMSManagerImpl m470get() {
        return newInstance((DineCMSApiClient) this.dineCMSApiClientProvider.get());
    }
}
