package s50;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes23.dex */
public final class f implements jm0.e<OkHttpClient> {
    private final jm0.j<p50.a> authProvider;
    private final e module;

    private f(e eVar, jm0.j<p50.a> jVar) {
        this.module = eVar;
        this.authProvider = jVar;
    }

    public static f a(e eVar, jm0.j<p50.a> jVar) {
        return new f(eVar, jVar);
    }

    public static OkHttpClient c(e eVar, p50.a aVar) {
        return (OkHttpClient) jm0.i.e(eVar.a(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OkHttpClient get() {
        return c(this.module, (p50.a) this.authProvider.get());
    }
}
