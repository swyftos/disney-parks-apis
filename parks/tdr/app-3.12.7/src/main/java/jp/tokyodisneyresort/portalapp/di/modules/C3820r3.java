package jp.tokyodisneyresort.portalapp.di.modules;

import C8.MyTabContent;
import jp.tokyodisneyresort.portalapp.flux.stores.MyTabContentStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyTabContentModule_ProvideAsyncMyTabContentStoreDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3820r3 implements p022b7.d<p283v8.r<MyTabContent>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3812q3 f38255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<MyTabContentStoreWrapper> f38256b;

    public C3820r3(C3812q3 c3812q3, p139k7.b<MyTabContentStoreWrapper> bVar) {
        this.f38255a = c3812q3;
        this.f38256b = bVar;
    }

    public static C3820r3 a(C3812q3 c3812q3, p139k7.b<MyTabContentStoreWrapper> bVar) {
        return new C3820r3(c3812q3, bVar);
    }

    public static p283v8.r<MyTabContent> c(C3812q3 c3812q3, MyTabContentStoreWrapper myTabContentStoreWrapper) {
        return (p283v8.r) p022b7.g.e(c3812q3.a(myTabContentStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<MyTabContent> get() {
        return c(this.f38255a, this.f38256b.get());
    }
}
