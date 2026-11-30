package s50;

import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes23.dex */
public final class g implements jm0.e<u50.a> {
    private final e module;
    private final jm0.j<Retrofit> retrofitProvider;

    private g(e eVar, jm0.j<Retrofit> jVar) {
        this.module = eVar;
        this.retrofitProvider = jVar;
    }

    public static g a(e eVar, jm0.j<Retrofit> jVar) {
        return new g(eVar, jVar);
    }

    public static u50.a c(e eVar, Retrofit retrofit) {
        return (u50.a) jm0.i.e(eVar.b(retrofit));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u50.a get() {
        return c(this.module, (Retrofit) this.retrofitProvider.get());
    }
}
