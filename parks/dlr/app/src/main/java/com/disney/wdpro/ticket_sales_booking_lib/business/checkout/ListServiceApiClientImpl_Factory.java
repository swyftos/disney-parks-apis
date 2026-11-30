package com.disney.wdpro.ticket_sales_booking_lib.business.checkout;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ListServiceApiClientImpl_Factory implements e<ListServiceApiClientImpl> {
    private final j<o> crashHelperProvider;
    private final j<y> httpApiClientProvider;
    private final j<ServiceBaseUrlApiClient> serviceBaseUrlApiClientProvider;

    private ListServiceApiClientImpl_Factory(j<y> jVar, j<ServiceBaseUrlApiClient> jVar2, j<o> jVar3) {
        this.httpApiClientProvider = jVar;
        this.serviceBaseUrlApiClientProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static ListServiceApiClientImpl_Factory create(j<y> jVar, j<ServiceBaseUrlApiClient> jVar2, j<o> jVar3) {
        return new ListServiceApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ListServiceApiClientImpl newInstance(y yVar, ServiceBaseUrlApiClient serviceBaseUrlApiClient, o oVar) {
        return new ListServiceApiClientImpl(yVar, serviceBaseUrlApiClient, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ListServiceApiClientImpl m262get() {
        return newInstance((y) this.httpApiClientProvider.get(), (ServiceBaseUrlApiClient) this.serviceBaseUrlApiClientProvider.get(), (o) this.crashHelperProvider.get());
    }
}
