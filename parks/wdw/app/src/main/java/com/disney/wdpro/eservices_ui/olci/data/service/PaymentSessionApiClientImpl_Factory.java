package com.disney.wdpro.eservices_ui.olci.data.service;

import com.disney.wdpro.eservices_ui.commons.business.DTREnvironment;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class PaymentSessionApiClientImpl_Factory implements e<PaymentSessionApiClientImpl> {
    private final j<x> clientProvider;
    private final j<DTREnvironment> environmentProvider;

    private PaymentSessionApiClientImpl_Factory(j<x> jVar, j<DTREnvironment> jVar2) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static PaymentSessionApiClientImpl_Factory create(j<x> jVar, j<DTREnvironment> jVar2) {
        return new PaymentSessionApiClientImpl_Factory(jVar, jVar2);
    }

    public static PaymentSessionApiClientImpl newInstance(x xVar, DTREnvironment dTREnvironment) {
        return new PaymentSessionApiClientImpl(xVar, dTREnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentSessionApiClientImpl m91get() {
        return newInstance((x) this.clientProvider.get(), (DTREnvironment) this.environmentProvider.get());
    }
}
