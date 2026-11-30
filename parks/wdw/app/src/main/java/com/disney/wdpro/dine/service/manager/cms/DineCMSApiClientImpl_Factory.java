package com.disney.wdpro.dine.service.manager.cms;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.business.DestinationCode;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DineCMSApiClientImpl_Factory implements e<DineCMSApiClientImpl> {
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<x> oAuthApiClientProvider;
    private final j<String> paymentsBaseUrlProvider;

    private DineCMSApiClientImpl_Factory(j<x> jVar, j<com.disney.wdpro.commons.j> jVar2, j<String> jVar3, j<DestinationCode> jVar4) {
        this.oAuthApiClientProvider = jVar;
        this.commonsEnvironmentProvider = jVar2;
        this.paymentsBaseUrlProvider = jVar3;
        this.destinationCodeProvider = jVar4;
    }

    public static DineCMSApiClientImpl_Factory create(j<x> jVar, j<com.disney.wdpro.commons.j> jVar2, j<String> jVar3, j<DestinationCode> jVar4) {
        return new DineCMSApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DineCMSApiClientImpl newInstance(x xVar, com.disney.wdpro.commons.j jVar, String str, DestinationCode destinationCode) {
        return new DineCMSApiClientImpl(xVar, jVar, str, destinationCode);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCMSApiClientImpl m549get() {
        return newInstance((x) this.oAuthApiClientProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (String) this.paymentsBaseUrlProvider.get(), (DestinationCode) this.destinationCodeProvider.get());
    }
}
