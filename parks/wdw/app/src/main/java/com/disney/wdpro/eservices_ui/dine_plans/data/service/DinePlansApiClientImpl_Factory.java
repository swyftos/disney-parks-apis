package com.disney.wdpro.eservices_ui.dine_plans.data.service;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.dine_plans.business.DinePlansEnvironment;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class DinePlansApiClientImpl_Factory implements e<DinePlansApiClientImpl> {
    private final j<x> clientProvider;
    private final j<a> disneyLocaleProvider;
    private final j<DinePlansEnvironment> environmentProvider;

    private DinePlansApiClientImpl_Factory(j<x> jVar, j<DinePlansEnvironment> jVar2, j<a> jVar3) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
    }

    public static DinePlansApiClientImpl_Factory create(j<x> jVar, j<DinePlansEnvironment> jVar2, j<a> jVar3) {
        return new DinePlansApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DinePlansApiClientImpl newInstance(x xVar, DinePlansEnvironment dinePlansEnvironment, a aVar) {
        return new DinePlansApiClientImpl(xVar, dinePlansEnvironment, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlansApiClientImpl m4get() {
        return newInstance((x) this.clientProvider.get(), (DinePlansEnvironment) this.environmentProvider.get(), (a) this.disneyLocaleProvider.get());
    }
}
