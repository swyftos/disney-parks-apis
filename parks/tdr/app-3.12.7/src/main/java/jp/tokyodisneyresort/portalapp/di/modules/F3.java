package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: NetworkModule_ProvideEtagWithoutCtokenRetrofitAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class F3 implements p022b7.d<Retrofit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Context> f37835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p165m6.e> f37836b;

    public F3(p139k7.b<Context> bVar, p139k7.b<p165m6.e> bVar2) {
        this.f37835a = bVar;
        this.f37836b = bVar2;
    }

    public static F3 a(p139k7.b<Context> bVar, p139k7.b<p165m6.e> bVar2) {
        return new F3(bVar, bVar2);
    }

    public static Retrofit c(Context context, p165m6.e eVar) {
        return (Retrofit) p022b7.g.e(NetworkModule.f37943a.k(context, eVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.f37835a.get(), this.f37836b.get());
    }
}
