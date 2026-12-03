package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.BaseFastPassStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideAsyncBaseFastPassDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1686f0 implements p015f7.d<w8.q<D8.a>> {
    private final p042o7.b<BaseFastPassStoreWrapper> a;

    public C1686f0(p042o7.b<BaseFastPassStoreWrapper> bVar) {
        this.a = bVar;
    }

    public static C1686f0 a(p042o7.b<BaseFastPassStoreWrapper> bVar) {
        return new C1686f0(bVar);
    }

    public static w8.q<D8.a> c(BaseFastPassStoreWrapper baseFastPassStoreWrapper) {
        return (w8.q) p015f7.g.e(C1677e0.INSTANCE.a(baseFastPassStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.a> get() {
        return c(this.a.get());
    }
}
