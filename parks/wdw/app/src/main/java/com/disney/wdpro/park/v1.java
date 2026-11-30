package com.disney.wdpro.park;

import com.disney.wdpro.httpclient.BulkHttpApiClient;

/* JADX INFO: loaded from: classes22.dex */
public final class v1 implements jm0.e<BulkHttpApiClient> {
    private final jm0.j<com.disney.wdpro.httpclient.x> clientProvider;
    private final jm0.j<com.disney.wdpro.commons.j> envProvider;
    private final jm0.j<com.disney.wdpro.httpclient.l> httpClientProvider;
    private final n1 module;

    private v1(n1 n1Var, jm0.j<com.disney.wdpro.httpclient.x> jVar, jm0.j<com.disney.wdpro.httpclient.l> jVar2, jm0.j<com.disney.wdpro.commons.j> jVar3) {
        this.module = n1Var;
        this.clientProvider = jVar;
        this.httpClientProvider = jVar2;
        this.envProvider = jVar3;
    }

    public static v1 a(n1 n1Var, jm0.j<com.disney.wdpro.httpclient.x> jVar, jm0.j<com.disney.wdpro.httpclient.l> jVar2, jm0.j<com.disney.wdpro.commons.j> jVar3) {
        return new v1(n1Var, jVar, jVar2, jVar3);
    }

    public static BulkHttpApiClient c(n1 n1Var, com.disney.wdpro.httpclient.x xVar, com.disney.wdpro.httpclient.l lVar, com.disney.wdpro.commons.j jVar) {
        return (BulkHttpApiClient) jm0.i.e(n1Var.G(xVar, lVar, jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BulkHttpApiClient get() {
        return c(this.module, (com.disney.wdpro.httpclient.x) this.clientProvider.get(), (com.disney.wdpro.httpclient.l) this.httpClientProvider.get(), (com.disney.wdpro.commons.j) this.envProvider.get());
    }
}
