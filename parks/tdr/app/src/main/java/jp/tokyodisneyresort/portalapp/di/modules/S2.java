package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PlayTabScreenStore;

/* JADX INFO: compiled from: MainMapModule_ProvidePlayTabScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class S2 implements p015f7.d<PlayTabScreenStore> {
    private final C2 a;
    private final p042o7.b<jp.tokyodisneyresort.portalapp.ui.main.b> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public S2(C2 c2, p042o7.b<jp.tokyodisneyresort.portalapp.ui.main.b> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c2;
        this.b = bVar;
        this.c = bVar2;
    }

    public static S2 a(C2 c2, p042o7.b<jp.tokyodisneyresort.portalapp.ui.main.b> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new S2(c2, bVar, bVar2);
    }

    public static PlayTabScreenStore c(C2 c2, jp.tokyodisneyresort.portalapp.ui.main.b bVar, androidx.lifecycle.K.b bVar2) {
        return (PlayTabScreenStore) p015f7.g.e(c2.p(bVar, bVar2));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PlayTabScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
