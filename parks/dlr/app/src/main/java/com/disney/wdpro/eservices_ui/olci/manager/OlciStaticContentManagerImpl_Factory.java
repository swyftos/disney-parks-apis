package com.disney.wdpro.eservices_ui.olci.manager;

import com.disney.wdpro.eservices_ui.olci.data.service.CheckInStaticContentApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class OlciStaticContentManagerImpl_Factory implements e<OlciStaticContentManagerImpl> {
    private final j<CheckInStaticContentApiClient> checkInStaticContentApiClientProvider;

    private OlciStaticContentManagerImpl_Factory(j<CheckInStaticContentApiClient> jVar) {
        this.checkInStaticContentApiClientProvider = jVar;
    }

    public static OlciStaticContentManagerImpl_Factory create(j<CheckInStaticContentApiClient> jVar) {
        return new OlciStaticContentManagerImpl_Factory(jVar);
    }

    public static OlciStaticContentManagerImpl newInstance(CheckInStaticContentApiClient checkInStaticContentApiClient) {
        return new OlciStaticContentManagerImpl(checkInStaticContentApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciStaticContentManagerImpl m248get() {
        return newInstance((CheckInStaticContentApiClient) this.checkInStaticContentApiClientProvider.get());
    }
}
