package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MyTabContentStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyTabContentModule_ProvideMyTabContentStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1796r3 implements p015f7.d<MyTabContentStoreWrapper> {
    private final C1770o3 a;

    public C1796r3(C1770o3 c1770o3) {
        this.a = c1770o3;
    }

    public static C1796r3 a(C1770o3 c1770o3) {
        return new C1796r3(c1770o3);
    }

    public static MyTabContentStoreWrapper c(C1770o3 c1770o3) {
        return (MyTabContentStoreWrapper) p015f7.g.e(c1770o3.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MyTabContentStoreWrapper get() {
        return c(this.a);
    }
}
