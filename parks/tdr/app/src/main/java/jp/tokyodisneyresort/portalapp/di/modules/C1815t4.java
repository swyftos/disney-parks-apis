package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.OtherTabContentStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.t4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OtherTabContentModule_ProvidePlayTabContentStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1815t4 implements p015f7.d<OtherTabContentStoreWrapper> {
    private final C1789q4 a;

    public C1815t4(C1789q4 c1789q4) {
        this.a = c1789q4;
    }

    public static C1815t4 a(C1789q4 c1789q4) {
        return new C1815t4(c1789q4);
    }

    public static OtherTabContentStoreWrapper c(C1789q4 c1789q4) {
        return (OtherTabContentStoreWrapper) p015f7.g.e(c1789q4.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OtherTabContentStoreWrapper get() {
        return c(this.a);
    }
}
