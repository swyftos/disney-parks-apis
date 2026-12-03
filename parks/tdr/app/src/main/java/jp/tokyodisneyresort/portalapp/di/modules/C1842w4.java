package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.ParkInfoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.ParkInformationActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.w4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ParkInfoScreenModule_ProvideParkInfoScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1842w4 implements p015f7.d<ParkInfoScreenStore> {
    private final C1824u4 a;
    private final p042o7.b<ParkInformationActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1842w4(C1824u4 c1824u4, p042o7.b<ParkInformationActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1824u4;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1842w4 a(C1824u4 c1824u4, p042o7.b<ParkInformationActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1842w4(c1824u4, bVar, bVar2);
    }

    public static ParkInfoScreenStore c(C1824u4 c1824u4, ParkInformationActivity parkInformationActivity, androidx.lifecycle.K.b bVar) {
        return (ParkInfoScreenStore) p015f7.g.e(c1824u4.b(parkInformationActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ParkInfoScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
