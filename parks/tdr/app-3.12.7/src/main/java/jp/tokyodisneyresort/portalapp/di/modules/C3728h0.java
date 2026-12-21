package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.NewsStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideAsyncNewsDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3728h0 implements p022b7.d<p283v8.r<C8.D>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<NewsStoreWrapper> f38167a;

    public C3728h0(p139k7.b<NewsStoreWrapper> bVar) {
        this.f38167a = bVar;
    }

    public static C3728h0 a(p139k7.b<NewsStoreWrapper> bVar) {
        return new C3728h0(bVar);
    }

    public static p283v8.r<C8.D> c(NewsStoreWrapper newsStoreWrapper) {
        return (p283v8.r) p022b7.g.e(C3701e0.INSTANCE.c(newsStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<C8.D> get() {
        return c(this.f38167a.get());
    }
}
