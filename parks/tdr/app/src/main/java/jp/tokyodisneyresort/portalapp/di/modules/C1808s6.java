package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.ReservationStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.s6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReservationDetailScreenModule_ProvideAsyncReservationDetailScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1808s6 implements p015f7.d<w8.q<D8.K>> {
    private final C1799r6 a;
    private final p042o7.b<ReservationStoreWrapper> b;

    public C1808s6(C1799r6 c1799r6, p042o7.b<ReservationStoreWrapper> bVar) {
        this.a = c1799r6;
        this.b = bVar;
    }

    public static C1808s6 a(C1799r6 c1799r6, p042o7.b<ReservationStoreWrapper> bVar) {
        return new C1808s6(c1799r6, bVar);
    }

    public static w8.q<D8.K> c(C1799r6 c1799r6, ReservationStoreWrapper reservationStoreWrapper) {
        return (w8.q) p015f7.g.e(c1799r6.a(reservationStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.K> get() {
        return c(this.a, this.b.get());
    }
}
