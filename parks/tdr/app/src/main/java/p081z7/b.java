package p081z7;

import D8.s;
import jp.tokyodisneyresort.portalapp.flux.stores.LoadingScreenStoreWrapper;
import p015f7.d;
import p015f7.g;
import w8.q;

/* JADX INFO: compiled from: LoadingScreenModule_ProvideAsyncLoadingScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b implements d<q<s>> {
    private final a a;
    private final p042o7.b<LoadingScreenStoreWrapper> b;

    public b(a aVar, p042o7.b<LoadingScreenStoreWrapper> bVar) {
        this.a = aVar;
        this.b = bVar;
    }

    public static b a(a aVar, p042o7.b<LoadingScreenStoreWrapper> bVar) {
        return new b(aVar, bVar);
    }

    public static q<s> c(a aVar, LoadingScreenStoreWrapper loadingScreenStoreWrapper) {
        return (q) g.e(aVar.a(loadingScreenStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q<s> get() {
        return c(this.a, this.b.get());
    }
}
