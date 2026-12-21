package jp.tokyodisneyresort.portalapp.di.modules;

import C8.OtherTabContent;
import jp.tokyodisneyresort.portalapp.flux.stores.OtherTabContentStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.t4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OtherTabContentModule_ProvideAsyncPlayTabContentStoreDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3839t4 implements p022b7.d<p283v8.r<OtherTabContent>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3830s4 f38304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<OtherTabContentStoreWrapper> f38305b;

    public C3839t4(C3830s4 c3830s4, p139k7.b<OtherTabContentStoreWrapper> bVar) {
        this.f38304a = c3830s4;
        this.f38305b = bVar;
    }

    public static C3839t4 a(C3830s4 c3830s4, p139k7.b<OtherTabContentStoreWrapper> bVar) {
        return new C3839t4(c3830s4, bVar);
    }

    public static p283v8.r<OtherTabContent> c(C3830s4 c3830s4, OtherTabContentStoreWrapper otherTabContentStoreWrapper) {
        return (p283v8.r) p022b7.g.e(c3830s4.a(otherTabContentStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<OtherTabContent> get() {
        return c(this.f38304a, this.f38305b.get());
    }
}
