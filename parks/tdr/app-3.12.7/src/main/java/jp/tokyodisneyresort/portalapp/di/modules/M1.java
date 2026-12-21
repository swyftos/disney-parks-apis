package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore;
import jp.tokyodisneyresort.portalapp.ui.details.facility.FacilityDetailActivity;

/* JADX INFO: compiled from: FacilityDetailScreenModule_ProvideFacilityDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class M1 implements p022b7.d<FacilityDetailCommonScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D1 f37910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<FacilityDetailActivity> f37911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f37912c;

    public M1(D1 d10, p139k7.b<FacilityDetailActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f37910a = d10;
        this.f37911b = bVar;
        this.f37912c = bVar2;
    }

    public static M1 a(D1 d10, p139k7.b<FacilityDetailActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new M1(d10, bVar, bVar2);
    }

    public static FacilityDetailCommonScreenStore c(D1 d10, FacilityDetailActivity facilityDetailActivity, androidx.lifecycle.K.b bVar) {
        return (FacilityDetailCommonScreenStore) p022b7.g.e(d10.b(facilityDetailActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FacilityDetailCommonScreenStore get() {
        return c(this.f37910a, this.f37911b.get(), this.f37912c.get());
    }
}
