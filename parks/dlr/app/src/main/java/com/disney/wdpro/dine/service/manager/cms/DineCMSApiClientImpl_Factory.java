package com.disney.wdpro.dine.service.manager.cms;

import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineCMSApiClientImpl_Factory implements e<DineCMSApiClientImpl> {
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<String> paymentsBaseUrlProvider;

    private DineCMSApiClientImpl_Factory(j<y> jVar, j<com.disney.wdpro.commons.j> jVar2, j<String> jVar3, j<DestinationCode> jVar4) {
        this.oAuthApiClientProvider = jVar;
        this.commonsEnvironmentProvider = jVar2;
        this.paymentsBaseUrlProvider = jVar3;
        this.destinationCodeProvider = jVar4;
    }

    public static DineCMSApiClientImpl_Factory create(j<y> jVar, j<com.disney.wdpro.commons.j> jVar2, j<String> jVar3, j<DestinationCode> jVar4) {
        return new DineCMSApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DineCMSApiClientImpl newInstance(y yVar, com.disney.wdpro.commons.j jVar, String str, DestinationCode destinationCode) {
        return new DineCMSApiClientImpl(yVar, jVar, str, destinationCode);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCMSApiClientImpl m469get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (String) this.paymentsBaseUrlProvider.get(), (DestinationCode) this.destinationCodeProvider.get());
    }
}
