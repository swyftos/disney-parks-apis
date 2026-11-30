package com.disney.wdpro.eservices_ui.commons.business;

import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RoomDetailsApiClientImpl_Factory implements e<RoomDetailsApiClientImpl> {
    private final j<y> clientProvider;
    private final j<RoomDetailsEnvironment> environmentProvider;

    private RoomDetailsApiClientImpl_Factory(j<y> jVar, j<RoomDetailsEnvironment> jVar2) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static RoomDetailsApiClientImpl_Factory create(j<y> jVar, j<RoomDetailsEnvironment> jVar2) {
        return new RoomDetailsApiClientImpl_Factory(jVar, jVar2);
    }

    public static RoomDetailsApiClientImpl newInstance(y yVar, RoomDetailsEnvironment roomDetailsEnvironment) {
        return new RoomDetailsApiClientImpl(yVar, roomDetailsEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomDetailsApiClientImpl m15get() {
        return newInstance((y) this.clientProvider.get(), (RoomDetailsEnvironment) this.environmentProvider.get());
    }
}
