package com.disney.wdpro.family_and_friends_ui.manager;

import com.disney.wdpro.friendsservices.business.ResetPinApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ResetPinManagerImpl_Factory implements e<ResetPinManagerImpl> {
    private final j<ResetPinApiClient> resetPinApiClientProvider;

    private ResetPinManagerImpl_Factory(j<ResetPinApiClient> jVar) {
        this.resetPinApiClientProvider = jVar;
    }

    public static ResetPinManagerImpl_Factory create(j<ResetPinApiClient> jVar) {
        return new ResetPinManagerImpl_Factory(jVar);
    }

    public static ResetPinManagerImpl newInstance(ResetPinApiClient resetPinApiClient) {
        return new ResetPinManagerImpl(resetPinApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResetPinManagerImpl m114get() {
        return newInstance((ResetPinApiClient) this.resetPinApiClientProvider.get());
    }
}
