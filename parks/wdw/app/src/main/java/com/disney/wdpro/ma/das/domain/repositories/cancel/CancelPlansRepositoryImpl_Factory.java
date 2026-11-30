package com.disney.wdpro.ma.das.domain.repositories.cancel;

import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class CancelPlansRepositoryImpl_Factory implements e<CancelPlansRepositoryImpl> {
    private final j<DasVasApiClient> apiClientProvider;

    private CancelPlansRepositoryImpl_Factory(j<DasVasApiClient> jVar) {
        this.apiClientProvider = jVar;
    }

    public static CancelPlansRepositoryImpl_Factory create(j<DasVasApiClient> jVar) {
        return new CancelPlansRepositoryImpl_Factory(jVar);
    }

    public static CancelPlansRepositoryImpl newInstance(DasVasApiClient dasVasApiClient) {
        return new CancelPlansRepositoryImpl(dasVasApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelPlansRepositoryImpl m260get() {
        return newInstance((DasVasApiClient) this.apiClientProvider.get());
    }
}
