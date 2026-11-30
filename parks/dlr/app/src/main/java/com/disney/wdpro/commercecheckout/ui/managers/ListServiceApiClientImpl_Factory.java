package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ListServiceApiClientImpl_Factory implements e<ListServiceApiClientImpl> {
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<o> crashHelperProvider;
    private final j<y> httpApiClientProvider;

    private ListServiceApiClientImpl_Factory(j<y> jVar, j<com.disney.wdpro.commons.j> jVar2, j<o> jVar3) {
        this.httpApiClientProvider = jVar;
        this.commonsEnvironmentProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static ListServiceApiClientImpl_Factory create(j<y> jVar, j<com.disney.wdpro.commons.j> jVar2, j<o> jVar3) {
        return new ListServiceApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ListServiceApiClientImpl newInstance(y yVar, com.disney.wdpro.commons.j jVar, o oVar) {
        return new ListServiceApiClientImpl(yVar, jVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ListServiceApiClientImpl m40get() {
        return newInstance((y) this.httpApiClientProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (o) this.crashHelperProvider.get());
    }
}
