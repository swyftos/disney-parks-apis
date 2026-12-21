package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MyTabContentStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyTabContentModule_ProvideMyTabContentStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3838t3 implements p022b7.d<MyTabContentStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3812q3 f38303a;

    public C3838t3(C3812q3 c3812q3) {
        this.f38303a = c3812q3;
    }

    public static C3838t3 a(C3812q3 c3812q3) {
        return new C3838t3(c3812q3);
    }

    public static MyTabContentStoreWrapper c(C3812q3 c3812q3) {
        return (MyTabContentStoreWrapper) p022b7.g.e(c3812q3.c());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MyTabContentStoreWrapper get() {
        return c(this.f38303a);
    }
}
