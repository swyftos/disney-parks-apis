package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: NetworkModule_ProvideEtagWithoutCtokenRetrofitAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class D3 implements p015f7.d<Retrofit> {
    private final p042o7.b<Context> a;
    private final p042o7.b<p047q6.e> b;

    public D3(p042o7.b<Context> bVar, p042o7.b<p047q6.e> bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public static D3 a(p042o7.b<Context> bVar, p042o7.b<p047q6.e> bVar2) {
        return new D3(bVar, bVar2);
    }

    public static Retrofit c(Context context, p047q6.e eVar) {
        return (Retrofit) p015f7.g.e(NetworkModule.a.k(context, eVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.a.get(), this.b.get());
    }
}
