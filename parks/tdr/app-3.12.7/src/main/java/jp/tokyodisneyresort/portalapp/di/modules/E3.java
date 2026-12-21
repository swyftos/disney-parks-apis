package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: NetworkModule_ProvideEtagRetrofitAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class E3 implements p022b7.d<Retrofit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Context> f37826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p165m6.e> f37827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<Y7.e> f37828c;

    public E3(p139k7.b<Context> bVar, p139k7.b<p165m6.e> bVar2, p139k7.b<Y7.e> bVar3) {
        this.f37826a = bVar;
        this.f37827b = bVar2;
        this.f37828c = bVar3;
    }

    public static E3 a(p139k7.b<Context> bVar, p139k7.b<p165m6.e> bVar2, p139k7.b<Y7.e> bVar3) {
        return new E3(bVar, bVar2, bVar3);
    }

    public static Retrofit c(Context context, p165m6.e eVar, Y7.e eVar2) {
        return (Retrofit) p022b7.g.e(NetworkModule.f37943a.j(context, eVar, eVar2));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.f37826a.get(), this.f37827b.get(), this.f37828c.get());
    }
}
