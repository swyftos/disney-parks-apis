package com.disney.wdpro.service.business;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class PaymentApiClientImpl_Factory implements jm0.e<PaymentApiClientImpl> {
    private final j<x> clientProvider;
    private final j<ProfileEnvironment> environmentProvider;

    private PaymentApiClientImpl_Factory(j<x> jVar, j<ProfileEnvironment> jVar2) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static PaymentApiClientImpl_Factory create(j<x> jVar, j<ProfileEnvironment> jVar2) {
        return new PaymentApiClientImpl_Factory(jVar, jVar2);
    }

    public static PaymentApiClientImpl newInstance(x xVar, ProfileEnvironment profileEnvironment) {
        return new PaymentApiClientImpl(xVar, profileEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentApiClientImpl m287get() {
        return newInstance((x) this.clientProvider.get(), (ProfileEnvironment) this.environmentProvider.get());
    }
}
