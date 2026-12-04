package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;

/* JADX INFO: compiled from: DetailMapScreenModule_ProvideDetailMapScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class U0 implements p015f7.d<DetailMapScreenStore> {
    private final S0 a;
    private final p042o7.b<DetailMapActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public U0(S0 s0, p042o7.b<DetailMapActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = s0;
        this.b = bVar;
        this.c = bVar2;
    }

    public static U0 a(S0 s0, p042o7.b<DetailMapActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new U0(s0, bVar, bVar2);
    }

    public static DetailMapScreenStore c(S0 s0, DetailMapActivity detailMapActivity, androidx.lifecycle.K.b bVar) {
        return (DetailMapScreenStore) p015f7.g.e(s0.b(detailMapActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DetailMapScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
