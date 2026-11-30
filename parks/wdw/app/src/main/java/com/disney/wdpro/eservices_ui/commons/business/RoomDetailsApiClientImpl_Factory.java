package com.disney.wdpro.eservices_ui.commons.business;

import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class RoomDetailsApiClientImpl_Factory implements e<RoomDetailsApiClientImpl> {
    private final j<x> clientProvider;
    private final j<RoomDetailsEnvironment> environmentProvider;

    private RoomDetailsApiClientImpl_Factory(j<x> jVar, j<RoomDetailsEnvironment> jVar2) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static RoomDetailsApiClientImpl_Factory create(j<x> jVar, j<RoomDetailsEnvironment> jVar2) {
        return new RoomDetailsApiClientImpl_Factory(jVar, jVar2);
    }

    public static RoomDetailsApiClientImpl newInstance(x xVar, RoomDetailsEnvironment roomDetailsEnvironment) {
        return new RoomDetailsApiClientImpl(xVar, roomDetailsEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomDetailsApiClientImpl m274get() {
        return newInstance((x) this.clientProvider.get(), (RoomDetailsEnvironment) this.environmentProvider.get());
    }
}
