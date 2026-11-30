package com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class SelfEncodeApiClientImpl_Factory implements e<SelfEncodeApiClientImpl> {
    private final j<x> clientProvider;
    private final j<a> disneyLocaleProvider;
    private final j<y70.a> selfEncodeEnvironmentProvider;

    private SelfEncodeApiClientImpl_Factory(j<x> jVar, j<y70.a> jVar2, j<a> jVar3) {
        this.clientProvider = jVar;
        this.selfEncodeEnvironmentProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
    }

    public static SelfEncodeApiClientImpl_Factory create(j<x> jVar, j<y70.a> jVar2, j<a> jVar3) {
        return new SelfEncodeApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static SelfEncodeApiClientImpl newInstance(x xVar, y70.a aVar, a aVar2) {
        return new SelfEncodeApiClientImpl(xVar, aVar, aVar2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelfEncodeApiClientImpl m353get() {
        return newInstance((x) this.clientProvider.get(), (y70.a) this.selfEncodeEnvironmentProvider.get(), (a) this.disneyLocaleProvider.get());
    }
}
