package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: NetworkModule_ProvideEtagRetrofitAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C3 implements p015f7.d<Retrofit> {
    private final p042o7.b<Context> a;
    private final p042o7.b<p047q6.e> b;
    private final p042o7.b<Z7.e> c;

    public C3(p042o7.b<Context> bVar, p042o7.b<p047q6.e> bVar2, p042o7.b<Z7.e> bVar3) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
    }

    public static C3 a(p042o7.b<Context> bVar, p042o7.b<p047q6.e> bVar2, p042o7.b<Z7.e> bVar3) {
        return new C3(bVar, bVar2, bVar3);
    }

    public static Retrofit c(Context context, p047q6.e eVar, Z7.e eVar2) {
        return (Retrofit) p015f7.g.e(NetworkModule.a.j(context, eVar, eVar2));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.a.get(), this.b.get(), this.c.get());
    }
}
