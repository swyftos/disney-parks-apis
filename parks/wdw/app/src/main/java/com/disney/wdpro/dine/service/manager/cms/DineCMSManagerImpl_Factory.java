package com.disney.wdpro.dine.service.manager.cms;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public DineCMSManagerImpl m550get() {
        return newInstance((DineCMSApiClient) this.dineCMSApiClientProvider.get());
    }
}
