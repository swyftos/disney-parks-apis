package com.disney.wdpro.ticket_sales_booking_lib.business.checkout;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ServiceBaseUrlApiClient_Factory implements e<ServiceBaseUrlApiClient> {
    private final j<String> serviceBaseUrlProvider;

    private ServiceBaseUrlApiClient_Factory(j<String> jVar) {
        this.serviceBaseUrlProvider = jVar;
    }

    public static ServiceBaseUrlApiClient_Factory create(j<String> jVar) {
        return new ServiceBaseUrlApiClient_Factory(jVar);
    }

    public static ServiceBaseUrlApiClient newInstance(String str) {
        return new ServiceBaseUrlApiClient(str);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ServiceBaseUrlApiClient m263get() {
        return newInstance((String) this.serviceBaseUrlProvider.get());
    }
}
