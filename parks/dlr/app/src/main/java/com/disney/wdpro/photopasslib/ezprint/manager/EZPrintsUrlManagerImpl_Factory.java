package com.disney.wdpro.photopasslib.ezprint.manager;

import com.disney.wdpro.photopass.services.apiclient.EZPrintsUrlApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class EZPrintsUrlManagerImpl_Factory implements e<EZPrintsUrlManagerImpl> {
    private final j<EZPrintsUrlApiClient> apiClientProvider;

    private EZPrintsUrlManagerImpl_Factory(j<EZPrintsUrlApiClient> jVar) {
        this.apiClientProvider = jVar;
    }

    public static EZPrintsUrlManagerImpl_Factory create(j<EZPrintsUrlApiClient> jVar) {
        return new EZPrintsUrlManagerImpl_Factory(jVar);
    }

    public static EZPrintsUrlManagerImpl newInstance(EZPrintsUrlApiClient eZPrintsUrlApiClient) {
        return new EZPrintsUrlManagerImpl(eZPrintsUrlApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EZPrintsUrlManagerImpl m220get() {
        return newInstance((EZPrintsUrlApiClient) this.apiClientProvider.get());
    }
}
