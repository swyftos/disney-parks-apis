package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DirtyWordCheckManagerImpl_Factory implements e<DirtyWordCheckManagerImpl> {
    private final j<o> crashHelperProvider;
    private final j<ListServiceApiClient> listServiceApiClientProvider;

    private DirtyWordCheckManagerImpl_Factory(j<ListServiceApiClient> jVar, j<o> jVar2) {
        this.listServiceApiClientProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static DirtyWordCheckManagerImpl_Factory create(j<ListServiceApiClient> jVar, j<o> jVar2) {
        return new DirtyWordCheckManagerImpl_Factory(jVar, jVar2);
    }

    public static DirtyWordCheckManagerImpl newInstance(ListServiceApiClient listServiceApiClient, o oVar) {
        return new DirtyWordCheckManagerImpl(listServiceApiClient, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DirtyWordCheckManagerImpl m35get() {
        return newInstance((ListServiceApiClient) this.listServiceApiClientProvider.get(), (o) this.crashHelperProvider.get());
    }
}
