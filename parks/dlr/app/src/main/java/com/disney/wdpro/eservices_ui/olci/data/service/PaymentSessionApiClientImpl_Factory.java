package com.disney.wdpro.eservices_ui.olci.data.service;

import com.disney.wdpro.eservices_ui.commons.business.DTREnvironment;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class PaymentSessionApiClientImpl_Factory implements e<PaymentSessionApiClientImpl> {
    private final j<y> clientProvider;
    private final j<DTREnvironment> environmentProvider;

    private PaymentSessionApiClientImpl_Factory(j<y> jVar, j<DTREnvironment> jVar2) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static PaymentSessionApiClientImpl_Factory create(j<y> jVar, j<DTREnvironment> jVar2) {
        return new PaymentSessionApiClientImpl_Factory(jVar, jVar2);
    }

    public static PaymentSessionApiClientImpl newInstance(y yVar, DTREnvironment dTREnvironment) {
        return new PaymentSessionApiClientImpl(yVar, dTREnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentSessionApiClientImpl m189get() {
        return newInstance((y) this.clientProvider.get(), (DTREnvironment) this.environmentProvider.get());
    }
}
