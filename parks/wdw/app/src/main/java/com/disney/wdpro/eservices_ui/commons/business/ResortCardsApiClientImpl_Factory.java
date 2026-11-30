package com.disney.wdpro.eservices_ui.commons.business;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class ResortCardsApiClientImpl_Factory implements e<ResortCardsApiClientImpl> {
    private final j<x> clientProvider;
    private final j<a> disneyLocaleProvider;
    private final j<DTREnvironment> environmentProvider;

    private ResortCardsApiClientImpl_Factory(j<x> jVar, j<DTREnvironment> jVar2, j<a> jVar3) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
    }

    public static ResortCardsApiClientImpl_Factory create(j<x> jVar, j<DTREnvironment> jVar2, j<a> jVar3) {
        return new ResortCardsApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ResortCardsApiClientImpl newInstance(x xVar, DTREnvironment dTREnvironment, a aVar) {
        return new ResortCardsApiClientImpl(xVar, dTREnvironment, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortCardsApiClientImpl m273get() {
        return newInstance((x) this.clientProvider.get(), (DTREnvironment) this.environmentProvider.get(), (a) this.disneyLocaleProvider.get());
    }
}
