package com.disney.wdpro.eservices_ui.olci.data.service;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.commons.business.DTREnvironment;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RoomCheckInApiClientImpl_Factory implements e<RoomCheckInApiClientImpl> {
    private final j<y> clientProvider;
    private final j<a> disneyLocaleProvider;
    private final j<DTREnvironment> environmentProvider;

    private RoomCheckInApiClientImpl_Factory(j<y> jVar, j<DTREnvironment> jVar2, j<a> jVar3) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
    }

    public static RoomCheckInApiClientImpl_Factory create(j<y> jVar, j<DTREnvironment> jVar2, j<a> jVar3) {
        return new RoomCheckInApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static RoomCheckInApiClientImpl newInstance(y yVar, DTREnvironment dTREnvironment, a aVar) {
        return new RoomCheckInApiClientImpl(yVar, dTREnvironment, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomCheckInApiClientImpl m190get() {
        return newInstance((y) this.clientProvider.get(), (DTREnvironment) this.environmentProvider.get(), (a) this.disneyLocaleProvider.get());
    }
}
