package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.ReservationService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideReservationServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Q implements p015f7.d<ReservationService> {
    private final p042o7.b<Retrofit> a;

    public Q(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static Q a(p042o7.b<Retrofit> bVar) {
        return new Q(bVar);
    }

    public static ReservationService c(Retrofit retrofit) {
        return (ReservationService) p015f7.g.e(C1640a.a.P(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ReservationService get() {
        return c(this.a.get());
    }
}
