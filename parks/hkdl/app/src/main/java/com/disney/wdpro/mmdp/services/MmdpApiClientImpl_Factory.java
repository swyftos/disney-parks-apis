package com.disney.wdpro.mmdp.services;

import com.disney.wdpro.httpclient.y;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpApiClientImpl_Factory implements e<MmdpApiClientImpl> {
    private final j<y> apiClientProvider;
    private final j<MmdpEnvironment> environmentProvider;

    private MmdpApiClientImpl_Factory(j<y> jVar, j<MmdpEnvironment> jVar2) {
        this.apiClientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static MmdpApiClientImpl_Factory create(j<y> jVar, j<MmdpEnvironment> jVar2) {
        return new MmdpApiClientImpl_Factory(jVar, jVar2);
    }

    public static MmdpApiClientImpl newInstance(y yVar, MmdpEnvironment mmdpEnvironment) {
        return new MmdpApiClientImpl(yVar, mmdpEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpApiClientImpl m286get() {
        return newInstance((y) this.apiClientProvider.get(), (MmdpEnvironment) this.environmentProvider.get());
    }
}
