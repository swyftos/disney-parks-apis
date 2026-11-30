package s50;

import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes23.dex */
public final class h implements jm0.e<com.disney.wdpro.qr_core.display.rest.b> {
    private final e module;
    private final jm0.j<Retrofit> retrofitProvider;

    private h(e eVar, jm0.j<Retrofit> jVar) {
        this.module = eVar;
        this.retrofitProvider = jVar;
    }

    public static h a(e eVar, jm0.j<Retrofit> jVar) {
        return new h(eVar, jVar);
    }

    public static com.disney.wdpro.qr_core.display.rest.b c(e eVar, Retrofit retrofit) {
        return (com.disney.wdpro.qr_core.display.rest.b) jm0.i.e(eVar.c(retrofit));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.qr_core.display.rest.b get() {
        return c(this.module, (Retrofit) this.retrofitProvider.get());
    }
}
