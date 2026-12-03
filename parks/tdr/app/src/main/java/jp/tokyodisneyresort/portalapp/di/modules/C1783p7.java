package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.SpotLightDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.main.my.SpotLightDetailActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.p7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpotLightDetailScreenModule_ProvideSpotLightDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1783p7 implements p015f7.d<SpotLightDetailScreenStore> {
    private final C1774o7 a;
    private final p042o7.b<SpotLightDetailActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1783p7(C1774o7 c1774o7, p042o7.b<SpotLightDetailActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1774o7;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1783p7 a(C1774o7 c1774o7, p042o7.b<SpotLightDetailActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1783p7(c1774o7, bVar, bVar2);
    }

    public static SpotLightDetailScreenStore c(C1774o7 c1774o7, SpotLightDetailActivity spotLightDetailActivity, androidx.lifecycle.K.b bVar) {
        return (SpotLightDetailScreenStore) p015f7.g.e(c1774o7.a(spotLightDetailActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SpotLightDetailScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
