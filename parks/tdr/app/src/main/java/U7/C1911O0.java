package U7;

import O7.N;
import O7.l;
import O7.p;
import P7.e;
import R7.h;
import Ua.s;
import android.content.Context;
import android.text.Spanned;
import b8.i;
import h8.f;
import i8.c;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EventProgram;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoom;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom;
import jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShowRestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.C1294p;
import jp.tokyodisneyresort.portalapp.utils.M;
import l0.b;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ya.O0, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ReservationExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\n\u001a7\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0018\u001a\u00020\u0003*\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001d\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010\u001f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u001f\u0010\u0005\u001a\u0019\u0010 \u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b \u0010\u0005\u001a\u0019\u0010!\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b!\u0010\u0005\u001a\u0019\u0010\"\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\"\u0010\u0005\u001a\u0019\u0010#\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b#\u0010\u0005\u001a\u0019\u0010$\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b$\u0010\u0005\u001a\u0019\u0010%\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b%\u0010\u0005\u001a\u001b\u0010&\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b&\u0010\u0005\u001a\u001b\u0010'\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b'\u0010\u0005\"\u0015\u0010*\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b(\u0010)\"\u0017\u0010.\u001a\u0004\u0018\u00010+*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b,\u0010-\"\u0017\u00100\u001a\u0004\u0018\u00010+*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b/\u0010-\"\u0017\u00103\u001a\u0004\u0018\u00010\f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b1\u00102\"\u0015\u00106\u001a\u00020\f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b4\u00105\"\u0015\u00109\u001a\u00020\u001a*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b7\u00108\"\u0017\u0010=\u001a\u0004\u0018\u00010:*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b;\u0010<\"\u0015\u0010?\u001a\u00020\u001a*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b>\u00108\"\u0015\u0010B\u001a\u00020\b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b@\u0010A\"\u0015\u0010F\u001a\u00020\u0003*\u00020C8F¢\u0006\u0006\u001a\u0004\bD\u0010E\"\u0017\u0010I\u001a\u0004\u0018\u00010\u0003*\u00020\u00178F¢\u0006\u0006\u001a\u0004\bG\u0010H\"\u0017\u0010M\u001a\u0004\u0018\u00010J*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bK\u0010L\"\u0017\u0010I\u001a\u0004\u0018\u00010\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bN\u0010)\"\u0017\u0010P\u001a\u0004\u0018\u00010\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bO\u0010)\"\u0017\u0010R\u001a\u0004\u0018\u00010\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bQ\u0010)\"\u0015\u0010V\u001a\u00020\u001a*\u00020S8F¢\u0006\u0006\u001a\u0004\bT\u0010U\"\u0015\u0010X\u001a\u00020\u001a*\u00020S8F¢\u0006\u0006\u001a\u0004\bW\u0010U\"\u0015\u0010Z\u001a\u00020\u001a*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bY\u00108\"\u0017\u0010\\\u001a\u0004\u0018\u00010\f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b[\u00102\"\u0017\u0010`\u001a\u0004\u0018\u00010]*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b^\u0010_\"\u0017\u0010d\u001a\u0004\u0018\u00010a*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bb\u0010c\"'\u0010g\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010T*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f8F¢\u0006\u0006\u001a\u0004\be\u0010f\"\u0015\u0010i\u001a\u00020\u001a*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bh\u00108\"\u0015\u0010k\u001a\u00020\u001a*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bj\u00108¨\u0006l"}, d2 = {"LP7/e;", "Landroid/content/Context;", "context", "", "D", "(LP7/e;Landroid/content/Context;)Ljava/lang/String;", "LO7/l;", "facilityCategory", "Lta/e;", "v", "(LO7/l;)Lta/e;", "G", "", "adultNum", "childNum", "", "childDetails", "k", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Ljava/lang/String;", "wheelChairNum", "stretcherNum", "m", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;", "B", "(Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;Landroid/content/Context;)Ljava/lang/String;", "", "isBreakLineTime", "Landroid/text/Spanned;", "L", "(LP7/e;Landroid/content/Context;Z)Landroid/text/Spanned;", "p", "r", "o", "q", "n", "J", "j", "i", "h", "H", "(LP7/e;)Ljava/lang/String;", "reservationNumber", "Ljava/util/Date;", "Q", "(LP7/e;)Ljava/util/Date;", "useDateTimeInternal", "P", "useDateInternal", "y", "(LP7/e;)Ljava/lang/Integer;", "iconRes", "C", "(LP7/e;)I", "noImageRes", "w", "(LP7/e;)Z", "finished", "Ljava/util/Calendar;", "E", "(LP7/e;)Ljava/util/Calendar;", "notificationTime", "x", "hasNotificationTimePassed", "O", "(LP7/e;)Lta/e;", "type", "Ljp/tokyodisneyresort/portalapp/domain/data/ShowReservationV2;", "l", "(Ljp/tokyodisneyresort/portalapp/domain/data/ShowReservationV2;)Ljava/lang/String;", "displaySeatNumber", "A", "(Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;)Ljava/lang/String;", "largeImage", "LO7/N;", "F", "(LP7/e;)LO7/N;", "parkType", "z", "N", "thumbnail", "I", "reservationTitle", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;", "T", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;)Z", "isOpenTicket", "U", "isPastValidTerm", "S", "isBeforeToday", "g", "areaWeight", "LT7/h;", "t", "(LP7/e;)LT7/h;", "facilityType", "", "u", "(LP7/e;)Ljava/lang/Long;", "facilityWeight", "s", "(Ljava/util/List;)LP7/e;", "earliest", "R", "isAllInclusive", "K", "shouldShowReservationButton", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1911O0 {

    /* JADX INFO: renamed from: ya.O0$a */
    /* JADX INFO: compiled from: ReservationExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p.j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p.i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p.h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
            int[] iArr2 = new int[l.values().length];
            try {
                iArr2[l.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[l.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[l.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[l.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[l.c.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            b = iArr2;
        }
    }

    public static final String A(EventProgram eventProgram) {
        C1346t.f(eventProgram, "<this>");
        RealmString realmString = (RealmString) C1321q.n0(eventProgram.Hm());
        if (realmString != null) {
            return realmString.Zm();
        }
        return null;
    }

    public static final String B(EventProgram eventProgram, Context context) {
        String string;
        C1346t.f(eventProgram, "<this>");
        C1346t.f(context, "context");
        String strK = N.k(eventProgram.K6(), context);
        Area areaWm = eventProgram.wm();
        if (areaWm == null || (string = areaWm.getName()) == null) {
            string = context.getString(R.string.label_area_other);
            C1346t.e(string, "getString(...)");
        }
        List listN = C1321q.n(strK, string);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (!s.i0((String) obj)) {
                arrayList.add(obj);
            }
        }
        return C1321q.v0(arrayList, "\u3000", null, null, 0, null, null, 62, null);
    }

    public static final int C(e eVar) {
        C1346t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            return ((RestaurantReservationV2) eVar).id();
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            return ((ShowRestaurantReservationV2) eVar).id();
        }
        if (eVar instanceof HotelReservationV2) {
            return ((HotelReservationV2) eVar).id();
        }
        if (eVar instanceof NehopsHotelReservation) {
            return ((NehopsHotelReservation) eVar).id();
        }
        if (eVar instanceof ShowReservationV2) {
            return ((ShowReservationV2) eVar).id();
        }
        if (eVar instanceof GreetingReservationV2) {
            return ((GreetingReservationV2) eVar).id();
        }
        if (eVar instanceof ProgramReservationV2) {
            return ((ProgramReservationV2) eVar).id();
        }
        if (eVar instanceof BbqReservationV2) {
            return ((BbqReservationV2) eVar).id();
        }
        if (eVar instanceof h) {
            return ((h) eVar).id();
        }
        if (eVar instanceof q) {
            return ((q) eVar).id();
        }
        if (eVar instanceof f) {
            return ((f) eVar).id();
        }
        if (eVar instanceof o) {
            return ((o) eVar).id();
        }
        if (eVar instanceof c) {
            return ((c) eVar).id();
        }
        if (eVar instanceof i) {
            return ((i) eVar).id();
        }
        return -1;
    }

    public static final String D(e eVar, Context context) {
        C1346t.f(eVar, "<this>");
        C1346t.f(context, "context");
        if ((eVar instanceof ShowReservationV2) || (eVar instanceof h)) {
            String string = context.getString(R.string.label_next_plan_notification_show_reservation, I(eVar));
            C1346t.e(string, "getString(...)");
            return string;
        }
        if (eVar instanceof q) {
            return ((q) eVar).c(context);
        }
        if (eVar instanceof f) {
            return ((f) eVar).d(context);
        }
        if (eVar instanceof o) {
            return ((o) eVar).d(context);
        }
        if (eVar instanceof c) {
            return ((c) eVar).c(context);
        }
        String string2 = context.getString(R.string.label_next_plan_notification, I(eVar));
        C1346t.e(string2, "getString(...)");
        return string2;
    }

    public static final Calendar E(e eVar) {
        C1346t.f(eVar, "<this>");
        if (Q(eVar) == null) {
            return null;
        }
        if (!(eVar instanceof q) && ((!(eVar instanceof o) || !C1959z.z((o) eVar)) && !(eVar instanceof f) && !(eVar instanceof c))) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeZone(TimeZone.getTimeZone("Asia/Tokyo"));
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.setTime(Q(eVar));
            calendar.add(12, -15);
            return calendar;
        }
        c cVar = (c) eVar;
        Integer numRa = cVar.Ra();
        if (numRa == null) {
            return null;
        }
        int iIntValue = numRa.intValue();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeZone(TimeZone.getTimeZone("Asia/Tokyo"));
        calendar2.setTimeInMillis(System.currentTimeMillis());
        calendar2.setTime(cVar.O8());
        calendar2.add(12, -iIntValue);
        return calendar2;
    }

    public static final N F(e eVar) {
        P7.a aVar;
        C1346t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            Restaurant restaurantKn = ((RestaurantReservationV2) eVar).kn();
            if (restaurantKn != null) {
                return restaurantKn.K6();
            }
            return null;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            Entertainment entertainmentFn = ((ShowRestaurantReservationV2) eVar).fn();
            if (entertainmentFn != null) {
                return entertainmentFn.K6();
            }
            return null;
        }
        if (eVar instanceof HotelReservationV2) {
            HotelSpot hotelSpotJn = ((HotelReservationV2) eVar).jn();
            if (hotelSpotJn != null) {
                return hotelSpotJn.K6();
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            HotelSpot hotelSpotGn = ((NehopsHotelReservation) eVar).gn();
            if (hotelSpotGn != null) {
                return hotelSpotGn.K6();
            }
            return null;
        }
        if (eVar instanceof BbqReservationV2) {
            Shop shopHn = ((BbqReservationV2) eVar).hn();
            if (shopHn != null) {
                return shopHn.K6();
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            Entertainment entertainmentFn2 = ((ShowReservationV2) eVar).fn();
            if (entertainmentFn2 != null) {
                return entertainmentFn2.K6();
            }
            return null;
        }
        if (eVar instanceof GreetingReservationV2) {
            Greeting greetingFn = ((GreetingReservationV2) eVar).fn();
            if (greetingFn != null) {
                return greetingFn.K6();
            }
            return null;
        }
        if (eVar instanceof ProgramReservationV2) {
            EventProgram eventProgramDn = ((ProgramReservationV2) eVar).dn();
            if (eventProgramDn != null) {
                return eventProgramDn.K6();
            }
            return null;
        }
        if (eVar instanceof h) {
            Entertainment entertainmentC = ((h) eVar).c();
            if (entertainmentC != null) {
                return entertainmentC.K6();
            }
            return null;
        }
        if (eVar instanceof q) {
            return ((q) eVar).a().K6();
        }
        if (eVar instanceof f) {
            return ((f) eVar).K6();
        }
        if (eVar instanceof o) {
            o oVar = (o) eVar;
            if (!C1959z.z(oVar) || (aVar = (P7.a) C1321q.n0(oVar.a())) == null) {
                return null;
            }
            return aVar.K6();
        }
        if (eVar instanceof c) {
            return ((c) eVar).a().K6();
        }
        if (eVar instanceof i) {
            return ((i) eVar).K6();
        }
        return null;
    }

    private static final p058ta.e G(l lVar) {
        int i = lVar == null ? -1 : a.b[lVar.ordinal()];
        if (i == 1) {
            return p058ta.e.PREMIER_ACCESS_ATTRACTION;
        }
        if (i == 2) {
            return p058ta.e.PREMIER_ACCESS_GREETING;
        }
        if (i == 5) {
            return p058ta.e.PREMIER_ACCESS_ENTERTAINMENT;
        }
        throw new IllegalStateException("Error facilityCategory: " + lVar);
    }

    public static final String H(e eVar) {
        C1346t.f(eVar, "<this>");
        if (eVar instanceof P7.f) {
            return ((P7.f) eVar).L9();
        }
        if (eVar instanceof NehopsHotelReservation) {
            return ((NehopsHotelReservation) eVar).hn();
        }
        throw new IllegalStateException("Unknown reservation: " + eVar);
    }

    public static final String I(e eVar) {
        P7.a aVar;
        C1346t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            return ((RestaurantReservationV2) eVar).gn();
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            return ((ShowRestaurantReservationV2) eVar).gn();
        }
        if (eVar instanceof HotelReservationV2) {
            return ((HotelReservationV2) eVar).hn();
        }
        if (eVar instanceof NehopsHotelReservation) {
            return ((NehopsHotelReservation) eVar).en();
        }
        if (eVar instanceof BbqReservationV2) {
            return ((BbqReservationV2) eVar).cn();
        }
        if (eVar instanceof ShowReservationV2) {
            return ((ShowReservationV2) eVar).nn();
        }
        if (eVar instanceof GreetingReservationV2) {
            return ((GreetingReservationV2) eVar).gn();
        }
        if (eVar instanceof ProgramReservationV2) {
            return ((ProgramReservationV2) eVar).en();
        }
        if (eVar instanceof h) {
            return ((h) eVar).m();
        }
        if (eVar instanceof q) {
            return ((q) eVar).a().getName();
        }
        if (eVar instanceof f) {
            return ((f) eVar).b().getName();
        }
        if (eVar instanceof o) {
            o oVar = (o) eVar;
            if (!C1959z.z(oVar) || (aVar = (P7.a) C1321q.n0(oVar.a())) == null) {
                return null;
            }
            return aVar.getName();
        }
        if (eVar instanceof c) {
            return ((c) eVar).a().getName();
        }
        if (eVar instanceof i) {
            return ((i) eVar).c().getName();
        }
        return null;
    }

    public static final String J(e eVar, Context context) {
        Integer numValueOf;
        String strA;
        C1346t.f(eVar, "<this>");
        C1346t.f(context, "context");
        if (eVar instanceof GreetingReservationV2) {
            numValueOf = Integer.valueOf(((GreetingReservationV2) eVar).kn());
        } else if (eVar instanceof ProgramReservationV2) {
            numValueOf = Integer.valueOf(((ProgramReservationV2) eVar).in());
        } else if (eVar instanceof ShowReservationV2) {
            numValueOf = Integer.valueOf(((ShowReservationV2) eVar).mn());
        } else {
            numValueOf = eVar instanceof ShowRestaurantReservationV2 ? Integer.valueOf(((ShowRestaurantReservationV2) eVar).ln()) : null;
        }
        return (numValueOf == null || (strA = G0.INSTANCE.a(context, numValueOf.intValue())) == null) ? "" : strA;
    }

    public static final boolean K(e eVar) {
        C1346t.f(eVar, "<this>");
        return eVar.getOwner() && eVar.e9() != null;
    }

    public static final Spanned L(e eVar, Context context, boolean z) {
        String strJ;
        String string;
        C1346t.f(eVar, "<this>");
        C1346t.f(context, "context");
        if (!(eVar instanceof ShowReservationV2) && !(eVar instanceof h)) {
            string = "";
            if ((eVar instanceof HotelReservationV2) || (eVar instanceof NehopsHotelReservation)) {
                String strR = r(eVar, context);
                if (strR.length() > 0) {
                    string = context.getString(R.string.label_card_start_time_hotel_reservation, strR);
                }
            } else if ((eVar instanceof ShowRestaurantReservationV2) || (eVar instanceof GreetingReservationV2) || (eVar instanceof ProgramReservationV2)) {
                String strR2 = r(eVar, context);
                if (strR2.length() > 0) {
                    strJ = context.getString(R.string.label_card_start_time_reservation, strR2);
                    C1346t.c(strJ);
                } else {
                    strJ = J(eVar, context);
                }
            } else if (eVar instanceof q) {
                c cVar = (c) eVar;
                string = context.getString(R.string.label_card_start_time_fastpass, C1959z.h(cVar, context), C1959z.c(cVar, context));
            } else if (eVar instanceof f) {
                int i = ((f) eVar).a6() == l.c ? R.string.label_card_start_time_show_dpa : R.string.label_card_start_time_dpa;
                c cVar2 = (c) eVar;
                string = context.getString(i, C1959z.h(cVar2, context), C1959z.c(cVar2, context));
            } else if (eVar instanceof o) {
                o oVar = (o) eVar;
                p pVarB = oVar.b();
                switch (pVarB == null ? -1 : a.a[pVarB.ordinal()]) {
                    case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                    case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                    case 3:
                    case 4:
                        c cVar3 = (c) eVar;
                        string = context.getString(R.string.label_card_start_time_fastpass, C1959z.h(cVar3, context), C1959z.c(cVar3, context));
                        C1346t.c(string);
                        break;
                    case 5:
                    case 6:
                    case 7:
                        string = context.getString(R.string.label_card_start_time_fastpass_das_lrt, C1959z.h((c) eVar, context));
                        C1346t.c(string);
                        break;
                    default:
                        String strE = C1959z.e(oVar, context);
                        if (strE != null && (strJ = context.getString(R.string.label_bold, strE)) != null) {
                        }
                        break;
                }
            } else if (eVar instanceof c) {
                c cVar4 = (c) eVar;
                string = context.getString(R.string.label_card_start_time_fastpass, C1959z.h(cVar4, context), C1959z.c(cVar4, context));
            } else if (eVar instanceof i) {
                int i2 = R.string.label_card_start_time_mobile_order;
                i iVar = (i) eVar;
                Date dateE = iVar.e();
                String string2 = context.getString(R.string.label_time);
                C1346t.e(string2, "getString(...)");
                String strA = M.a(dateE, string2);
                Date dateB = iVar.b();
                String string3 = context.getString(R.string.label_time);
                C1346t.e(string3, "getString(...)");
                string = context.getString(i2, strA, M.a(dateB, string3));
            } else {
                String strR3 = r(eVar, context);
                if (strR3.length() > 0) {
                    string = context.getString(R.string.label_card_start_time_reservation, strR3);
                }
            }
            Spanned spannedA = b.a(string, 63);
            C1346t.e(spannedA, "fromHtml(...)");
            return spannedA;
        }
        String strQ = q(eVar, context);
        String strN = n(eVar, context);
        if (strQ.length() > 0 && strN.length() > 0) {
            strJ = context.getString(z ? R.string.label_conflict_reservation_show_time : R.string.label_card_start_time_show_reservation, strQ, strN);
            C1346t.c(strJ);
        } else if (strQ.length() > 0) {
            strJ = context.getString(R.string.label_card_start_time_show_reservation_entrance_date, strQ);
            C1346t.c(strJ);
        } else if (strN.length() > 0) {
            strJ = context.getString(R.string.label_card_start_time_show_reservation_entrance_start, strN);
            C1346t.c(strJ);
        } else {
            strJ = J(eVar, context);
        }
        string = strJ;
        Spanned spannedA2 = b.a(string, 63);
        C1346t.e(spannedA2, "fromHtml(...)");
        return spannedA2;
    }

    public static /* synthetic */ Spanned M(e eVar, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return L(eVar, context, z);
    }

    public static final String N(e eVar) {
        P7.a aVar;
        C1346t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            Restaurant restaurantKn = ((RestaurantReservationV2) eVar).kn();
            if (restaurantKn != null) {
                return restaurantKn.mh();
            }
            return null;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            Entertainment entertainmentFn = ((ShowRestaurantReservationV2) eVar).fn();
            if (entertainmentFn != null) {
                return entertainmentFn.mh();
            }
            return null;
        }
        if (eVar instanceof HotelReservationV2) {
            HotelSpot hotelSpotJn = ((HotelReservationV2) eVar).jn();
            if (hotelSpotJn != null) {
                return hotelSpotJn.mh();
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            HotelSpot hotelSpotGn = ((NehopsHotelReservation) eVar).gn();
            if (hotelSpotGn != null) {
                return hotelSpotGn.mh();
            }
            return null;
        }
        if (eVar instanceof BbqReservationV2) {
            Shop shopHn = ((BbqReservationV2) eVar).hn();
            if (shopHn != null) {
                return shopHn.mh();
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            Entertainment entertainmentFn2 = ((ShowReservationV2) eVar).fn();
            if (entertainmentFn2 != null) {
                return entertainmentFn2.mh();
            }
            return null;
        }
        if (eVar instanceof GreetingReservationV2) {
            Greeting greetingFn = ((GreetingReservationV2) eVar).fn();
            if (greetingFn != null) {
                return greetingFn.mh();
            }
            return null;
        }
        if (eVar instanceof ProgramReservationV2) {
            EventProgram eventProgramDn = ((ProgramReservationV2) eVar).dn();
            if (eventProgramDn != null) {
                return eventProgramDn.mh();
            }
            return null;
        }
        if (eVar instanceof h) {
            Entertainment entertainmentC = ((h) eVar).c();
            if (entertainmentC != null) {
                return entertainmentC.mh();
            }
            return null;
        }
        if (eVar instanceof q) {
            return ((q) eVar).a().mh();
        }
        if (eVar instanceof f) {
            return ((f) eVar).b().mh();
        }
        if (eVar instanceof o) {
            o oVar = (o) eVar;
            if (!C1959z.z(oVar) || (aVar = (P7.a) C1321q.n0(oVar.a())) == null) {
                return null;
            }
            return aVar.mh();
        }
        if (eVar instanceof c) {
            return ((c) eVar).a().mh();
        }
        if (eVar instanceof i) {
            return ((i) eVar).c().mh();
        }
        return null;
    }

    public static final p058ta.e O(e eVar) {
        C1346t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            return p058ta.e.RESTAURANT;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            return p058ta.e.SHOW_RESTAURANT;
        }
        if (eVar instanceof HotelReservationV2) {
            return p058ta.e.HOTEL;
        }
        if (eVar instanceof NehopsHotelReservation) {
            return p058ta.e.NEHOPS_HOTEL;
        }
        if (eVar instanceof BbqReservationV2) {
            return p058ta.e.BBQ;
        }
        if (eVar instanceof ShowReservationV2) {
            return p058ta.e.SHOW;
        }
        if (eVar instanceof GreetingReservationV2) {
            return p058ta.e.GREETING;
        }
        if (eVar instanceof ProgramReservationV2) {
            return p058ta.e.PROGRAM;
        }
        if (eVar instanceof h) {
            return p058ta.e.SHOW;
        }
        if (eVar instanceof q) {
            return v(((q) eVar).a6());
        }
        if (eVar instanceof f) {
            return G(((f) eVar).a6());
        }
        if (!(eVar instanceof o)) {
            if (eVar instanceof c) {
                return p058ta.e.PRIORITY_PASS;
            }
            if (eVar instanceof i) {
                return p058ta.e.MOBILE_ORDER;
            }
            throw new IllegalStateException("Unknown reservation: " + eVar);
        }
        o oVar = (o) eVar;
        p pVarB = oVar.b();
        switch (pVarB == null ? -1 : a.a[pVarB.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
            case 3:
                return p058ta.e.PRIORITY_PASS;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return p058ta.e.STANDBY_PASS_ATTRACTION;
            case 4:
                return C1321q.n0(oVar.a()) instanceof Greeting ? p058ta.e.STANDBY_PASS_GREETING : p058ta.e.STANDBY_PASS_ATTRACTION;
            case 5:
                return p058ta.e.FASTPASS_DAS;
            case 6:
                return p058ta.e.FASTPASS_RDS;
            case 7:
                return p058ta.e.FASTPASS_LRT;
            default:
                return p058ta.e.FASTPASS_PRIORITY;
        }
    }

    public static final Date P(e eVar) {
        C1346t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            return ((RestaurantReservationV2) eVar).nn();
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            return ((ShowRestaurantReservationV2) eVar).nn();
        }
        if (eVar instanceof HotelReservationV2) {
            return ((HotelReservationV2) eVar).pn();
        }
        if (eVar instanceof NehopsHotelReservation) {
            return ((NehopsHotelReservation) eVar).ln();
        }
        if (eVar instanceof ShowReservationV2) {
            return ((ShowReservationV2) eVar).on();
        }
        if (eVar instanceof GreetingReservationV2) {
            return ((GreetingReservationV2) eVar).ln();
        }
        if (eVar instanceof ProgramReservationV2) {
            return ((ProgramReservationV2) eVar).jn();
        }
        if (eVar instanceof BbqReservationV2) {
            return ((BbqReservationV2) eVar).jn();
        }
        if (eVar instanceof TicketReservationV2) {
            return ((TicketReservationV2) eVar).in();
        }
        if (eVar instanceof h) {
            return ((h) eVar).q();
        }
        if (eVar instanceof q) {
            return ((q) eVar).d();
        }
        if (eVar instanceof f) {
            return ((f) eVar).e();
        }
        if (eVar instanceof o) {
            return ((o) eVar).g();
        }
        if (eVar instanceof c) {
            return ((c) eVar).d();
        }
        if (eVar instanceof i) {
            return C1940p.j(((i) eVar).e());
        }
        return null;
    }

    public static final Date Q(e eVar) {
        C1346t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            return ((RestaurantReservationV2) eVar).on();
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            return ((ShowRestaurantReservationV2) eVar).on();
        }
        if (eVar instanceof HotelReservationV2) {
            HotelRoom hotelRoomIn = ((HotelReservationV2) eVar).in();
            if (hotelRoomIn != null) {
                return hotelRoomIn.Zm();
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            NehopsHotelRoom nehopsHotelRoomFn = ((NehopsHotelReservation) eVar).fn();
            if (nehopsHotelRoomFn != null) {
                return nehopsHotelRoomFn.Zm();
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            return ((ShowReservationV2) eVar).pn();
        }
        if (eVar instanceof GreetingReservationV2) {
            return ((GreetingReservationV2) eVar).mn();
        }
        if (eVar instanceof ProgramReservationV2) {
            return ((ProgramReservationV2) eVar).kn();
        }
        if (eVar instanceof BbqReservationV2) {
            return ((BbqReservationV2) eVar).kn();
        }
        if (eVar instanceof TicketReservationV2) {
            return ((TicketReservationV2) eVar).in();
        }
        if (eVar instanceof h) {
            return ((h) eVar).q();
        }
        if (eVar instanceof q) {
            return ((q) eVar).O8();
        }
        if (eVar instanceof f) {
            return ((f) eVar).O8();
        }
        if (eVar instanceof o) {
            return ((o) eVar).O8();
        }
        if (eVar instanceof c) {
            return ((c) eVar).O8();
        }
        if (eVar instanceof i) {
            return ((i) eVar).e();
        }
        return null;
    }

    public static final boolean R(e eVar) {
        C1346t.f(eVar, "<this>");
        if (eVar instanceof P7.f) {
            return ((P7.f) eVar).ra();
        }
        if (eVar instanceof NehopsHotelReservation) {
            return false;
        }
        throw new IllegalStateException("Unknown reservation: " + eVar);
    }

    public static final boolean S(e eVar) {
        C1346t.f(eVar, "<this>");
        Date dateP = P(eVar);
        return dateP != null && C1940p.e(dateP, new Date());
    }

    public static final boolean T(TicketReservationV2 ticketReservationV2) {
        C1346t.f(ticketReservationV2, "<this>");
        return C1346t.a(ticketReservationV2.dn(), Boolean.TRUE);
    }

    public static final boolean U(TicketReservationV2 ticketReservationV2) {
        C1346t.f(ticketReservationV2, "<this>");
        Integer numKn = ticketReservationV2.kn();
        if (numKn == null) {
            return false;
        }
        return C1940p.a(ticketReservationV2.in(), numKn.intValue()).before(C1294p.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(RealmString realmString) {
        return realmString.Zm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable e(e it) {
        C1346t.f(it, "it");
        return Boolean.valueOf(Q(it) == null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable f(e it) {
        C1346t.f(it, "it");
        return Q(it);
    }

    public static final Integer g(e eVar) {
        Area areaWm;
        C1346t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            Restaurant restaurantKn = ((RestaurantReservationV2) eVar).kn();
            if (restaurantKn != null) {
                return C1952v.b(restaurantKn);
            }
            return null;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            Restaurant restaurantKn2 = ((ShowRestaurantReservationV2) eVar).kn();
            if (restaurantKn2 != null) {
                return C1952v.b(restaurantKn2);
            }
            return null;
        }
        if (eVar instanceof HotelReservationV2) {
            HotelSpot hotelSpotJn = ((HotelReservationV2) eVar).jn();
            if (hotelSpotJn != null) {
                return C1952v.b(hotelSpotJn);
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            HotelSpot hotelSpotGn = ((NehopsHotelReservation) eVar).gn();
            if (hotelSpotGn != null) {
                return C1952v.b(hotelSpotGn);
            }
            return null;
        }
        if (eVar instanceof BbqReservationV2) {
            Shop shopHn = ((BbqReservationV2) eVar).hn();
            if (shopHn != null) {
                return C1952v.b(shopHn);
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            Entertainment entertainmentFn = ((ShowReservationV2) eVar).fn();
            if (entertainmentFn != null) {
                return C1952v.b(entertainmentFn);
            }
            return null;
        }
        if (eVar instanceof GreetingReservationV2) {
            Greeting greetingFn = ((GreetingReservationV2) eVar).fn();
            if (greetingFn != null) {
                return C1952v.b(greetingFn);
            }
            return null;
        }
        if (eVar instanceof ProgramReservationV2) {
            EventProgram eventProgramDn = ((ProgramReservationV2) eVar).dn();
            if (eventProgramDn == null || (areaWm = eventProgramDn.wm()) == null) {
                return null;
            }
            return Integer.valueOf(areaWm.Zm());
        }
        if (eVar instanceof h) {
            Entertainment entertainmentC = ((h) eVar).c();
            if (entertainmentC != null) {
                return C1952v.b(entertainmentC);
            }
            return null;
        }
        if (eVar instanceof TicketReservationV2) {
            return null;
        }
        if (eVar instanceof q) {
            return C1952v.b(((q) eVar).a());
        }
        if (eVar instanceof f) {
            return C1952v.b(((f) eVar).b());
        }
        if (eVar instanceof c) {
            return C1952v.b(((c) eVar).a());
        }
        if (eVar instanceof i) {
            return C1952v.b(((i) eVar).c());
        }
        return null;
    }

    public static final String h(e eVar, Context context) {
        C1346t.f(eVar, "<this>");
        C1346t.f(context, "context");
        if (eVar instanceof q) {
            return context.getString(R.string.label_my_tab_fastpass_ticket);
        }
        if (eVar instanceof f) {
            return context.getString(R.string.label_my_tab_fastpass_ticket);
        }
        if (eVar instanceof o) {
            p pVarB = ((o) eVar).b();
            int i = pVarB == null ? -1 : a.a[pVarB.ordinal()];
            return (i == 1 || i == 2 || i == 3 || i == 4) ? context.getString(R.string.label_my_tab_fastpass_ticket) : context.getString(R.string.label_my_tab_show_pass);
        }
        if (eVar instanceof h) {
            return context.getString(R.string.label_my_tab_show_pass);
        }
        if (eVar instanceof c) {
            return context.getString(R.string.label_my_tab_fastpass_ticket);
        }
        return null;
    }

    private static final String i(e eVar, Context context) {
        String string;
        Date dateP = P(eVar);
        if (dateP == null) {
            return "";
        }
        String string2 = context.getString(R.string.label_date_format_5);
        C1346t.e(string2, "getString(...)");
        String strA = M.a(dateP, string2);
        return (strA == null || (string = context.getString(R.string.label_reservation_detail_date_and_performance_count_format, strA, J(eVar, context))) == null) ? "" : string;
    }

    public static final String j(e eVar, Context context) {
        C1346t.f(eVar, "<this>");
        C1346t.f(context, "context");
        String strA = null;
        if (!(eVar instanceof ShowReservationV2)) {
            if ((eVar instanceof HotelReservationV2) || (eVar instanceof NehopsHotelReservation)) {
                return o(eVar, context);
            }
            String strO = o(eVar, context);
            strA = s.i0(strO) ? null : strO;
            return strA == null ? i(eVar, context) : strA;
        }
        if (Q(eVar) != null) {
            Date dateP = P(eVar);
            if (dateP != null) {
                String string = context.getString(R.string.label_date_format_5);
                C1346t.e(string, "getString(...)");
                strA = M.a(dateP, string);
            }
            if (strA != null) {
                return strA;
            }
        }
        return i(eVar, context);
    }

    public static final String k(Context context, Integer num, Integer num2, List<String> childDetails) {
        C1346t.f(context, "context");
        C1346t.f(childDetails, "childDetails");
        String string = context.getString(R.string.label_separator);
        C1346t.e(string, "getString(...)");
        ArrayList arrayList = new ArrayList();
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                arrayList.add(context.getString(R.string.label_reservation_detail_restaurant_adult, Integer.valueOf(num.intValue())));
            }
        }
        if (num2 != null) {
            if (num2.intValue() <= 0) {
                num2 = null;
            }
            if (num2 != null) {
                String string2 = context.getString(R.string.label_reservation_detail_restaurant_child, Integer.valueOf(num2.intValue()));
                C1346t.e(string2, "getString(...)");
                List<String> list = childDetails.isEmpty() ? null : childDetails;
                if (list != null) {
                    string2 = ((Object) string2) + " （" + C1321q.v0(list, string, null, null, 0, null, null, 62, null) + "）";
                }
                arrayList.add(string2);
            }
        }
        return C1321q.v0(arrayList, string, null, null, 0, null, null, 62, null);
    }

    public static final String l(ShowReservationV2 showReservationV2) {
        C1346t.f(showReservationV2, "<this>");
        return C1321q.v0(showReservationV2.ln(), ",", null, null, 0, null, new Ka.l() { // from class: ya.L0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1911O0.d((RealmString) obj);
            }
        }, 30, null);
    }

    public static final String m(Context context, Integer num, Integer num2) {
        C1346t.f(context, "context");
        ArrayList arrayList = new ArrayList();
        if (num != null) {
            if ((num.intValue() > 0 ? num : null) != null) {
                arrayList.add(context.getString(R.string.label_reservation_detail_service_wheel_chair, num));
            }
        }
        if (num2 != null) {
            if ((num2.intValue() > 0 ? num2 : null) != null) {
                arrayList.add(context.getString(R.string.label_reservation_detail_service_stretcher, num2));
            }
        }
        String string = context.getString(R.string.label_separator);
        C1346t.e(string, "getString(...)");
        return C1321q.v0(arrayList, string, null, null, 0, null, null, 62, null);
    }

    public static final String n(e eVar, Context context) {
        Date dateQ;
        C1346t.f(eVar, "<this>");
        C1346t.f(context, "context");
        if (eVar instanceof ShowReservationV2) {
            dateQ = ((ShowReservationV2) eVar).pn();
        } else {
            dateQ = eVar instanceof h ? ((h) eVar).q() : null;
        }
        if (dateQ == null) {
            return "";
        }
        String string = context.getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        return M.a(dateQ, string);
    }

    public static final String o(e eVar, Context context) {
        C1346t.f(eVar, "<this>");
        C1346t.f(context, "context");
        Date dateQ = Q(eVar);
        if (dateQ == null) {
            return "";
        }
        String string = context.getString(R.string.label_date_format_8);
        C1346t.e(string, "getString(...)");
        String strA = M.a(dateQ, string);
        return strA == null ? "" : strA;
    }

    public static final String p(e eVar, Context context) {
        C1346t.f(eVar, "<this>");
        C1346t.f(context, "context");
        if (eVar instanceof RestaurantReservationV2) {
            String string = context.getString(R.string.label_reservation_detail_reservation_date_time);
            C1346t.e(string, "getString(...)");
            return string;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            String string2 = context.getString(R.string.label_reservation_detail_reservation_date_time);
            C1346t.e(string2, "getString(...)");
            return string2;
        }
        if ((eVar instanceof HotelReservationV2) || (eVar instanceof NehopsHotelReservation)) {
            String string3 = context.getString(R.string.label_reservation_detail_check_in);
            C1346t.e(string3, "getString(...)");
            return string3;
        }
        if (eVar instanceof BbqReservationV2) {
            String string4 = context.getString(R.string.label_reservation_detail_reservation_date_time);
            C1346t.e(string4, "getString(...)");
            return string4;
        }
        if (eVar instanceof GreetingReservationV2) {
            String string5 = context.getString(R.string.label_reservation_detail_reservation_date_time);
            C1346t.e(string5, "getString(...)");
            return string5;
        }
        if (!(eVar instanceof ProgramReservationV2)) {
            return "";
        }
        String string6 = context.getString(R.string.label_reservation_detail_reservation_date_time);
        C1346t.e(string6, "getString(...)");
        return string6;
    }

    public static final String q(e eVar, Context context) {
        Date dateD;
        C1346t.f(eVar, "<this>");
        C1346t.f(context, "context");
        if (eVar instanceof ShowReservationV2) {
            dateD = ((ShowReservationV2) eVar).gn();
        } else {
            dateD = eVar instanceof h ? ((h) eVar).d() : null;
        }
        if (dateD == null) {
            return "";
        }
        String string = context.getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        return M.a(dateD, string);
    }

    public static final String r(e eVar, Context context) {
        C1346t.f(eVar, "<this>");
        C1346t.f(context, "context");
        Date dateQ = Q(eVar);
        if (dateQ == null) {
            return "";
        }
        String string = context.getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        return M.a(dateQ, string);
    }

    public static final <T extends e> e s(List<? extends T> list) {
        C1346t.f(list, "<this>");
        return (e) C1321q.n0(C1321q.T0(list, Ba.a.b(new Ka.l() { // from class: ya.M0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1911O0.e((e) obj);
            }
        }, new Ka.l() { // from class: ya.N0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1911O0.f((e) obj);
            }
        })));
    }

    public static final T7.h t(e eVar) {
        C1346t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            Restaurant restaurantKn = ((RestaurantReservationV2) eVar).kn();
            if (restaurantKn != null) {
                return C1952v.e(restaurantKn);
            }
            return null;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            Restaurant restaurantKn2 = ((ShowRestaurantReservationV2) eVar).kn();
            if (restaurantKn2 != null) {
                return C1952v.e(restaurantKn2);
            }
            return null;
        }
        if (eVar instanceof HotelReservationV2) {
            HotelSpot hotelSpotJn = ((HotelReservationV2) eVar).jn();
            if (hotelSpotJn != null) {
                return C1952v.e(hotelSpotJn);
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            HotelSpot hotelSpotGn = ((NehopsHotelReservation) eVar).gn();
            if (hotelSpotGn != null) {
                return C1952v.e(hotelSpotGn);
            }
            return null;
        }
        if (eVar instanceof BbqReservationV2) {
            Shop shopHn = ((BbqReservationV2) eVar).hn();
            if (shopHn != null) {
                return C1952v.e(shopHn);
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            Entertainment entertainmentFn = ((ShowReservationV2) eVar).fn();
            if (entertainmentFn != null) {
                return C1952v.e(entertainmentFn);
            }
            return null;
        }
        if (eVar instanceof GreetingReservationV2) {
            Greeting greetingFn = ((GreetingReservationV2) eVar).fn();
            if (greetingFn != null) {
                return C1952v.e(greetingFn);
            }
            return null;
        }
        if (eVar instanceof h) {
            Entertainment entertainmentC = ((h) eVar).c();
            if (entertainmentC != null) {
                return C1952v.e(entertainmentC);
            }
            return null;
        }
        if (eVar instanceof TicketReservationV2) {
            return null;
        }
        if (eVar instanceof q) {
            return C1952v.e(((q) eVar).a());
        }
        if (eVar instanceof c) {
            return C1952v.e(((c) eVar).a());
        }
        return null;
    }

    public static final Long u(e eVar) {
        C1346t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            Restaurant restaurantKn = ((RestaurantReservationV2) eVar).kn();
            if (restaurantKn != null) {
                return Long.valueOf(restaurantKn.N9());
            }
            return null;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            Restaurant restaurantKn2 = ((ShowRestaurantReservationV2) eVar).kn();
            if (restaurantKn2 != null) {
                return Long.valueOf(restaurantKn2.N9());
            }
            return null;
        }
        if (eVar instanceof HotelReservationV2) {
            HotelSpot hotelSpotJn = ((HotelReservationV2) eVar).jn();
            if (hotelSpotJn != null) {
                return Long.valueOf(hotelSpotJn.N9());
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            HotelSpot hotelSpotGn = ((NehopsHotelReservation) eVar).gn();
            if (hotelSpotGn != null) {
                return Long.valueOf(hotelSpotGn.N9());
            }
            return null;
        }
        if (eVar instanceof BbqReservationV2) {
            Shop shopHn = ((BbqReservationV2) eVar).hn();
            if (shopHn != null) {
                return Long.valueOf(shopHn.N9());
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            Entertainment entertainmentFn = ((ShowReservationV2) eVar).fn();
            if (entertainmentFn != null) {
                return Long.valueOf(entertainmentFn.N9());
            }
            return null;
        }
        if (eVar instanceof GreetingReservationV2) {
            Greeting greetingFn = ((GreetingReservationV2) eVar).fn();
            if (greetingFn != null) {
                return Long.valueOf(greetingFn.N9());
            }
            return null;
        }
        if (eVar instanceof h) {
            Entertainment entertainmentC = ((h) eVar).c();
            if (entertainmentC != null) {
                return Long.valueOf(entertainmentC.N9());
            }
            return null;
        }
        if (eVar instanceof TicketReservationV2) {
            return null;
        }
        if (eVar instanceof q) {
            return Long.valueOf(((q) eVar).a().N9());
        }
        if (eVar instanceof f) {
            return Long.valueOf(((f) eVar).b().N9());
        }
        if (eVar instanceof c) {
            return Long.valueOf(((c) eVar).a().N9());
        }
        if (eVar instanceof i) {
            return Long.valueOf(((i) eVar).c().N9());
        }
        return null;
    }

    private static final p058ta.e v(l lVar) {
        int i = lVar == null ? -1 : a.b[lVar.ordinal()];
        if (i == 1) {
            return p058ta.e.STANDBY_PASS_ATTRACTION;
        }
        if (i == 2) {
            return p058ta.e.STANDBY_PASS_GREETING;
        }
        if (i == 3) {
            return p058ta.e.STANDBY_PASS_SHOP;
        }
        if (i == 4) {
            return p058ta.e.STANDBY_PASS_RESTAURANT;
        }
        throw new IllegalStateException("Error FacilityCategory: " + lVar);
    }

    public static final boolean w(e eVar) {
        C1346t.f(eVar, "<this>");
        Date date = new Date();
        if (!(eVar instanceof HotelReservationV2) && !(eVar instanceof NehopsHotelReservation)) {
            if (eVar instanceof q) {
                return !C1959z.u((c) eVar, date, null, 2, null);
            }
            if (eVar instanceof f) {
                return !C1959z.u((c) eVar, date, null, 2, null);
            }
            if (eVar instanceof o) {
                o oVar = (o) eVar;
                p pVarB = oVar.b();
                int i = pVarB == null ? -1 : a.a[pVarB.ordinal()];
                if (i == 1 || i == 2 || i == 3 || i == 4) {
                    return !C1959z.u((c) eVar, date, null, 2, null);
                }
                if (i != 5) {
                    return !C1959z.j((c) eVar);
                }
                return oVar.ge().before(date) || !C1959z.j((c) eVar);
            }
            if (eVar instanceof c) {
                return !C1959z.u((c) eVar, date, null, 2, null);
            }
            if (eVar instanceof i) {
                return ((i) eVar).f();
            }
            Date dateQ = Q(eVar);
            if (dateQ != null && dateQ.before(new Date())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean x(e eVar) {
        Date time;
        C1346t.f(eVar, "<this>");
        Calendar calendarE = E(eVar);
        if (calendarE == null || (time = calendarE.getTime()) == null) {
            return true;
        }
        return time.before(new Date());
    }

    public static final Integer y(e eVar) {
        C1346t.f(eVar, "<this>");
        if (eVar instanceof P7.c) {
            return Integer.valueOf(((P7.c) eVar).ne());
        }
        return null;
    }

    public static final String z(e eVar) {
        Entertainment entertainmentC;
        C1346t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            Restaurant restaurantKn = ((RestaurantReservationV2) eVar).kn();
            if (restaurantKn != null) {
                return C1952v.g(restaurantKn);
            }
            return null;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            Entertainment entertainmentFn = ((ShowRestaurantReservationV2) eVar).fn();
            if (entertainmentFn != null) {
                return C1952v.g(entertainmentFn);
            }
            return null;
        }
        if (eVar instanceof HotelReservationV2) {
            HotelSpot hotelSpotJn = ((HotelReservationV2) eVar).jn();
            if (hotelSpotJn != null) {
                return C1952v.g(hotelSpotJn);
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            HotelSpot hotelSpotGn = ((NehopsHotelReservation) eVar).gn();
            if (hotelSpotGn != null) {
                return C1952v.g(hotelSpotGn);
            }
            return null;
        }
        if (eVar instanceof BbqReservationV2) {
            Shop shopHn = ((BbqReservationV2) eVar).hn();
            if (shopHn != null) {
                return C1952v.g(shopHn);
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            Entertainment entertainmentFn2 = ((ShowReservationV2) eVar).fn();
            if (entertainmentFn2 != null) {
                return C1952v.g(entertainmentFn2);
            }
            return null;
        }
        if (eVar instanceof GreetingReservationV2) {
            Greeting greetingFn = ((GreetingReservationV2) eVar).fn();
            if (greetingFn != null) {
                return C1952v.g(greetingFn);
            }
            return null;
        }
        if (eVar instanceof ProgramReservationV2) {
            EventProgram eventProgramDn = ((ProgramReservationV2) eVar).dn();
            if (eventProgramDn != null) {
                return A(eventProgramDn);
            }
            return null;
        }
        if (!(eVar instanceof h) || (entertainmentC = ((h) eVar).c()) == null) {
            return null;
        }
        return C1952v.g(entertainmentC);
    }
}
