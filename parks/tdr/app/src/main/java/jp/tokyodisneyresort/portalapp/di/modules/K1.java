package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore;
import jp.tokyodisneyresort.portalapp.ui.details.facility.FacilityDetailActivity;

/* JADX INFO: compiled from: FacilityDetailScreenModule_ProvideFacilityDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K1 implements p015f7.d<FacilityDetailCommonScreenStore> {
    private final B1 a;
    private final p042o7.b<FacilityDetailActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public K1(B1 b1, p042o7.b<FacilityDetailActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = b1;
        this.b = bVar;
        this.c = bVar2;
    }

    public static K1 a(B1 b1, p042o7.b<FacilityDetailActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new K1(b1, bVar, bVar2);
    }

    public static FacilityDetailCommonScreenStore c(B1 b1, FacilityDetailActivity facilityDetailActivity, androidx.lifecycle.K.b bVar) {
        return (FacilityDetailCommonScreenStore) p015f7.g.e(b1.b(facilityDetailActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FacilityDetailCommonScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
