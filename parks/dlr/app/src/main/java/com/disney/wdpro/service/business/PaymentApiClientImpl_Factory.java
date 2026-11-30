package com.disney.wdpro.service.business;

import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.model.ProfileEnvironment;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class PaymentApiClientImpl_Factory implements tk0.e<PaymentApiClientImpl> {
    private final j<y> clientProvider;
    private final j<ProfileEnvironment> environmentProvider;

    private PaymentApiClientImpl_Factory(j<y> jVar, j<ProfileEnvironment> jVar2) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static PaymentApiClientImpl_Factory create(j<y> jVar, j<ProfileEnvironment> jVar2) {
        return new PaymentApiClientImpl_Factory(jVar, jVar2);
    }

    public static PaymentApiClientImpl newInstance(y yVar, ProfileEnvironment profileEnvironment) {
        return new PaymentApiClientImpl(yVar, profileEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentApiClientImpl m53get() {
        return newInstance((y) this.clientProvider.get(), (ProfileEnvironment) this.environmentProvider.get());
    }
}
