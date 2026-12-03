package p069w7;

import P7.e;
import U7.FastPassStandardInfoV2;
import Ua.s;
import h8.f;
import i8.c;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation;
import jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShowRestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.utils.M;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: GaUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lw7/V;", "", "<init>", "()V", "LP7/e;", "reservation", "", "a", "(LP7/e;)Ljava/lang/String;", "Ljava/util/Date;", "alarmDate", "b", "(Ljava/util/Date;)Ljava/lang/String;", "url", "", "c", "(Ljava/lang/String;)Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class V {
    public static final V a = new V();

    private V() {
    }

    public final String a(e reservation) {
        t.f(reservation, "reservation");
        if (reservation instanceof RestaurantReservationV2) {
            return "reserve_restaurant";
        }
        if (reservation instanceof ShowReservationV2) {
            return "reserve_show";
        }
        if ((reservation instanceof HotelReservationV2) || (reservation instanceof NehopsHotelReservation)) {
            return "reserve_hotel";
        }
        if (reservation instanceof ShowRestaurantReservationV2) {
            return "reserve_showRestaurant";
        }
        if (reservation instanceof BbqReservationV2) {
            return "reserve_BBB";
        }
        if (reservation instanceof GreetingReservationV2) {
            return "reserve_characterGreeting";
        }
        if (reservation instanceof ProgramReservationV2) {
            return "reserve_learningProgram";
        }
        if (reservation instanceof FastPassStandardInfoV2) {
            return "reserve_standbyPass";
        }
        if (reservation instanceof f) {
            return "reserve_premierAccess";
        }
        if (reservation instanceof c) {
            return "reserve_priorityPass";
        }
        return null;
    }

    public final String b(Date alarmDate) {
        t.f(alarmDate, "alarmDate");
        return M.a(alarmDate, "'tps_'HHmmss");
    }

    public final List<String> c(String url) {
        t.f(url, "url");
        ArrayList arrayList = new ArrayList();
        if (s.T(url, "reserve.tokyodisneyresort.jp/sp/ticket/search/", false, 2, (Object) null)) {
            arrayList.add("TVC2_OpenUrl_Ticket_Search");
            return arrayList;
        }
        if (s.T(url, "reserve.tokyodisneyresort.jp/sp/vp/search/", false, 2, (Object) null)) {
            arrayList.add("TVC2_OpenUrl_VP_Search");
            return arrayList;
        }
        if (s.T(url, "reserve.tokyodisneyresort.jp/sp/hotel/search/", false, 2, (Object) null)) {
            arrayList.add("TVC2_OpenUrl_Hotel_Search");
            return arrayList;
        }
        if (s.T(url, "reserve.tokyodisneyresort.jp/sp/top/#&ui-state=dialog", false, 2, (Object) null)) {
            arrayList.add("TVC2_OpenUrl_Dialog");
            return arrayList;
        }
        if (s.T(url, "reserve.tokyodisneyresort.jp/sp/restaurant/search/", false, 2, (Object) null)) {
            arrayList.add("TVC2_OpenUrl_Restaurant_Search");
            return arrayList;
        }
        if (s.T(url, "reserve.tokyodisneyresort.jp/sp/showrestaurant/search/", false, 2, (Object) null)) {
            arrayList.add("TVC2_OpenUrl_ShowRestaurant_Search");
            return arrayList;
        }
        if (s.T(url, "reserve.tokyodisneyresort.jp/sp/bbq/top/", false, 2, (Object) null)) {
            arrayList.add("TVC2_OpenUrl_BBB_Top");
            return arrayList;
        }
        if (s.T(url, "reserve.tokyodisneyresort.jp/online/sp/purchase/over/input/", false, 2, (Object) null)) {
            arrayList.add("TVC2_OpenUrl_Reserve_Input");
            return arrayList;
        }
        if (s.T(url, "reserve.tokyodisneyresort.jp/online/sp/purchase/over/update/", false, 2, (Object) null)) {
            arrayList.add("TVC2_OpenUrl_Reserve_Update");
            return arrayList;
        }
        if (s.T(url, "reserve.tokyodisneyresort.jp/online/sp/purchase/over/cancel/", false, 2, (Object) null)) {
            arrayList.add("TVC2_OpenUrl_Reserve_Cancel");
            return arrayList;
        }
        if (s.T(url, "reserve.tokyodisneyresort.jp/sp/order/list/", false, 2, (Object) null)) {
            arrayList.add("TVC2_OpenUrl_Reserve_List");
            return arrayList;
        }
        if (s.T(url, "reserve.tokyodisneyresort.jp/sp/order/detail/", false, 2, (Object) null)) {
            arrayList.add("TVC2_OpenUrl_Reserve_Detail");
            return arrayList;
        }
        if (s.T(url, "reserve.tokyodisneyresort.jp/fo/", false, 2, (Object) null)) {
            arrayList.add("TVC2_OpenUrl_FailOpen");
            if (s.T(url, "reserve.tokyodisneyresort.jp/fo/ticket/", false, 2, (Object) null)) {
                arrayList.add("TVC2_OpenUrl_FailOpen_Ticket");
                return arrayList;
            }
            if (s.T(url, "reserve.tokyodisneyresort.jp/fo/vp/", false, 2, (Object) null)) {
                arrayList.add("TVC2_OpenUrl_FailOpen_VP");
                return arrayList;
            }
            if (s.T(url, "reserve.tokyodisneyresort.jp/fo/hotel/", false, 2, (Object) null)) {
                arrayList.add("TVC2_OpenUrl_FailOpen_Hotel");
                return arrayList;
            }
            if (s.T(url, "reserve.tokyodisneyresort.jp/fo/restaurant/", false, 2, (Object) null)) {
                arrayList.add("TVC2_OpenUrl_FailOpen_Restaurant");
                return arrayList;
            }
            if (s.T(url, "reserve.tokyodisneyresort.jp/fo/showrestaurant/", false, 2, (Object) null)) {
                arrayList.add("TVC2_OpenUrl_FailOpen_ShowRestaurant");
                return arrayList;
            }
            if (s.T(url, "reserve.tokyodisneyresort.jp/fo/bbq/", false, 2, (Object) null)) {
                arrayList.add("TVC2_OpenUrl_FailOpen_BBB");
                return arrayList;
            }
        } else {
            if (s.T(url, "reserve.tokyodisneyresort.jp/sp/login/", false, 2, (Object) null)) {
                arrayList.add("TVC2_OpenUrl_Login");
                return arrayList;
            }
            if (s.T(url, "reserve.tokyodisneyresort.jp/sp/user/birthdate/", false, 2, (Object) null)) {
                arrayList.add("TVC2_OpenUrl_User_Register");
                return arrayList;
            }
            if (s.T(url, "reserve.tokyodisneyresort.jp/sp/mypage/update/", false, 2, (Object) null)) {
                arrayList.add("TVC2_OpenUrl_User_Update");
                return arrayList;
            }
            if (s.T(url, "reserve.tokyodisneyresort.jp/sp/mypage/password/", false, 2, (Object) null)) {
                arrayList.add("TVC2_OpenUrl_User_Password_Update");
            }
        }
        return arrayList;
    }
}
