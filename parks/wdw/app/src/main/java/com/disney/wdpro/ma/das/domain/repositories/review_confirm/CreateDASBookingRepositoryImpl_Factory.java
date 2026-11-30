package com.disney.wdpro.ma.das.domain.repositories.review_confirm;

import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class CreateDASBookingRepositoryImpl_Factory implements e<CreateDASBookingRepositoryImpl> {
    private final j<DasVasApiClient> apiClientProvider;

    private CreateDASBookingRepositoryImpl_Factory(j<DasVasApiClient> jVar) {
        this.apiClientProvider = jVar;
    }

    public static CreateDASBookingRepositoryImpl_Factory create(j<DasVasApiClient> jVar) {
        return new CreateDASBookingRepositoryImpl_Factory(jVar);
    }

    public static CreateDASBookingRepositoryImpl newInstance(DasVasApiClient dasVasApiClient) {
        return new CreateDASBookingRepositoryImpl(dasVasApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreateDASBookingRepositoryImpl m282get() {
        return newInstance((DasVasApiClient) this.apiClientProvider.get());
    }
}
