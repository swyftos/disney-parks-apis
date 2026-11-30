package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.managers.ListServiceApiClient;
import com.disney.wdpro.commercecheckout.ui.managers.ListServiceApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideListServiceApiClientFactory implements e<ListServiceApiClient> {
    private final j<ListServiceApiClientImpl> listServiceApiClientProvider;
    private final CheckoutActivityModule module;

    private CheckoutActivityModule_ProvideListServiceApiClientFactory(CheckoutActivityModule checkoutActivityModule, j<ListServiceApiClientImpl> jVar) {
        this.module = checkoutActivityModule;
        this.listServiceApiClientProvider = jVar;
    }

    public static CheckoutActivityModule_ProvideListServiceApiClientFactory create(CheckoutActivityModule checkoutActivityModule, j<ListServiceApiClientImpl> jVar) {
        return new CheckoutActivityModule_ProvideListServiceApiClientFactory(checkoutActivityModule, jVar);
    }

    public static ListServiceApiClient provideListServiceApiClient(CheckoutActivityModule checkoutActivityModule, ListServiceApiClientImpl listServiceApiClientImpl) {
        return (ListServiceApiClient) i.e(checkoutActivityModule.provideListServiceApiClient(listServiceApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ListServiceApiClient m17get() {
        return provideListServiceApiClient(this.module, (ListServiceApiClientImpl) this.listServiceApiClientProvider.get());
    }
}
