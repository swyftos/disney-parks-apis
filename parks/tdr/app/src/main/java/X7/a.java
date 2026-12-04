package X7;

import io.realm.C1508f0;
import io.realm.M;
import io.realm.W;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoom;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomOption;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom;
import jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShowRestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: DeleteRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"LX7/a;", "", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: X7.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: DeleteRealmObject.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LX7/a$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;", "hotelRoom", "Lza/G;", "c", "(Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelRoom;", "nehopsHotelRoom", "d", "(Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelRoom;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(HotelRoom hotelRoom) {
            W<HotelRoomOption> wAn;
            if (hotelRoom != null && (wAn = hotelRoom.an()) != null) {
                wAn.n();
            }
            if (hotelRoom != null) {
                hotelRoom.Tm();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(NehopsHotelRoom nehopsHotelRoom) {
            if (nehopsHotelRoom != null) {
                nehopsHotelRoom.Tm();
            }
        }
    }

    /* JADX INFO: compiled from: DeleteRealmObject.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        public static void a(a aVar, M m) {
            t.f(m, "realm");
            C1508f0<RestaurantReservationV2> c1508f0W = m.x1(RestaurantReservationV2.class).w();
            for (RestaurantReservationV2 restaurantReservationV2 : c1508f0W) {
                restaurantReservationV2.en().n();
                restaurantReservationV2.cn().n();
                restaurantReservationV2.fn().n();
            }
            c1508f0W.a();
            C1508f0<ShowRestaurantReservationV2> c1508f0W2 = m.x1(ShowRestaurantReservationV2.class).w();
            for (ShowRestaurantReservationV2 showRestaurantReservationV2 : c1508f0W2) {
                showRestaurantReservationV2.en().n();
                showRestaurantReservationV2.cn().n();
            }
            c1508f0W2.a();
            C1508f0<HotelReservationV2> c1508f0W3 = m.x1(HotelReservationV2.class).w();
            for (HotelReservationV2 hotelReservationV2 : c1508f0W3) {
                hotelReservationV2.en().n();
                hotelReservationV2.cn().n();
                a.INSTANCE.c(hotelReservationV2.in());
            }
            c1508f0W3.a();
            C1508f0<NehopsHotelReservation> c1508f0W4 = m.x1(NehopsHotelReservation.class).w();
            for (NehopsHotelReservation nehopsHotelReservation : c1508f0W4) {
                nehopsHotelReservation.bn().n();
                a.INSTANCE.d(nehopsHotelReservation.fn());
            }
            c1508f0W4.a();
            C1508f0 c1508f0W5 = m.x1(TicketReservationV2.class).w();
            Iterator<E> it = c1508f0W5.iterator();
            while (it.hasNext()) {
                ((TicketReservationV2) it.next()).an().n();
            }
            c1508f0W5.a();
            C1508f0 c1508f0W6 = m.x1(BbqReservationV2.class).w();
            Iterator<E> it2 = c1508f0W6.iterator();
            while (it2.hasNext()) {
                ((BbqReservationV2) it2.next()).bn().n();
            }
            c1508f0W6.a();
            C1508f0<ShowReservationV2> c1508f0W7 = m.x1(ShowReservationV2.class).w();
            for (ShowReservationV2 showReservationV2 : c1508f0W7) {
                showReservationV2.en().n();
                showReservationV2.cn().n();
                showReservationV2.ln().n();
            }
            c1508f0W7.a();
            C1508f0<GuideTourReservationV2> c1508f0W8 = m.x1(GuideTourReservationV2.class).w();
            for (GuideTourReservationV2 guideTourReservationV2 : c1508f0W8) {
                guideTourReservationV2.en().n();
                guideTourReservationV2.cn().n();
            }
            c1508f0W8.a();
            C1508f0<GreetingReservationV2> c1508f0W9 = m.x1(GreetingReservationV2.class).w();
            for (GreetingReservationV2 greetingReservationV2 : c1508f0W9) {
                greetingReservationV2.en().n();
                greetingReservationV2.cn().n();
            }
            c1508f0W9.a();
            C1508f0<ProgramReservationV2> c1508f0W10 = m.x1(ProgramReservationV2.class).w();
            for (ProgramReservationV2 programReservationV2 : c1508f0W10) {
                programReservationV2.cn().n();
                programReservationV2.bn().n();
            }
            c1508f0W10.a();
            m.x1(ReservationHistoriesResponseV2.class).w().a();
        }
    }
}
