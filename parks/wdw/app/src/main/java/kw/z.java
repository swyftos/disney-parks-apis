package kw;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements jm0.e<us.c> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final x module;
    private final jm0.j<OkHttpClient> okHttpClientProvider;

    private z(x xVar, jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<OkHttpClient> jVar2) {
        this.module = xVar;
        this.crashHelperProvider = jVar;
        this.okHttpClientProvider = jVar2;
    }

    public static z a(x xVar, jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<OkHttpClient> jVar2) {
        return new z(xVar, jVar, jVar2);
    }

    public static us.c c(x xVar, com.disney.wdpro.analytics.o oVar, OkHttpClient okHttpClient) {
        return (us.c) jm0.i.e(xVar.b(oVar, okHttpClient));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public us.c get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (OkHttpClient) this.okHttpClientProvider.get());
    }
}
