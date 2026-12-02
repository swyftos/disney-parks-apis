package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.OtherTabContentStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OtherTabContentModule_ProvideAsyncPlayTabContentStoreDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1797r4 implements p015f7.d<w8.q<D8.E>> {
    private final C1789q4 a;
    private final p042o7.b<OtherTabContentStoreWrapper> b;

    public C1797r4(C1789q4 c1789q4, p042o7.b<OtherTabContentStoreWrapper> bVar) {
        this.a = c1789q4;
        this.b = bVar;
    }

    public static C1797r4 a(C1789q4 c1789q4, p042o7.b<OtherTabContentStoreWrapper> bVar) {
        return new C1797r4(c1789q4, bVar);
    }

    public static w8.q<D8.E> c(C1789q4 c1789q4, OtherTabContentStoreWrapper otherTabContentStoreWrapper) {
        return (w8.q) p015f7.g.e(c1789q4.a(otherTabContentStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.E> get() {
        return c(this.a, this.b.get());
    }
}
