package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: NetworkModule_ProvideVideoDownloadRetrofitAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class M3 implements p015f7.d<Retrofit> {
    private final p042o7.b<Context> a;

    public M3(p042o7.b<Context> bVar) {
        this.a = bVar;
    }

    public static M3 a(p042o7.b<Context> bVar) {
        return new M3(bVar);
    }

    public static Retrofit c(Context context) {
        return (Retrofit) p015f7.g.e(NetworkModule.a.t(context));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.a.get());
    }
}
