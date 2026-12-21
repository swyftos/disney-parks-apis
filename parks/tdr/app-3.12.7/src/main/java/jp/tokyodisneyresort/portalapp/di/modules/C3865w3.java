package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NetworkModule_ProvideBearerCtokenAndSerializeDateToTimeRetrofitAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3865w3 implements p022b7.d<Retrofit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<p165m6.e> f38342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Y7.e> f38343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<Context> f38344c;

    public C3865w3(p139k7.b<p165m6.e> bVar, p139k7.b<Y7.e> bVar2, p139k7.b<Context> bVar3) {
        this.f38342a = bVar;
        this.f38343b = bVar2;
        this.f38344c = bVar3;
    }

    public static C3865w3 a(p139k7.b<p165m6.e> bVar, p139k7.b<Y7.e> bVar2, p139k7.b<Context> bVar3) {
        return new C3865w3(bVar, bVar2, bVar3);
    }

    public static Retrofit c(p165m6.e eVar, Y7.e eVar2, Context context) {
        return (Retrofit) p022b7.g.e(NetworkModule.f37943a.b(eVar, eVar2, context));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.f38342a.get(), this.f38343b.get(), this.f38344c.get());
    }
}
