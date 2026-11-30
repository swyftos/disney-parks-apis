package com.disney.wdpro.eservices_ui.commons.manager.impl;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClient;
import jm0.e;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes36.dex */
public final class CommonsManagerImpl_Factory implements e<CommonsManagerImpl> {
    private final j<Context> contextProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;
    private final j<RoomDetailsApiClient> roomDetailsApiClientProvider;

    private CommonsManagerImpl_Factory(j<RoomDetailsApiClient> jVar, j<m> jVar2, j<com.disney.wdpro.facilityui.manager.m> jVar3, j<Context> jVar4) {
        this.roomDetailsApiClientProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.facilityTypeContainerProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static CommonsManagerImpl_Factory create(j<RoomDetailsApiClient> jVar, j<m> jVar2, j<com.disney.wdpro.facilityui.manager.m> jVar3, j<Context> jVar4) {
        return new CommonsManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static CommonsManagerImpl newInstance(RoomDetailsApiClient roomDetailsApiClient, m mVar, com.disney.wdpro.facilityui.manager.m mVar2, Context context) {
        return new CommonsManagerImpl(roomDetailsApiClient, mVar, mVar2, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommonsManagerImpl m296get() {
        return newInstance((RoomDetailsApiClient) this.roomDetailsApiClientProvider.get(), (m) this.facilityRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.m) this.facilityTypeContainerProvider.get(), (Context) this.contextProvider.get());
    }
}
