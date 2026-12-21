package C8;

import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;

/* JADX INFO: compiled from: ReservationScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class M extends p178n7.a<ReservationScreen> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<M7.e> f1194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<SmartKeyRealmObject> f1195c;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.L, T] */
    public M() {
        this.f48859a = new ReservationScreen();
        this.f1194b = hc.a.B();
        this.f1195c = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ReservationScreen a() {
        ReservationScreen reservationScreen = new ReservationScreen();
        reservationScreen.c(((ReservationScreen) this.f48859a).getReservation());
        reservationScreen.d(((ReservationScreen) this.f48859a).getSmartKeyData());
        return reservationScreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(ReservationScreen reservationScreen) {
        if (reservationScreen.getReservation() != null && (((ReservationScreen) this.f48859a).getReservation() == null || !((ReservationScreen) this.f48859a).getReservation().equals(reservationScreen.getReservation()))) {
            ((ReservationScreen) this.f48859a).c(reservationScreen.getReservation());
            this.f1194b.e(reservationScreen.getReservation());
        }
        if (reservationScreen.getSmartKeyData() != null) {
            if (((ReservationScreen) this.f48859a).getSmartKeyData() == null || !((ReservationScreen) this.f48859a).getSmartKeyData().equals(reservationScreen.getSmartKeyData())) {
                ((ReservationScreen) this.f48859a).d(reservationScreen.getSmartKeyData());
                this.f1195c.e(reservationScreen.getSmartKeyData());
            }
        }
    }
}
