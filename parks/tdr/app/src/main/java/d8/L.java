package D8;

import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;

/* JADX INFO: compiled from: ReservationScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class L extends r7.a<ReservationScreen> {
    public final hc.a<P7.e> b;
    public final hc.a<SmartKeyRealmObject> c;

    public L() {
        ((r7.a) this).a = new ReservationScreen();
        this.b = hc.a.B();
        this.c = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ReservationScreen a() {
        ReservationScreen reservationScreen = new ReservationScreen();
        reservationScreen.c(((ReservationScreen) ((r7.a) this).a).getReservation());
        reservationScreen.d(((ReservationScreen) ((r7.a) this).a).getSmartKeyData());
        return reservationScreen;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(ReservationScreen reservationScreen) {
        if (reservationScreen.getReservation() != null && (((ReservationScreen) ((r7.a) this).a).getReservation() == null || !((ReservationScreen) ((r7.a) this).a).getReservation().equals(reservationScreen.getReservation()))) {
            ((ReservationScreen) ((r7.a) this).a).c(reservationScreen.getReservation());
            this.b.e(reservationScreen.getReservation());
        }
        if (reservationScreen.getSmartKeyData() != null) {
            if (((ReservationScreen) ((r7.a) this).a).getSmartKeyData() == null || !((ReservationScreen) ((r7.a) this).a).getSmartKeyData().equals(reservationScreen.getSmartKeyData())) {
                ((ReservationScreen) ((r7.a) this).a).d(reservationScreen.getSmartKeyData());
                this.c.e(reservationScreen.getSmartKeyData());
            }
        }
    }
}
