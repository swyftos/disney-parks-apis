package p167m8;

import jp.tokyodisneyresort.portalapp.domain.apis.ReservationService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: ReservationLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class f implements d<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<ReservationService> f47906a;

    public f(b<ReservationService> bVar) {
        this.f47906a = bVar;
    }

    public static f a(b<ReservationService> bVar) {
        return new f(bVar);
    }

    public static e c(ReservationService reservationService) {
        return new e(reservationService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c(this.f47906a.get());
    }
}
