package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.ReservationStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.u6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReservationDetailScreenModule_ProvideReservationDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1826u6 implements p015f7.d<ReservationStoreWrapper> {
    private final C1799r6 a;

    public C1826u6(C1799r6 c1799r6) {
        this.a = c1799r6;
    }

    public static C1826u6 a(C1799r6 c1799r6) {
        return new C1826u6(c1799r6);
    }

    public static ReservationStoreWrapper c(C1799r6 c1799r6) {
        return (ReservationStoreWrapper) p015f7.g.e(c1799r6.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ReservationStoreWrapper get() {
        return c(this.a);
    }
}
