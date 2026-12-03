package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NetworkModule_ProvideAppVersionRetrofitAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1814t3 implements p015f7.d<Retrofit> {
    private final p042o7.b<p047q6.e> a;
    private final p042o7.b<Context> b;

    public C1814t3(p042o7.b<p047q6.e> bVar, p042o7.b<Context> bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public static C1814t3 a(p042o7.b<p047q6.e> bVar, p042o7.b<Context> bVar2) {
        return new C1814t3(bVar, bVar2);
    }

    public static Retrofit c(p047q6.e eVar, Context context) {
        return (Retrofit) p015f7.g.e(NetworkModule.a.a(eVar, context));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.a.get(), this.b.get());
    }
}
