package p311xa;

import Ka.l;
import L7.EnumC1451l;
import L7.EnumC1456p;
import L7.N;
import M7.e;
import O7.WinningEntryRequest;
import Q7.h;
import R7.FastPassNonStandardInfoV2;
import R7.FastPassStandardInfoV2;
import Ua.s;
import android.content.Context;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import jp.tokyodisneyresort.portalapp.R$string;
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
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.r;
import p009a8.i;
import p088g8.f;
import p101h8.c;
import p132k0.b;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ReservationExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\n\u001a7\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0018\u001a\u00020\u0003*\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001d\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010\u001f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u001f\u0010\u0005\u001a\u0019\u0010 \u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b \u0010\u0005\u001a\u0019\u0010!\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b!\u0010\u0005\u001a\u0019\u0010\"\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\"\u0010\u0005\u001a\u0019\u0010#\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b#\u0010\u0005\u001a\u0019\u0010$\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b$\u0010\u0005\u001a\u0019\u0010%\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b%\u0010\u0005\u001a\u001b\u0010&\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b&\u0010\u0005\u001a\u001b\u0010'\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b'\u0010\u0005\u001a\u0011\u0010(\u001a\u00020\u001a*\u00020\u0000¢\u0006\u0004\b(\u0010)\"\u0015\u0010,\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u0017\u00100\u001a\u0004\u0018\u00010-*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b.\u0010/\"\u0017\u00102\u001a\u0004\u0018\u00010-*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b1\u0010/\"\u0017\u00105\u001a\u0004\u0018\u00010\f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b3\u00104\"\u0015\u00108\u001a\u00020\f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b6\u00107\"\u0015\u0010:\u001a\u00020\u001a*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b9\u0010)\"\u0017\u0010>\u001a\u0004\u0018\u00010;*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b<\u0010=\"\u0015\u0010@\u001a\u00020\u001a*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b?\u0010)\"\u0015\u0010C\u001a\u00020\b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bA\u0010B\"\u0015\u0010G\u001a\u00020\u0003*\u00020D8F¢\u0006\u0006\u001a\u0004\bE\u0010F\"\u0017\u0010J\u001a\u0004\u0018\u00010\u0003*\u00020\u00178F¢\u0006\u0006\u001a\u0004\bH\u0010I\"\u0017\u0010N\u001a\u0004\u0018\u00010K*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bL\u0010M\"\u0017\u0010J\u001a\u0004\u0018\u00010\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bO\u0010+\"\u0017\u0010Q\u001a\u0004\u0018\u00010\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bP\u0010+\"\u0017\u0010S\u001a\u0004\u0018\u00010\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bR\u0010+\"\u0015\u0010W\u001a\u00020\u001a*\u00020T8F¢\u0006\u0006\u001a\u0004\bU\u0010V\"\u0015\u0010Y\u001a\u00020\u001a*\u00020T8F¢\u0006\u0006\u001a\u0004\bX\u0010V\"\u0015\u0010[\u001a\u00020\u001a*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bZ\u0010)\"\u0017\u0010]\u001a\u0004\u0018\u00010\f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\\\u00104\"\u0017\u0010a\u001a\u0004\u0018\u00010^*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b_\u0010`\"\u0017\u0010e\u001a\u0004\u0018\u00010b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bc\u0010d\"'\u0010h\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010U*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f8F¢\u0006\u0006\u001a\u0004\bf\u0010g\"\u0015\u0010j\u001a\u00020\u001a*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bi\u0010)\"\u0015\u0010l\u001a\u00020\u001a*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bk\u0010)¨\u0006m"}, d2 = {"LM7/e;", "Landroid/content/Context;", "context", "", "D", "(LM7/e;Landroid/content/Context;)Ljava/lang/String;", "LL7/l;", "facilityCategory", "Lsa/e;", "v", "(LL7/l;)Lsa/e;", "G", "", "adultNum", "childNum", "", "childDetails", "k", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Ljava/lang/String;", "wheelChairNum", "stretcherNum", "m", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;", "B", "(Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;Landroid/content/Context;)Ljava/lang/String;", "", "isBreakLineTime", "Landroid/text/Spanned;", "L", "(LM7/e;Landroid/content/Context;Z)Landroid/text/Spanned;", "p", "r", "o", "q", "n", "J", "j", "i", "h", "V", "(LM7/e;)Z", "H", "(LM7/e;)Ljava/lang/String;", "reservationNumber", "Ljava/util/Date;", "Q", "(LM7/e;)Ljava/util/Date;", "useDateTimeInternal", "P", "useDateInternal", "y", "(LM7/e;)Ljava/lang/Integer;", "iconRes", "C", "(LM7/e;)I", "noImageRes", "w", "finished", "Ljava/util/Calendar;", "E", "(LM7/e;)Ljava/util/Calendar;", "notificationTime", "x", "hasNotificationTimePassed", "O", "(LM7/e;)Lsa/e;", "type", "Ljp/tokyodisneyresort/portalapp/domain/data/ShowReservationV2;", "l", "(Ljp/tokyodisneyresort/portalapp/domain/data/ShowReservationV2;)Ljava/lang/String;", "displaySeatNumber", "A", "(Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;)Ljava/lang/String;", "largeImage", "LL7/N;", "F", "(LM7/e;)LL7/N;", "parkType", "z", "N", "thumbnail", "I", "reservationTitle", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;", "T", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;)Z", "isOpenTicket", "U", "isPastValidTerm", "S", "isBeforeToday", "g", "areaWeight", "LQ7/h;", "t", "(LM7/e;)LQ7/h;", "facilityType", "", "u", "(LM7/e;)Ljava/lang/Long;", "facilityWeight", "s", "(Ljava/util/List;)LM7/e;", "earliest", "R", "isAllInclusive", "K", "shouldShowReservationButton", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class Q0 {

    /* JADX INFO: compiled from: ReservationExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f60589b;

        static {
            int[] iArr = new int[EnumC1456p.values().length];
            try {
                iArr[EnumC1456p.RECOVERY_FASTPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_STANDBY_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_PRIORITY_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1456p.ENTRY_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1456p.DAS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1456p.RDS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC1456p.LRT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f60588a = iArr;
            int[] iArr2 = new int[EnumC1451l.values().length];
            try {
                iArr2[EnumC1451l.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC1451l.GREETING.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC1451l.SHOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EnumC1451l.RESTAURANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[EnumC1451l.ENTERTAINMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            f60589b = iArr2;
        }
    }

    public static final String A(EventProgram eventProgram) {
        C4448t.f(eventProgram, "<this>");
        RealmString realmString = (RealmString) C4423q.n0(eventProgram.mn());
        if (realmString != null) {
            return realmString.Fn();
        }
        return null;
    }

    public static final String B(EventProgram eventProgram, Context context) {
        String string;
        C4448t.f(eventProgram, "<this>");
        C4448t.f(context, "context");
        String strJ = G0.j(eventProgram.K6(), context);
        Area areaAn = eventProgram.an();
        if (areaAn == null || (string = areaAn.getName()) == null) {
            string = context.getString(R$string.label_area_other);
            C4448t.e(string, "getString(...)");
        }
        List listN = C4423q.n(strJ, string);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (!s.i0((String) obj)) {
                arrayList.add(obj);
            }
        }
        return C4423q.v0(arrayList, "\u3000", null, null, 0, null, null, 62, null);
    }

    public static final int C(e eVar) {
        C4448t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            return ((RestaurantReservationV2) eVar).getSelectedIconRes();
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            return ((ShowRestaurantReservationV2) eVar).getSelectedIconRes();
        }
        if (eVar instanceof HotelReservationV2) {
            return ((HotelReservationV2) eVar).getSelectedIconRes();
        }
        if (eVar instanceof NehopsHotelReservation) {
            return ((NehopsHotelReservation) eVar).getSelectedIconRes();
        }
        if (eVar instanceof ShowReservationV2) {
            return ((ShowReservationV2) eVar).getSelectedIconRes();
        }
        if (eVar instanceof GreetingReservationV2) {
            return ((GreetingReservationV2) eVar).getSelectedIconRes();
        }
        if (eVar instanceof ProgramReservationV2) {
            return ((ProgramReservationV2) eVar).getSelectedIconRes();
        }
        if (eVar instanceof BbqReservationV2) {
            return ((BbqReservationV2) eVar).getSelectedIconRes();
        }
        if (eVar instanceof WinningEntryRequest) {
            return ((WinningEntryRequest) eVar).getSelectedIconRes();
        }
        if (eVar instanceof FastPassStandardInfoV2) {
            return ((FastPassStandardInfoV2) eVar).getSelectedIconRes();
        }
        if (eVar instanceof f) {
            return ((f) eVar).getSelectedIconRes();
        }
        if (eVar instanceof FastPassNonStandardInfoV2) {
            return ((FastPassNonStandardInfoV2) eVar).getSelectedIconRes();
        }
        if (eVar instanceof c) {
            return ((c) eVar).getSelectedIconRes();
        }
        if (eVar instanceof i) {
            return ((i) eVar).getSelectedIconRes();
        }
        return -1;
    }

    public static final String D(e eVar, Context context) {
        C4448t.f(eVar, "<this>");
        C4448t.f(context, "context");
        if ((eVar instanceof ShowReservationV2) || (eVar instanceof WinningEntryRequest)) {
            String string = context.getString(R$string.label_next_plan_notification_show_reservation, I(eVar));
            C4448t.e(string, "getString(...)");
            return string;
        }
        if (eVar instanceof FastPassStandardInfoV2) {
            return ((FastPassStandardInfoV2) eVar).c(context);
        }
        if (eVar instanceof f) {
            return ((f) eVar).d(context);
        }
        if (eVar instanceof FastPassNonStandardInfoV2) {
            return ((FastPassNonStandardInfoV2) eVar).d(context);
        }
        if (eVar instanceof c) {
            return ((c) eVar).c(context);
        }
        String string2 = context.getString(R$string.label_next_plan_notification, I(eVar));
        C4448t.e(string2, "getString(...)");
        return string2;
    }

    public static final Calendar E(e eVar) {
        C4448t.f(eVar, "<this>");
        if (Q(eVar) == null) {
            return null;
        }
        if (!(eVar instanceof FastPassStandardInfoV2) && ((!(eVar instanceof FastPassNonStandardInfoV2) || !A.z((FastPassNonStandardInfoV2) eVar)) && !(eVar instanceof f) && !(eVar instanceof c))) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeZone(TimeZone.getTimeZone("Asia/Tokyo"));
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.setTime(Q(eVar));
            calendar.add(12, -15);
            return calendar;
        }
        R7.c cVar = (R7.c) eVar;
        Integer contentNotificationTime = cVar.getContentNotificationTime();
        if (contentNotificationTime == null) {
            return null;
        }
        int iIntValue = contentNotificationTime.intValue();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeZone(TimeZone.getTimeZone("Asia/Tokyo"));
        calendar2.setTimeInMillis(System.currentTimeMillis());
        calendar2.setTime(cVar.getStartDateTime());
        calendar2.add(12, -iIntValue);
        return calendar2;
    }

    public static final N F(e eVar) {
        M7.a aVar;
        C4448t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            Restaurant restaurantQn = ((RestaurantReservationV2) eVar).Qn();
            if (restaurantQn != null) {
                return restaurantQn.getParkType();
            }
            return null;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            Entertainment entertainmentLn = ((ShowRestaurantReservationV2) eVar).Ln();
            if (entertainmentLn != null) {
                return entertainmentLn.getParkType();
            }
            return null;
        }
        if (eVar instanceof HotelReservationV2) {
            HotelSpot hotelSpotPn = ((HotelReservationV2) eVar).Pn();
            if (hotelSpotPn != null) {
                return hotelSpotPn.getParkType();
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            HotelSpot hotelSpotMn = ((NehopsHotelReservation) eVar).Mn();
            if (hotelSpotMn != null) {
                return hotelSpotMn.getParkType();
            }
            return null;
        }
        if (eVar instanceof BbqReservationV2) {
            Shop shopNn = ((BbqReservationV2) eVar).Nn();
            if (shopNn != null) {
                return shopNn.getParkType();
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            Entertainment entertainmentLn2 = ((ShowReservationV2) eVar).Ln();
            if (entertainmentLn2 != null) {
                return entertainmentLn2.getParkType();
            }
            return null;
        }
        if (eVar instanceof GreetingReservationV2) {
            Greeting greetingLn = ((GreetingReservationV2) eVar).Ln();
            if (greetingLn != null) {
                return greetingLn.getParkType();
            }
            return null;
        }
        if (eVar instanceof ProgramReservationV2) {
            EventProgram eventProgramJn = ((ProgramReservationV2) eVar).Jn();
            if (eventProgramJn != null) {
                return eventProgramJn.K6();
            }
            return null;
        }
        if (eVar instanceof WinningEntryRequest) {
            Entertainment entertainment = ((WinningEntryRequest) eVar).getEntertainment();
            if (entertainment != null) {
                return entertainment.getParkType();
            }
            return null;
        }
        if (eVar instanceof FastPassStandardInfoV2) {
            return ((FastPassStandardInfoV2) eVar).getFacility().getParkType();
        }
        if (eVar instanceof f) {
            return ((f) eVar).getParkType();
        }
        if (eVar instanceof FastPassNonStandardInfoV2) {
            FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) eVar;
            if (!A.z(fastPassNonStandardInfoV2) || (aVar = (M7.a) C4423q.n0(fastPassNonStandardInfoV2.a())) == null) {
                return null;
            }
            return aVar.getParkType();
        }
        if (eVar instanceof c) {
            return ((c) eVar).getFacility().getParkType();
        }
        if (eVar instanceof i) {
            return ((i) eVar).getParkType();
        }
        return null;
    }

    private static final p246sa.e G(EnumC1451l enumC1451l) {
        int i10 = enumC1451l == null ? -1 : a.f60589b[enumC1451l.ordinal()];
        if (i10 == 1) {
            return p246sa.e.PREMIER_ACCESS_ATTRACTION;
        }
        if (i10 == 2) {
            return p246sa.e.PREMIER_ACCESS_GREETING;
        }
        if (i10 == 5) {
            return p246sa.e.PREMIER_ACCESS_ENTERTAINMENT;
        }
        throw new IllegalStateException("Error facilityCategory: " + enumC1451l);
    }

    public static final String H(e eVar) {
        C4448t.f(eVar, "<this>");
        if (eVar instanceof M7.f) {
            return ((M7.f) eVar).getReceiptNo();
        }
        if (eVar instanceof NehopsHotelReservation) {
            return ((NehopsHotelReservation) eVar).Nn();
        }
        throw new IllegalStateException("Unknown reservation: " + eVar);
    }

    public static final String I(e eVar) {
        M7.a aVar;
        C4448t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            return ((RestaurantReservationV2) eVar).Mn();
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            return ((ShowRestaurantReservationV2) eVar).Mn();
        }
        if (eVar instanceof HotelReservationV2) {
            return ((HotelReservationV2) eVar).Nn();
        }
        if (eVar instanceof NehopsHotelReservation) {
            return ((NehopsHotelReservation) eVar).Kn();
        }
        if (eVar instanceof BbqReservationV2) {
            return ((BbqReservationV2) eVar).In();
        }
        if (eVar instanceof ShowReservationV2) {
            return ((ShowReservationV2) eVar).Tn();
        }
        if (eVar instanceof GreetingReservationV2) {
            return ((GreetingReservationV2) eVar).Mn();
        }
        if (eVar instanceof ProgramReservationV2) {
            return ((ProgramReservationV2) eVar).Kn();
        }
        if (eVar instanceof WinningEntryRequest) {
            return ((WinningEntryRequest) eVar).getShowName();
        }
        if (eVar instanceof FastPassStandardInfoV2) {
            return ((FastPassStandardInfoV2) eVar).getFacility().getName();
        }
        if (eVar instanceof f) {
            return ((f) eVar).getFacility().getName();
        }
        if (eVar instanceof FastPassNonStandardInfoV2) {
            FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) eVar;
            if (!A.z(fastPassNonStandardInfoV2) || (aVar = (M7.a) C4423q.n0(fastPassNonStandardInfoV2.a())) == null) {
                return null;
            }
            return aVar.getName();
        }
        if (eVar instanceof c) {
            return ((c) eVar).getFacility().getName();
        }
        if (eVar instanceof i) {
            return ((i) eVar).getFacility().getName();
        }
        return null;
    }

    public static final String J(e eVar, Context context) {
        Integer numValueOf;
        String strA;
        C4448t.f(eVar, "<this>");
        C4448t.f(context, "context");
        if (eVar instanceof GreetingReservationV2) {
            numValueOf = Integer.valueOf(((GreetingReservationV2) eVar).Qn());
        } else if (eVar instanceof ProgramReservationV2) {
            numValueOf = Integer.valueOf(((ProgramReservationV2) eVar).On());
        } else if (eVar instanceof ShowReservationV2) {
            numValueOf = Integer.valueOf(((ShowReservationV2) eVar).Sn());
        } else {
            numValueOf = eVar instanceof ShowRestaurantReservationV2 ? Integer.valueOf(((ShowRestaurantReservationV2) eVar).Rn()) : null;
        }
        return (numValueOf == null || (strA = H0.INSTANCE.a(context, numValueOf.intValue())) == null) ? "" : strA;
    }

    public static final boolean K(e eVar) {
        C4448t.f(eVar, "<this>");
        return eVar.getOwner() && eVar.getUrl() != null;
    }

    public static final Spanned L(e eVar, Context context, boolean z10) {
        String strJ;
        String string;
        C4448t.f(eVar, "<this>");
        C4448t.f(context, "context");
        if (!(eVar instanceof ShowReservationV2) && !(eVar instanceof WinningEntryRequest)) {
            string = "";
            if ((eVar instanceof HotelReservationV2) || (eVar instanceof NehopsHotelReservation)) {
                String strR = r(eVar, context);
                if (strR.length() > 0) {
                    string = context.getString(R$string.label_card_start_time_hotel_reservation, strR);
                }
            } else if ((eVar instanceof ShowRestaurantReservationV2) || (eVar instanceof GreetingReservationV2) || (eVar instanceof ProgramReservationV2)) {
                String strR2 = r(eVar, context);
                if (strR2.length() > 0) {
                    strJ = context.getString(R$string.label_card_start_time_reservation, strR2);
                    C4448t.c(strJ);
                } else {
                    strJ = J(eVar, context);
                }
            } else if (eVar instanceof FastPassStandardInfoV2) {
                R7.c cVar = (R7.c) eVar;
                string = context.getString(R$string.label_card_start_time_fastpass, A.h(cVar, context), A.c(cVar, context));
            } else if (eVar instanceof f) {
                int i10 = ((f) eVar).getFacilityCategory() == EnumC1451l.ENTERTAINMENT ? R$string.label_card_start_time_show_dpa : R$string.label_card_start_time_dpa;
                R7.c cVar2 = (R7.c) eVar;
                string = context.getString(i10, A.h(cVar2, context), A.c(cVar2, context));
            } else if (eVar instanceof FastPassNonStandardInfoV2) {
                FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) eVar;
                EnumC1456p fastPassNonStandardType = fastPassNonStandardInfoV2.getFastPassNonStandardType();
                switch (fastPassNonStandardType == null ? -1 : a.f60588a[fastPassNonStandardType.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        R7.c cVar3 = (R7.c) eVar;
                        string = context.getString(R$string.label_card_start_time_fastpass, A.h(cVar3, context), A.c(cVar3, context));
                        C4448t.c(string);
                        break;
                    case 5:
                    case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        string = context.getString(R$string.label_card_start_time_fastpass_das_lrt, A.h((R7.c) eVar, context));
                        C4448t.c(string);
                        break;
                    default:
                        String strE = A.e(fastPassNonStandardInfoV2, context);
                        if (strE != null && (strJ = context.getString(R$string.label_bold, strE)) != null) {
                        }
                        break;
                }
            } else if (eVar instanceof c) {
                R7.c cVar4 = (R7.c) eVar;
                string = context.getString(R$string.label_card_start_time_fastpass, A.h(cVar4, context), A.c(cVar4, context));
            } else if (eVar instanceof i) {
                int i11 = R$string.label_card_start_time_mobile_order;
                i iVar = (i) eVar;
                Date dateE = iVar.getStartAt();
                String string2 = context.getString(R$string.label_time);
                C4448t.e(string2, "getString(...)");
                String strA = O.a(dateE, string2);
                Date dateB = iVar.getEndAt();
                String string3 = context.getString(R$string.label_time);
                C4448t.e(string3, "getString(...)");
                string = context.getString(i11, strA, O.a(dateB, string3));
            } else {
                String strR3 = r(eVar, context);
                if (strR3.length() > 0) {
                    string = context.getString(R$string.label_card_start_time_reservation, strR3);
                }
            }
            Spanned spannedA = b.a(string, 63);
            C4448t.e(spannedA, "fromHtml(...)");
            return spannedA;
        }
        String strQ = q(eVar, context);
        String strN = n(eVar, context);
        if (strQ.length() > 0 && strN.length() > 0) {
            strJ = context.getString(z10 ? R$string.label_conflict_reservation_show_time : R$string.label_card_start_time_show_reservation, strQ, strN);
            C4448t.c(strJ);
        } else if (strQ.length() > 0) {
            strJ = context.getString(R$string.label_card_start_time_show_reservation_entrance_date, strQ);
            C4448t.c(strJ);
        } else if (strN.length() > 0) {
            strJ = context.getString(R$string.label_card_start_time_show_reservation_entrance_start, strN);
            C4448t.c(strJ);
        } else {
            strJ = J(eVar, context);
        }
        string = strJ;
        Spanned spannedA2 = b.a(string, 63);
        C4448t.e(spannedA2, "fromHtml(...)");
        return spannedA2;
    }

    public static /* synthetic */ Spanned M(e eVar, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return L(eVar, context, z10);
    }

    public static final String N(e eVar) {
        M7.a aVar;
        C4448t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            Restaurant restaurantQn = ((RestaurantReservationV2) eVar).Qn();
            if (restaurantQn != null) {
                return restaurantQn.Hh();
            }
            return null;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            Entertainment entertainmentLn = ((ShowRestaurantReservationV2) eVar).Ln();
            if (entertainmentLn != null) {
                return entertainmentLn.Hh();
            }
            return null;
        }
        if (eVar instanceof HotelReservationV2) {
            HotelSpot hotelSpotPn = ((HotelReservationV2) eVar).Pn();
            if (hotelSpotPn != null) {
                return hotelSpotPn.Hh();
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            HotelSpot hotelSpotMn = ((NehopsHotelReservation) eVar).Mn();
            if (hotelSpotMn != null) {
                return hotelSpotMn.Hh();
            }
            return null;
        }
        if (eVar instanceof BbqReservationV2) {
            Shop shopNn = ((BbqReservationV2) eVar).Nn();
            if (shopNn != null) {
                return shopNn.Hh();
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            Entertainment entertainmentLn2 = ((ShowReservationV2) eVar).Ln();
            if (entertainmentLn2 != null) {
                return entertainmentLn2.Hh();
            }
            return null;
        }
        if (eVar instanceof GreetingReservationV2) {
            Greeting greetingLn = ((GreetingReservationV2) eVar).Ln();
            if (greetingLn != null) {
                return greetingLn.Hh();
            }
            return null;
        }
        if (eVar instanceof ProgramReservationV2) {
            EventProgram eventProgramJn = ((ProgramReservationV2) eVar).Jn();
            if (eventProgramJn != null) {
                return eventProgramJn.Hh();
            }
            return null;
        }
        if (eVar instanceof WinningEntryRequest) {
            Entertainment entertainment = ((WinningEntryRequest) eVar).getEntertainment();
            if (entertainment != null) {
                return entertainment.Hh();
            }
            return null;
        }
        if (eVar instanceof FastPassStandardInfoV2) {
            return ((FastPassStandardInfoV2) eVar).getFacility().Hh();
        }
        if (eVar instanceof f) {
            return ((f) eVar).getFacility().Hh();
        }
        if (eVar instanceof FastPassNonStandardInfoV2) {
            FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) eVar;
            if (!A.z(fastPassNonStandardInfoV2) || (aVar = (M7.a) C4423q.n0(fastPassNonStandardInfoV2.a())) == null) {
                return null;
            }
            return aVar.Hh();
        }
        if (eVar instanceof c) {
            return ((c) eVar).getFacility().Hh();
        }
        if (eVar instanceof i) {
            return ((i) eVar).getFacility().Hh();
        }
        return null;
    }

    public static final p246sa.e O(e eVar) {
        C4448t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            return p246sa.e.RESTAURANT;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            return p246sa.e.SHOW_RESTAURANT;
        }
        if (eVar instanceof HotelReservationV2) {
            return p246sa.e.HOTEL;
        }
        if (eVar instanceof NehopsHotelReservation) {
            return p246sa.e.NEHOPS_HOTEL;
        }
        if (eVar instanceof BbqReservationV2) {
            return p246sa.e.BBQ;
        }
        if (eVar instanceof ShowReservationV2) {
            return p246sa.e.SHOW;
        }
        if (eVar instanceof GreetingReservationV2) {
            return p246sa.e.GREETING;
        }
        if (eVar instanceof ProgramReservationV2) {
            return p246sa.e.PROGRAM;
        }
        if (eVar instanceof WinningEntryRequest) {
            return p246sa.e.SHOW;
        }
        if (eVar instanceof FastPassStandardInfoV2) {
            return v(((FastPassStandardInfoV2) eVar).getFacilityCategory());
        }
        if (eVar instanceof f) {
            return G(((f) eVar).getFacilityCategory());
        }
        if (!(eVar instanceof FastPassNonStandardInfoV2)) {
            if (eVar instanceof c) {
                return p246sa.e.PRIORITY_PASS;
            }
            if (eVar instanceof i) {
                return p246sa.e.MOBILE_ORDER;
            }
            throw new IllegalStateException("Unknown reservation: " + eVar);
        }
        FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) eVar;
        EnumC1456p fastPassNonStandardType = fastPassNonStandardInfoV2.getFastPassNonStandardType();
        switch (fastPassNonStandardType == null ? -1 : a.f60588a[fastPassNonStandardType.ordinal()]) {
            case 1:
            case 3:
                return p246sa.e.PRIORITY_PASS;
            case 2:
                return p246sa.e.STANDBY_PASS_ATTRACTION;
            case 4:
                return C4423q.n0(fastPassNonStandardInfoV2.a()) instanceof Greeting ? p246sa.e.STANDBY_PASS_GREETING : p246sa.e.STANDBY_PASS_ATTRACTION;
            case 5:
                return p246sa.e.FASTPASS_DAS;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return p246sa.e.FASTPASS_RDS;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return p246sa.e.FASTPASS_LRT;
            default:
                return p246sa.e.FASTPASS_PRIORITY;
        }
    }

    public static final Date P(e eVar) {
        C4448t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            return ((RestaurantReservationV2) eVar).Tn();
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            return ((ShowRestaurantReservationV2) eVar).Tn();
        }
        if (eVar instanceof HotelReservationV2) {
            return ((HotelReservationV2) eVar).Vn();
        }
        if (eVar instanceof NehopsHotelReservation) {
            return ((NehopsHotelReservation) eVar).Rn();
        }
        if (eVar instanceof ShowReservationV2) {
            return ((ShowReservationV2) eVar).Un();
        }
        if (eVar instanceof GreetingReservationV2) {
            return ((GreetingReservationV2) eVar).Rn();
        }
        if (eVar instanceof ProgramReservationV2) {
            return ((ProgramReservationV2) eVar).Pn();
        }
        if (eVar instanceof BbqReservationV2) {
            return ((BbqReservationV2) eVar).Pn();
        }
        if (eVar instanceof TicketReservationV2) {
            return ((TicketReservationV2) eVar).On();
        }
        if (eVar instanceof WinningEntryRequest) {
            return ((WinningEntryRequest) eVar).getUseDateTime();
        }
        if (eVar instanceof FastPassStandardInfoV2) {
            return ((FastPassStandardInfoV2) eVar).getOperationalDate();
        }
        if (eVar instanceof f) {
            return ((f) eVar).getOperationalDate();
        }
        if (eVar instanceof FastPassNonStandardInfoV2) {
            return ((FastPassNonStandardInfoV2) eVar).getReturnStartDate();
        }
        if (eVar instanceof c) {
            return ((c) eVar).getOperationalDate();
        }
        if (eVar instanceof i) {
            return C5737p.j(((i) eVar).getStartAt());
        }
        return null;
    }

    public static final Date Q(e eVar) {
        C4448t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            return ((RestaurantReservationV2) eVar).Un();
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            return ((ShowRestaurantReservationV2) eVar).Un();
        }
        if (eVar instanceof HotelReservationV2) {
            HotelRoom hotelRoomOn = ((HotelReservationV2) eVar).On();
            if (hotelRoomOn != null) {
                return hotelRoomOn.Fn();
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            NehopsHotelRoom nehopsHotelRoomLn = ((NehopsHotelReservation) eVar).Ln();
            if (nehopsHotelRoomLn != null) {
                return nehopsHotelRoomLn.Fn();
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            return ((ShowReservationV2) eVar).Vn();
        }
        if (eVar instanceof GreetingReservationV2) {
            return ((GreetingReservationV2) eVar).Sn();
        }
        if (eVar instanceof ProgramReservationV2) {
            return ((ProgramReservationV2) eVar).Qn();
        }
        if (eVar instanceof BbqReservationV2) {
            return ((BbqReservationV2) eVar).Qn();
        }
        if (eVar instanceof TicketReservationV2) {
            return ((TicketReservationV2) eVar).On();
        }
        if (eVar instanceof WinningEntryRequest) {
            return ((WinningEntryRequest) eVar).getUseDateTime();
        }
        if (eVar instanceof FastPassStandardInfoV2) {
            return ((FastPassStandardInfoV2) eVar).getStartDateTime();
        }
        if (eVar instanceof f) {
            return ((f) eVar).getStartDateTime();
        }
        if (eVar instanceof FastPassNonStandardInfoV2) {
            return ((FastPassNonStandardInfoV2) eVar).getStartDateTime();
        }
        if (eVar instanceof c) {
            return ((c) eVar).getStartDateTime();
        }
        if (eVar instanceof i) {
            return ((i) eVar).getStartAt();
        }
        return null;
    }

    public static final boolean R(e eVar) {
        C4448t.f(eVar, "<this>");
        if (eVar instanceof M7.f) {
            return ((M7.f) eVar).getAllInclusive();
        }
        if (eVar instanceof NehopsHotelReservation) {
            return false;
        }
        throw new IllegalStateException("Unknown reservation: " + eVar);
    }

    public static final boolean S(e eVar) {
        C4448t.f(eVar, "<this>");
        Date dateP = P(eVar);
        return dateP != null && C5737p.e(dateP, new Date());
    }

    public static final boolean T(TicketReservationV2 ticketReservationV2) {
        C4448t.f(ticketReservationV2, "<this>");
        return C4448t.a(ticketReservationV2.Jn(), Boolean.TRUE);
    }

    public static final boolean U(TicketReservationV2 ticketReservationV2) {
        C4448t.f(ticketReservationV2, "<this>");
        Integer numQn = ticketReservationV2.Qn();
        if (numQn == null) {
            return false;
        }
        return C5737p.a(ticketReservationV2.On(), numQn.intValue()).before(r.b());
    }

    public static final boolean V(e eVar) {
        C4448t.f(eVar, "<this>");
        if (eVar instanceof HotelReservationV2) {
            HotelRoom hotelRoomOn = ((HotelReservationV2) eVar).On();
            if ((hotelRoomOn != null ? hotelRoomOn.Fn() : null) == null) {
                return false;
            }
        }
        return (!(eVar instanceof FastPassStandardInfoV2) || A.j((R7.c) eVar)) && (!(eVar instanceof f) || A.j((R7.c) eVar)) && ((!(eVar instanceof FastPassNonStandardInfoV2) || A.z((FastPassNonStandardInfoV2) eVar)) && !(((eVar instanceof c) && !A.j((R7.c) eVar)) || Q(eVar) == null || x(eVar) || E(eVar) == null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(RealmString realmString) {
        return realmString.Fn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable e(e it) {
        C4448t.f(it, "it");
        return Boolean.valueOf(Q(it) == null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable f(e it) {
        C4448t.f(it, "it");
        return Q(it);
    }

    public static final Integer g(e eVar) {
        Area areaAn;
        C4448t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            Restaurant restaurantQn = ((RestaurantReservationV2) eVar).Qn();
            if (restaurantQn != null) {
                return C5750w.b(restaurantQn);
            }
            return null;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            Restaurant restaurantQn2 = ((ShowRestaurantReservationV2) eVar).Qn();
            if (restaurantQn2 != null) {
                return C5750w.b(restaurantQn2);
            }
            return null;
        }
        if (eVar instanceof HotelReservationV2) {
            HotelSpot hotelSpotPn = ((HotelReservationV2) eVar).Pn();
            if (hotelSpotPn != null) {
                return C5750w.b(hotelSpotPn);
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            HotelSpot hotelSpotMn = ((NehopsHotelReservation) eVar).Mn();
            if (hotelSpotMn != null) {
                return C5750w.b(hotelSpotMn);
            }
            return null;
        }
        if (eVar instanceof BbqReservationV2) {
            Shop shopNn = ((BbqReservationV2) eVar).Nn();
            if (shopNn != null) {
                return C5750w.b(shopNn);
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            Entertainment entertainmentLn = ((ShowReservationV2) eVar).Ln();
            if (entertainmentLn != null) {
                return C5750w.b(entertainmentLn);
            }
            return null;
        }
        if (eVar instanceof GreetingReservationV2) {
            Greeting greetingLn = ((GreetingReservationV2) eVar).Ln();
            if (greetingLn != null) {
                return C5750w.b(greetingLn);
            }
            return null;
        }
        if (eVar instanceof ProgramReservationV2) {
            EventProgram eventProgramJn = ((ProgramReservationV2) eVar).Jn();
            if (eventProgramJn == null || (areaAn = eventProgramJn.an()) == null) {
                return null;
            }
            return Integer.valueOf(areaAn.Fn());
        }
        if (eVar instanceof WinningEntryRequest) {
            Entertainment entertainment = ((WinningEntryRequest) eVar).getEntertainment();
            if (entertainment != null) {
                return C5750w.b(entertainment);
            }
            return null;
        }
        if (eVar instanceof TicketReservationV2) {
            return null;
        }
        if (eVar instanceof FastPassStandardInfoV2) {
            return C5750w.b(((FastPassStandardInfoV2) eVar).getFacility());
        }
        if (eVar instanceof f) {
            return C5750w.b(((f) eVar).getFacility());
        }
        if (eVar instanceof c) {
            return C5750w.b(((c) eVar).getFacility());
        }
        if (eVar instanceof i) {
            return C5750w.b(((i) eVar).getFacility());
        }
        return null;
    }

    public static final String h(e eVar, Context context) {
        C4448t.f(eVar, "<this>");
        C4448t.f(context, "context");
        if (eVar instanceof FastPassStandardInfoV2) {
            return context.getString(R$string.label_my_tab_fastpass_ticket);
        }
        if (eVar instanceof f) {
            return context.getString(R$string.label_my_tab_fastpass_ticket);
        }
        if (eVar instanceof FastPassNonStandardInfoV2) {
            EnumC1456p fastPassNonStandardType = ((FastPassNonStandardInfoV2) eVar).getFastPassNonStandardType();
            int i10 = fastPassNonStandardType == null ? -1 : a.f60588a[fastPassNonStandardType.ordinal()];
            return (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? context.getString(R$string.label_my_tab_fastpass_ticket) : context.getString(R$string.label_my_tab_show_pass);
        }
        if (eVar instanceof WinningEntryRequest) {
            return context.getString(R$string.label_my_tab_show_pass);
        }
        if (eVar instanceof c) {
            return context.getString(R$string.label_my_tab_fastpass_ticket);
        }
        return null;
    }

    private static final String i(e eVar, Context context) {
        String string;
        Date dateP = P(eVar);
        if (dateP == null) {
            return "";
        }
        String string2 = context.getString(R$string.label_date_format_5);
        C4448t.e(string2, "getString(...)");
        String strA = O.a(dateP, string2);
        return (strA == null || (string = context.getString(R$string.label_reservation_detail_date_and_performance_count_format, strA, J(eVar, context))) == null) ? "" : string;
    }

    public static final String j(e eVar, Context context) {
        C4448t.f(eVar, "<this>");
        C4448t.f(context, "context");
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
                String string = context.getString(R$string.label_date_format_5);
                C4448t.e(string, "getString(...)");
                strA = O.a(dateP, string);
            }
            if (strA != null) {
                return strA;
            }
        }
        return i(eVar, context);
    }

    public static final String k(Context context, Integer num, Integer num2, List<String> childDetails) {
        C4448t.f(context, "context");
        C4448t.f(childDetails, "childDetails");
        String string = context.getString(R$string.label_separator);
        C4448t.e(string, "getString(...)");
        ArrayList arrayList = new ArrayList();
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                arrayList.add(context.getString(R$string.label_reservation_detail_restaurant_adult, Integer.valueOf(num.intValue())));
            }
        }
        if (num2 != null) {
            if (num2.intValue() <= 0) {
                num2 = null;
            }
            if (num2 != null) {
                String string2 = context.getString(R$string.label_reservation_detail_restaurant_child, Integer.valueOf(num2.intValue()));
                C4448t.e(string2, "getString(...)");
                List<String> list = childDetails.isEmpty() ? null : childDetails;
                if (list != null) {
                    string2 = ((Object) string2) + " （" + C4423q.v0(list, string, null, null, 0, null, null, 62, null) + "）";
                }
                arrayList.add(string2);
            }
        }
        return C4423q.v0(arrayList, string, null, null, 0, null, null, 62, null);
    }

    public static final String l(ShowReservationV2 showReservationV2) {
        C4448t.f(showReservationV2, "<this>");
        return C4423q.v0(showReservationV2.Rn(), ",", null, null, 0, null, new l() { // from class: xa.N0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Q0.d((RealmString) obj);
            }
        }, 30, null);
    }

    public static final String m(Context context, Integer num, Integer num2) {
        C4448t.f(context, "context");
        ArrayList arrayList = new ArrayList();
        if (num != null) {
            if ((num.intValue() > 0 ? num : null) != null) {
                arrayList.add(context.getString(R$string.label_reservation_detail_service_wheel_chair, num));
            }
        }
        if (num2 != null) {
            if ((num2.intValue() > 0 ? num2 : null) != null) {
                arrayList.add(context.getString(R$string.label_reservation_detail_service_stretcher, num2));
            }
        }
        String string = context.getString(R$string.label_separator);
        C4448t.e(string, "getString(...)");
        return C4423q.v0(arrayList, string, null, null, 0, null, null, 62, null);
    }

    public static final String n(e eVar, Context context) {
        Date useDateTime;
        C4448t.f(eVar, "<this>");
        C4448t.f(context, "context");
        if (eVar instanceof ShowReservationV2) {
            useDateTime = ((ShowReservationV2) eVar).Vn();
        } else {
            useDateTime = eVar instanceof WinningEntryRequest ? ((WinningEntryRequest) eVar).getUseDateTime() : null;
        }
        if (useDateTime == null) {
            return "";
        }
        String string = context.getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        return O.a(useDateTime, string);
    }

    public static final String o(e eVar, Context context) {
        C4448t.f(eVar, "<this>");
        C4448t.f(context, "context");
        Date dateQ = Q(eVar);
        if (dateQ == null) {
            return "";
        }
        String string = context.getString(R$string.label_date_format_8);
        C4448t.e(string, "getString(...)");
        String strA = O.a(dateQ, string);
        return strA == null ? "" : strA;
    }

    public static final String p(e eVar, Context context) {
        C4448t.f(eVar, "<this>");
        C4448t.f(context, "context");
        if (eVar instanceof RestaurantReservationV2) {
            String string = context.getString(R$string.label_reservation_detail_reservation_date_time);
            C4448t.e(string, "getString(...)");
            return string;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            String string2 = context.getString(R$string.label_reservation_detail_reservation_date_time);
            C4448t.e(string2, "getString(...)");
            return string2;
        }
        if ((eVar instanceof HotelReservationV2) || (eVar instanceof NehopsHotelReservation)) {
            String string3 = context.getString(R$string.label_reservation_detail_check_in);
            C4448t.e(string3, "getString(...)");
            return string3;
        }
        if (eVar instanceof BbqReservationV2) {
            String string4 = context.getString(R$string.label_reservation_detail_reservation_date_time);
            C4448t.e(string4, "getString(...)");
            return string4;
        }
        if (eVar instanceof GreetingReservationV2) {
            String string5 = context.getString(R$string.label_reservation_detail_reservation_date_time);
            C4448t.e(string5, "getString(...)");
            return string5;
        }
        if (!(eVar instanceof ProgramReservationV2)) {
            return "";
        }
        String string6 = context.getString(R$string.label_reservation_detail_reservation_date_time);
        C4448t.e(string6, "getString(...)");
        return string6;
    }

    public static final String q(e eVar, Context context) {
        Date entranceDateTime;
        C4448t.f(eVar, "<this>");
        C4448t.f(context, "context");
        if (eVar instanceof ShowReservationV2) {
            entranceDateTime = ((ShowReservationV2) eVar).Mn();
        } else {
            entranceDateTime = eVar instanceof WinningEntryRequest ? ((WinningEntryRequest) eVar).getEntranceDateTime() : null;
        }
        if (entranceDateTime == null) {
            return "";
        }
        String string = context.getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        return O.a(entranceDateTime, string);
    }

    public static final String r(e eVar, Context context) {
        C4448t.f(eVar, "<this>");
        C4448t.f(context, "context");
        Date dateQ = Q(eVar);
        if (dateQ == null) {
            return "";
        }
        String string = context.getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        return O.a(dateQ, string);
    }

    public static final <T extends e> e s(List<? extends T> list) {
        C4448t.f(list, "<this>");
        return (e) C4423q.n0(C4423q.T0(list, Ba.a.b(new l() { // from class: xa.O0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Q0.e((e) obj);
            }
        }, new l() { // from class: xa.P0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Q0.f((e) obj);
            }
        })));
    }

    public static final h t(e eVar) {
        C4448t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            Restaurant restaurantQn = ((RestaurantReservationV2) eVar).Qn();
            if (restaurantQn != null) {
                return C5750w.e(restaurantQn);
            }
            return null;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            Restaurant restaurantQn2 = ((ShowRestaurantReservationV2) eVar).Qn();
            if (restaurantQn2 != null) {
                return C5750w.e(restaurantQn2);
            }
            return null;
        }
        if (eVar instanceof HotelReservationV2) {
            HotelSpot hotelSpotPn = ((HotelReservationV2) eVar).Pn();
            if (hotelSpotPn != null) {
                return C5750w.e(hotelSpotPn);
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            HotelSpot hotelSpotMn = ((NehopsHotelReservation) eVar).Mn();
            if (hotelSpotMn != null) {
                return C5750w.e(hotelSpotMn);
            }
            return null;
        }
        if (eVar instanceof BbqReservationV2) {
            Shop shopNn = ((BbqReservationV2) eVar).Nn();
            if (shopNn != null) {
                return C5750w.e(shopNn);
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            Entertainment entertainmentLn = ((ShowReservationV2) eVar).Ln();
            if (entertainmentLn != null) {
                return C5750w.e(entertainmentLn);
            }
            return null;
        }
        if (eVar instanceof GreetingReservationV2) {
            Greeting greetingLn = ((GreetingReservationV2) eVar).Ln();
            if (greetingLn != null) {
                return C5750w.e(greetingLn);
            }
            return null;
        }
        if (eVar instanceof WinningEntryRequest) {
            Entertainment entertainment = ((WinningEntryRequest) eVar).getEntertainment();
            if (entertainment != null) {
                return C5750w.e(entertainment);
            }
            return null;
        }
        if (eVar instanceof TicketReservationV2) {
            return null;
        }
        if (eVar instanceof FastPassStandardInfoV2) {
            return C5750w.e(((FastPassStandardInfoV2) eVar).getFacility());
        }
        if (eVar instanceof c) {
            return C5750w.e(((c) eVar).getFacility());
        }
        return null;
    }

    public static final Long u(e eVar) {
        C4448t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            Restaurant restaurantQn = ((RestaurantReservationV2) eVar).Qn();
            if (restaurantQn != null) {
                return Long.valueOf(restaurantQn.U9());
            }
            return null;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            Restaurant restaurantQn2 = ((ShowRestaurantReservationV2) eVar).Qn();
            if (restaurantQn2 != null) {
                return Long.valueOf(restaurantQn2.U9());
            }
            return null;
        }
        if (eVar instanceof HotelReservationV2) {
            HotelSpot hotelSpotPn = ((HotelReservationV2) eVar).Pn();
            if (hotelSpotPn != null) {
                return Long.valueOf(hotelSpotPn.U9());
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            HotelSpot hotelSpotMn = ((NehopsHotelReservation) eVar).Mn();
            if (hotelSpotMn != null) {
                return Long.valueOf(hotelSpotMn.U9());
            }
            return null;
        }
        if (eVar instanceof BbqReservationV2) {
            Shop shopNn = ((BbqReservationV2) eVar).Nn();
            if (shopNn != null) {
                return Long.valueOf(shopNn.U9());
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            Entertainment entertainmentLn = ((ShowReservationV2) eVar).Ln();
            if (entertainmentLn != null) {
                return Long.valueOf(entertainmentLn.U9());
            }
            return null;
        }
        if (eVar instanceof GreetingReservationV2) {
            Greeting greetingLn = ((GreetingReservationV2) eVar).Ln();
            if (greetingLn != null) {
                return Long.valueOf(greetingLn.U9());
            }
            return null;
        }
        if (eVar instanceof WinningEntryRequest) {
            Entertainment entertainment = ((WinningEntryRequest) eVar).getEntertainment();
            if (entertainment != null) {
                return Long.valueOf(entertainment.U9());
            }
            return null;
        }
        if (eVar instanceof TicketReservationV2) {
            return null;
        }
        if (eVar instanceof FastPassStandardInfoV2) {
            return Long.valueOf(((FastPassStandardInfoV2) eVar).getFacility().U9());
        }
        if (eVar instanceof f) {
            return Long.valueOf(((f) eVar).getFacility().U9());
        }
        if (eVar instanceof c) {
            return Long.valueOf(((c) eVar).getFacility().U9());
        }
        if (eVar instanceof i) {
            return Long.valueOf(((i) eVar).getFacility().U9());
        }
        return null;
    }

    private static final p246sa.e v(EnumC1451l enumC1451l) {
        int i10 = enumC1451l == null ? -1 : a.f60589b[enumC1451l.ordinal()];
        if (i10 == 1) {
            return p246sa.e.STANDBY_PASS_ATTRACTION;
        }
        if (i10 == 2) {
            return p246sa.e.STANDBY_PASS_GREETING;
        }
        if (i10 == 3) {
            return p246sa.e.STANDBY_PASS_SHOP;
        }
        if (i10 == 4) {
            return p246sa.e.STANDBY_PASS_RESTAURANT;
        }
        throw new IllegalStateException("Error FacilityCategory: " + enumC1451l);
    }

    public static final boolean w(e eVar) {
        C4448t.f(eVar, "<this>");
        Date date = new Date();
        if (!(eVar instanceof HotelReservationV2) && !(eVar instanceof NehopsHotelReservation)) {
            if (eVar instanceof FastPassStandardInfoV2) {
                return !A.u((R7.c) eVar, date, null, 2, null);
            }
            if (eVar instanceof f) {
                return !A.u((R7.c) eVar, date, null, 2, null);
            }
            if (eVar instanceof FastPassNonStandardInfoV2) {
                FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) eVar;
                EnumC1456p fastPassNonStandardType = fastPassNonStandardInfoV2.getFastPassNonStandardType();
                int i10 = fastPassNonStandardType == null ? -1 : a.f60588a[fastPassNonStandardType.ordinal()];
                if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                    return !A.u((R7.c) eVar, date, null, 2, null);
                }
                if (i10 != 5) {
                    return !A.j((R7.c) eVar);
                }
                return fastPassNonStandardInfoV2.getEndDateTime().before(date) || !A.j((R7.c) eVar);
            }
            if (eVar instanceof c) {
                return !A.u((R7.c) eVar, date, null, 2, null);
            }
            if (eVar instanceof i) {
                return ((i) eVar).getIsEnded();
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
        C4448t.f(eVar, "<this>");
        Calendar calendarE = E(eVar);
        if (calendarE == null || (time = calendarE.getTime()) == null) {
            return true;
        }
        return time.before(new Date());
    }

    public static final Integer y(e eVar) {
        C4448t.f(eVar, "<this>");
        if (eVar instanceof M7.c) {
            return Integer.valueOf(((M7.c) eVar).getIconRes());
        }
        return null;
    }

    public static final String z(e eVar) {
        Entertainment entertainment;
        C4448t.f(eVar, "<this>");
        if (eVar instanceof RestaurantReservationV2) {
            Restaurant restaurantQn = ((RestaurantReservationV2) eVar).Qn();
            if (restaurantQn != null) {
                return C5750w.g(restaurantQn);
            }
            return null;
        }
        if (eVar instanceof ShowRestaurantReservationV2) {
            Entertainment entertainmentLn = ((ShowRestaurantReservationV2) eVar).Ln();
            if (entertainmentLn != null) {
                return C5750w.g(entertainmentLn);
            }
            return null;
        }
        if (eVar instanceof HotelReservationV2) {
            HotelSpot hotelSpotPn = ((HotelReservationV2) eVar).Pn();
            if (hotelSpotPn != null) {
                return C5750w.g(hotelSpotPn);
            }
            return null;
        }
        if (eVar instanceof NehopsHotelReservation) {
            HotelSpot hotelSpotMn = ((NehopsHotelReservation) eVar).Mn();
            if (hotelSpotMn != null) {
                return C5750w.g(hotelSpotMn);
            }
            return null;
        }
        if (eVar instanceof BbqReservationV2) {
            Shop shopNn = ((BbqReservationV2) eVar).Nn();
            if (shopNn != null) {
                return C5750w.g(shopNn);
            }
            return null;
        }
        if (eVar instanceof ShowReservationV2) {
            Entertainment entertainmentLn2 = ((ShowReservationV2) eVar).Ln();
            if (entertainmentLn2 != null) {
                return C5750w.g(entertainmentLn2);
            }
            return null;
        }
        if (eVar instanceof GreetingReservationV2) {
            Greeting greetingLn = ((GreetingReservationV2) eVar).Ln();
            if (greetingLn != null) {
                return C5750w.g(greetingLn);
            }
            return null;
        }
        if (eVar instanceof ProgramReservationV2) {
            EventProgram eventProgramJn = ((ProgramReservationV2) eVar).Jn();
            if (eventProgramJn != null) {
                return A(eventProgramJn);
            }
            return null;
        }
        if (!(eVar instanceof WinningEntryRequest) || (entertainment = ((WinningEntryRequest) eVar).getEntertainment()) == null) {
            return null;
        }
        return C5750w.g(entertainment);
    }
}
