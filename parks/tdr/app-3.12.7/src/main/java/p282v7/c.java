package p282v7;

import jp.tokyodisneyresort.portalapp.flux.stores.LoadingScreenStoreWrapper;
import p022b7.d;
import p022b7.g;

/* JADX INFO: compiled from: LoadingScreenModule_ProvideLoadingScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c implements d<LoadingScreenStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f57370a;

    public c(a aVar) {
        this.f57370a = aVar;
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static LoadingScreenStoreWrapper c(a aVar) {
        return (LoadingScreenStoreWrapper) g.e(aVar.b());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoadingScreenStoreWrapper get() {
        return c(this.f57370a);
    }
}
