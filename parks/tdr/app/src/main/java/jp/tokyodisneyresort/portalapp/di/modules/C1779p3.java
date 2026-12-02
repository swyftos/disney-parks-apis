package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MyTabContentStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.p3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyTabContentModule_ProvideAsyncMyTabContentStoreDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1779p3 implements p015f7.d<w8.q<D8.A>> {
    private final C1770o3 a;
    private final p042o7.b<MyTabContentStoreWrapper> b;

    public C1779p3(C1770o3 c1770o3, p042o7.b<MyTabContentStoreWrapper> bVar) {
        this.a = c1770o3;
        this.b = bVar;
    }

    public static C1779p3 a(C1770o3 c1770o3, p042o7.b<MyTabContentStoreWrapper> bVar) {
        return new C1779p3(c1770o3, bVar);
    }

    public static w8.q<D8.A> c(C1770o3 c1770o3, MyTabContentStoreWrapper myTabContentStoreWrapper) {
        return (w8.q) p015f7.g.e(c1770o3.a(myTabContentStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.A> get() {
        return c(this.a, this.b.get());
    }
}
