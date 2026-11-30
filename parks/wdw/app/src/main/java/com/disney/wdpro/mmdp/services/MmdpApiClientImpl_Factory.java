package com.disney.wdpro.mmdp.services;

import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes21.dex */
public final class MmdpApiClientImpl_Factory implements e<MmdpApiClientImpl> {
    private final j<x> apiClientProvider;
    private final j<MmdpEnvironment> environmentProvider;

    private MmdpApiClientImpl_Factory(j<x> jVar, j<MmdpEnvironment> jVar2) {
        this.apiClientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static MmdpApiClientImpl_Factory create(j<x> jVar, j<MmdpEnvironment> jVar2) {
        return new MmdpApiClientImpl_Factory(jVar, jVar2);
    }

    public static MmdpApiClientImpl newInstance(x xVar, MmdpEnvironment mmdpEnvironment) {
        return new MmdpApiClientImpl(xVar, mmdpEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpApiClientImpl m286get() {
        return newInstance((x) this.apiClientProvider.get(), (MmdpEnvironment) this.environmentProvider.get());
    }
}
