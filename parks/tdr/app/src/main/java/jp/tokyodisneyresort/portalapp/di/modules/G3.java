package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: NetworkModule_ProvideMapImageRetrofitAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class G3 implements p015f7.d<Retrofit> {
    private final p042o7.b<Context> a;

    public G3(p042o7.b<Context> bVar) {
        this.a = bVar;
    }

    public static G3 a(p042o7.b<Context> bVar) {
        return new G3(bVar);
    }

    public static Retrofit c(Context context) {
        return (Retrofit) p015f7.g.e(NetworkModule.a.n(context));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.a.get());
    }
}
