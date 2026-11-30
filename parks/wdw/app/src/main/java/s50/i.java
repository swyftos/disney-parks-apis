package s50;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes23.dex */
public final class i implements jm0.e<Retrofit> {
    private final jm0.j<p50.d> envProvider;
    private final jm0.j<OkHttpClient> httpClientProvider;
    private final e module;

    private i(e eVar, jm0.j<OkHttpClient> jVar, jm0.j<p50.d> jVar2) {
        this.module = eVar;
        this.httpClientProvider = jVar;
        this.envProvider = jVar2;
    }

    public static i a(e eVar, jm0.j<OkHttpClient> jVar, jm0.j<p50.d> jVar2) {
        return new i(eVar, jVar, jVar2);
    }

    public static Retrofit c(e eVar, OkHttpClient okHttpClient, p50.d dVar) {
        return (Retrofit) jm0.i.e(eVar.d(okHttpClient, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.module, (OkHttpClient) this.httpClientProvider.get(), (p50.d) this.envProvider.get());
    }
}
