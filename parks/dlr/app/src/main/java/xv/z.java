package xv;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class z implements tk0.e<gs.c> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final x module;
    private final tk0.j<OkHttpClient> okHttpClientProvider;

    private z(x xVar, tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<OkHttpClient> jVar2) {
        this.module = xVar;
        this.crashHelperProvider = jVar;
        this.okHttpClientProvider = jVar2;
    }

    public static z a(x xVar, tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<OkHttpClient> jVar2) {
        return new z(xVar, jVar, jVar2);
    }

    public static gs.c c(x xVar, com.disney.wdpro.analytics.o oVar, OkHttpClient okHttpClient) {
        return (gs.c) tk0.i.e(xVar.b(oVar, okHttpClient));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public gs.c get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (OkHttpClient) this.okHttpClientProvider.get());
    }
}
