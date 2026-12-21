package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: NetworkModule_ProvideDeviceIdRetrofitAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class D3 implements p022b7.d<Retrofit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<p165m6.e> f37816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Context> f37817b;

    public D3(p139k7.b<p165m6.e> bVar, p139k7.b<Context> bVar2) {
        this.f37816a = bVar;
        this.f37817b = bVar2;
    }

    public static D3 a(p139k7.b<p165m6.e> bVar, p139k7.b<Context> bVar2) {
        return new D3(bVar, bVar2);
    }

    public static Retrofit c(p165m6.e eVar, Context context) {
        return (Retrofit) p022b7.g.e(NetworkModule.f37943a.i(eVar, context));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.f37816a.get(), this.f37817b.get());
    }
}
