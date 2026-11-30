package com.disney.wdpro.eservices_ui.commons.data.repository;

import com.disney.wdpro.eservices_ui.commons.data.service.CheckoutApiClient;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CheckoutRepositoryImpl_Factory implements e<CheckoutRepositoryImpl> {
    private final j<CheckoutApiClient> checkoutApiClientProvider;
    private final j<Executor> executorProvider;

    private CheckoutRepositoryImpl_Factory(j<CheckoutApiClient> jVar, j<Executor> jVar2) {
        this.checkoutApiClientProvider = jVar;
        this.executorProvider = jVar2;
    }

    public static CheckoutRepositoryImpl_Factory create(j<CheckoutApiClient> jVar, j<Executor> jVar2) {
        return new CheckoutRepositoryImpl_Factory(jVar, jVar2);
    }

    public static CheckoutRepositoryImpl newInstance(CheckoutApiClient checkoutApiClient, Executor executor) {
        return new CheckoutRepositoryImpl(checkoutApiClient, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutRepositoryImpl m26get() {
        return newInstance((CheckoutApiClient) this.checkoutApiClientProvider.get(), (Executor) this.executorProvider.get());
    }
}
