package p282v7;

import C8.LoadingScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.LoadingScreenStoreWrapper;
import p022b7.d;
import p022b7.g;
import p283v8.r;

/* JADX INFO: compiled from: LoadingScreenModule_ProvideAsyncLoadingScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b implements d<r<LoadingScreen>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f57368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<LoadingScreenStoreWrapper> f57369b;

    public b(a aVar, p139k7.b<LoadingScreenStoreWrapper> bVar) {
        this.f57368a = aVar;
        this.f57369b = bVar;
    }

    public static b a(a aVar, p139k7.b<LoadingScreenStoreWrapper> bVar) {
        return new b(aVar, bVar);
    }

    public static r<LoadingScreen> c(a aVar, LoadingScreenStoreWrapper loadingScreenStoreWrapper) {
        return (r) g.e(aVar.a(loadingScreenStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r<LoadingScreen> get() {
        return c(this.f57368a, this.f57369b.get());
    }
}
