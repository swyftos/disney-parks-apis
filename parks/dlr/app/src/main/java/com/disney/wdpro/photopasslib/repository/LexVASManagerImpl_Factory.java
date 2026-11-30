package com.disney.wdpro.photopasslib.repository;

import com.disney.wdpro.photopass.services.apiclient.LexVASApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class LexVASManagerImpl_Factory implements e<LexVASManagerImpl> {
    private final j<LexVASApiClient> lexVASApiClientProvider;

    private LexVASManagerImpl_Factory(j<LexVASApiClient> jVar) {
        this.lexVASApiClientProvider = jVar;
    }

    public static LexVASManagerImpl_Factory create(j<LexVASApiClient> jVar) {
        return new LexVASManagerImpl_Factory(jVar);
    }

    public static LexVASManagerImpl newInstance(LexVASApiClient lexVASApiClient) {
        return new LexVASManagerImpl(lexVASApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LexVASManagerImpl m404get() {
        return newInstance((LexVASApiClient) this.lexVASApiClientProvider.get());
    }
}
