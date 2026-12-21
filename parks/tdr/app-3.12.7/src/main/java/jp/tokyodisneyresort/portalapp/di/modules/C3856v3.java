package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NetworkModule_ProvideAppVersionRetrofitAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3856v3 implements p022b7.d<Retrofit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<p165m6.e> f38332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Context> f38333b;

    public C3856v3(p139k7.b<p165m6.e> bVar, p139k7.b<Context> bVar2) {
        this.f38332a = bVar;
        this.f38333b = bVar2;
    }

    public static C3856v3 a(p139k7.b<p165m6.e> bVar, p139k7.b<Context> bVar2) {
        return new C3856v3(bVar, bVar2);
    }

    public static Retrofit c(p165m6.e eVar, Context context) {
        return (Retrofit) p022b7.g.e(NetworkModule.f37943a.a(eVar, context));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.f38332a.get(), this.f38333b.get());
    }
}
