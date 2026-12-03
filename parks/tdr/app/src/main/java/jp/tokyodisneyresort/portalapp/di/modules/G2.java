package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.BuyTabScreenStore;

/* JADX INFO: compiled from: MainMapModule_ProvideBuyTabScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class G2 implements p015f7.d<BuyTabScreenStore> {
    private final C2 a;
    private final p042o7.b<jp.tokyodisneyresort.portalapp.ui.main.b> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public G2(C2 c2, p042o7.b<jp.tokyodisneyresort.portalapp.ui.main.b> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c2;
        this.b = bVar;
        this.c = bVar2;
    }

    public static G2 a(C2 c2, p042o7.b<jp.tokyodisneyresort.portalapp.ui.main.b> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new G2(c2, bVar, bVar2);
    }

    public static BuyTabScreenStore c(C2 c2, jp.tokyodisneyresort.portalapp.ui.main.b bVar, androidx.lifecycle.K.b bVar2) {
        return (BuyTabScreenStore) p015f7.g.e(c2.d(bVar, bVar2));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BuyTabScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
