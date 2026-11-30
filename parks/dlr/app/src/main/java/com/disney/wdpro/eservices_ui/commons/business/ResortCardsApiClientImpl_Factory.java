package com.disney.wdpro.eservices_ui.commons.business;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCardsApiClientImpl_Factory implements e<ResortCardsApiClientImpl> {
    private final j<y> clientProvider;
    private final j<a> disneyLocaleProvider;
    private final j<DTREnvironment> environmentProvider;

    private ResortCardsApiClientImpl_Factory(j<y> jVar, j<DTREnvironment> jVar2, j<a> jVar3) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
    }

    public static ResortCardsApiClientImpl_Factory create(j<y> jVar, j<DTREnvironment> jVar2, j<a> jVar3) {
        return new ResortCardsApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ResortCardsApiClientImpl newInstance(y yVar, DTREnvironment dTREnvironment, a aVar) {
        return new ResortCardsApiClientImpl(yVar, dTREnvironment, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortCardsApiClientImpl m14get() {
        return newInstance((y) this.clientProvider.get(), (DTREnvironment) this.environmentProvider.get(), (a) this.disneyLocaleProvider.get());
    }
}
