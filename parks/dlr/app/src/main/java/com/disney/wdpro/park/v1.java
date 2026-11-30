package com.disney.wdpro.park;

import com.disney.wdpro.httpclient.BulkHttpApiClient;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class v1 implements tk0.e<BulkHttpApiClient> {
    private final tk0.j<com.disney.wdpro.httpclient.y> clientProvider;
    private final tk0.j<com.disney.wdpro.commons.j> envProvider;
    private final tk0.j<com.disney.wdpro.httpclient.l> httpClientProvider;
    private final n1 module;

    private v1(n1 n1Var, tk0.j<com.disney.wdpro.httpclient.y> jVar, tk0.j<com.disney.wdpro.httpclient.l> jVar2, tk0.j<com.disney.wdpro.commons.j> jVar3) {
        this.module = n1Var;
        this.clientProvider = jVar;
        this.httpClientProvider = jVar2;
        this.envProvider = jVar3;
    }

    public static v1 a(n1 n1Var, tk0.j<com.disney.wdpro.httpclient.y> jVar, tk0.j<com.disney.wdpro.httpclient.l> jVar2, tk0.j<com.disney.wdpro.commons.j> jVar3) {
        return new v1(n1Var, jVar, jVar2, jVar3);
    }

    public static BulkHttpApiClient c(n1 n1Var, com.disney.wdpro.httpclient.y yVar, com.disney.wdpro.httpclient.l lVar, com.disney.wdpro.commons.j jVar) {
        return (BulkHttpApiClient) tk0.i.e(n1Var.G(yVar, lVar, jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BulkHttpApiClient get() {
        return c(this.module, (com.disney.wdpro.httpclient.y) this.clientProvider.get(), (com.disney.wdpro.httpclient.l) this.httpClientProvider.get(), (com.disney.wdpro.commons.j) this.envProvider.get());
    }
}
