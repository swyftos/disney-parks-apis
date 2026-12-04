package p081z7;

import jp.tokyodisneyresort.portalapp.flux.stores.LoadingScreenStoreWrapper;
import p015f7.g;

/* JADX INFO: compiled from: LoadingScreenModule_ProvideLoadingScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class d implements p015f7.d<LoadingScreenStoreWrapper> {
    private final a a;

    public d(a aVar) {
        this.a = aVar;
    }

    public static d a(a aVar) {
        return new d(aVar);
    }

    public static LoadingScreenStoreWrapper c(a aVar) {
        return (LoadingScreenStoreWrapper) g.e(aVar.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoadingScreenStoreWrapper get() {
        return c(this.a);
    }
}
