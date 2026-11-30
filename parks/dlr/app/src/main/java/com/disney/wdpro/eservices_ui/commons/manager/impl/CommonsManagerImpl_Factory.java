package com.disney.wdpro.eservices_ui.commons.manager.impl;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClient;
import com.disney.wdpro.facilityui.manager.k;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CommonsManagerImpl_Factory implements e<CommonsManagerImpl> {
    private final j<Context> contextProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<k> facilityTypeContainerProvider;
    private final j<RoomDetailsApiClient> roomDetailsApiClientProvider;

    private CommonsManagerImpl_Factory(j<RoomDetailsApiClient> jVar, j<l> jVar2, j<k> jVar3, j<Context> jVar4) {
        this.roomDetailsApiClientProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.facilityTypeContainerProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static CommonsManagerImpl_Factory create(j<RoomDetailsApiClient> jVar, j<l> jVar2, j<k> jVar3, j<Context> jVar4) {
        return new CommonsManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static CommonsManagerImpl newInstance(RoomDetailsApiClient roomDetailsApiClient, l lVar, k kVar, Context context) {
        return new CommonsManagerImpl(roomDetailsApiClient, lVar, kVar, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommonsManagerImpl m37get() {
        return newInstance((RoomDetailsApiClient) this.roomDetailsApiClientProvider.get(), (l) this.facilityRepositoryProvider.get(), (k) this.facilityTypeContainerProvider.get(), (Context) this.contextProvider.get());
    }
}
