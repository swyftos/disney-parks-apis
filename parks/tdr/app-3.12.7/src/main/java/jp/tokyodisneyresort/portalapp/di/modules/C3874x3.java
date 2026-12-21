package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NetworkModule_ProvideBearerCtokenLastModifiedRetrofitAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3874x3 implements p022b7.d<Retrofit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<p165m6.e> f38355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Context> f38356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<Y7.e> f38357c;

    public C3874x3(p139k7.b<p165m6.e> bVar, p139k7.b<Context> bVar2, p139k7.b<Y7.e> bVar3) {
        this.f38355a = bVar;
        this.f38356b = bVar2;
        this.f38357c = bVar3;
    }

    public static C3874x3 a(p139k7.b<p165m6.e> bVar, p139k7.b<Context> bVar2, p139k7.b<Y7.e> bVar3) {
        return new C3874x3(bVar, bVar2, bVar3);
    }

    public static Retrofit c(p165m6.e eVar, Context context, Y7.e eVar2) {
        return (Retrofit) p022b7.g.e(NetworkModule.f37943a.c(eVar, context, eVar2));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.f38355a.get(), this.f38356b.get(), this.f38357c.get());
    }
}
