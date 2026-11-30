package com.disney.wdpro.eservices_ui.folio.data.service;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.folio.business.FolioEnvironment;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class FolioApiClientImpl_Factory implements e<FolioApiClientImpl> {
    private final j<x> clientProvider;
    private final j<a> disneyLocaleProvider;
    private final j<FolioEnvironment> environmentProvider;

    private FolioApiClientImpl_Factory(j<x> jVar, j<FolioEnvironment> jVar2, j<a> jVar3) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
    }

    public static FolioApiClientImpl_Factory create(j<x> jVar, j<FolioEnvironment> jVar2, j<a> jVar3) {
        return new FolioApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static FolioApiClientImpl newInstance(x xVar, FolioEnvironment folioEnvironment, a aVar) {
        return new FolioApiClientImpl(xVar, folioEnvironment, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioApiClientImpl m32get() {
        return newInstance((x) this.clientProvider.get(), (FolioEnvironment) this.environmentProvider.get(), (a) this.disneyLocaleProvider.get());
    }
}
