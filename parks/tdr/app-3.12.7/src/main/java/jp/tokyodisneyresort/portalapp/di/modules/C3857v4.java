package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.OtherTabContentStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.v4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OtherTabContentModule_ProvidePlayTabContentStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3857v4 implements p022b7.d<OtherTabContentStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3830s4 f38334a;

    public C3857v4(C3830s4 c3830s4) {
        this.f38334a = c3830s4;
    }

    public static C3857v4 a(C3830s4 c3830s4) {
        return new C3857v4(c3830s4);
    }

    public static OtherTabContentStoreWrapper c(C3830s4 c3830s4) {
        return (OtherTabContentStoreWrapper) p022b7.g.e(c3830s4.c());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OtherTabContentStoreWrapper get() {
        return c(this.f38334a);
    }
}
