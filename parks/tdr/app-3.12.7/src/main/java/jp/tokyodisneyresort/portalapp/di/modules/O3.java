package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: NetworkModule_ProvideVideoDownloadRetrofitAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class O3 implements p022b7.d<Retrofit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Context> f37951a;

    public O3(p139k7.b<Context> bVar) {
        this.f37951a = bVar;
    }

    public static O3 a(p139k7.b<Context> bVar) {
        return new O3(bVar);
    }

    public static Retrofit c(Context context) {
        return (Retrofit) p022b7.g.e(NetworkModule.f37943a.t(context));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.f37951a.get());
    }
}
