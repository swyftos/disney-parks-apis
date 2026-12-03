package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;

/* JADX INFO: compiled from: DetailMapScreenModule_ProvideDetailMapActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class T0 implements p015f7.d<x8.y> {
    private final S0 a;
    private final p042o7.b<T7.f> b;
    private final p042o7.b<n8.e> c;
    private final p042o7.b<a8.c> d;
    private final p042o7.b<LocationStoreWrapper> e;

    public T0(S0 s0, p042o7.b<T7.f> bVar, p042o7.b<n8.e> bVar2, p042o7.b<a8.c> bVar3, p042o7.b<LocationStoreWrapper> bVar4) {
        this.a = s0;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
        this.e = bVar4;
    }

    public static T0 a(S0 s0, p042o7.b<T7.f> bVar, p042o7.b<n8.e> bVar2, p042o7.b<a8.c> bVar3, p042o7.b<LocationStoreWrapper> bVar4) {
        return new T0(s0, bVar, bVar2, bVar3, bVar4);
    }

    public static x8.y c(S0 s0, T7.f fVar, n8.e eVar, a8.c cVar, LocationStoreWrapper locationStoreWrapper) {
        return (x8.y) p015f7.g.e(s0.a(fVar, eVar, cVar, locationStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.y get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
