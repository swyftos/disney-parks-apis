package e8;

import G7.OnlineCheckinKeyResponseV4;
import G7.OnlineCheckinResponseV4;
import O7.EnumC0707f;
import O7.EnumC0729v;
import O7.G;
import O7.HotelMapCoordinate;
import O7.OnlineCheckinKeyStatus;
import O7.SmartCheckinHotelMap;
import io.realm.C1508f0;
import io.realm.M;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: SmartKeyConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJA\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Le8/p;", "", "", "smartKeyId", "receiptNo", "LO7/v;", "hotelCode", "LO7/f;", "buildingCode", "Ljava/util/Date;", "useDate", "", "owner", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "a", "(Ljava/lang/String;Ljava/lang/String;LO7/v;LO7/f;Ljava/util/Date;Z)Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface p {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: e8.p$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartKeyConverter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Le8/p$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKey", "", "f", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)Z", "", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinNotice;", "onlineCheckInNotices", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "e", "(Ljava/util/List;)Lio/realm/W;", "d", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;Ljava/util/List;)Lio/realm/W;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        /* JADX INFO: renamed from: e8.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SmartKeyConverter.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0081a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[G.values().length];
                try {
                    iArr[G.ROOM_CHANGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                a = iArr;
            }
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final W<OnlineCheckInNoticeInfo> d(SmartKeyRealmObject smartKey, List<? extends OnlineCheckinNotice> onlineCheckInNotices) {
            OnlineCheckInNoticeInfo next;
            ArrayList arrayList = new ArrayList(q.v(onlineCheckInNotices, 10));
            for (OnlineCheckinNotice onlineCheckinNotice : onlineCheckInNotices) {
                Iterator<OnlineCheckInNoticeInfo> it = smartKey.sn().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (next.Zm() != onlineCheckinNotice.Zm());
                OnlineCheckInNoticeInfo onlineCheckInNoticeInfo = next;
                if (onlineCheckInNoticeInfo != null) {
                    onlineCheckInNoticeInfo.en(onlineCheckinNotice.an());
                    onlineCheckInNoticeInfo.fn(onlineCheckinNotice.getTitle());
                    onlineCheckInNoticeInfo.hn(onlineCheckinNotice.e9());
                    onlineCheckInNoticeInfo.gn(onlineCheckinNotice.bn());
                } else {
                    onlineCheckInNoticeInfo = new OnlineCheckInNoticeInfo(onlineCheckinNotice.Zm(), onlineCheckinNotice.an(), onlineCheckinNotice.getTitle(), onlineCheckinNotice.e9(), onlineCheckinNotice.bn(), false);
                }
                arrayList.add(onlineCheckInNoticeInfo);
            }
            W<OnlineCheckInNoticeInfo> w = new W<>();
            w.addAll(arrayList);
            return w;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final W<OnlineCheckInNoticeInfo> e(List<? extends OnlineCheckinNotice> onlineCheckInNotices) {
            ArrayList arrayList = new ArrayList(q.v(onlineCheckInNotices, 10));
            for (OnlineCheckinNotice onlineCheckinNotice : onlineCheckInNotices) {
                arrayList.add(new OnlineCheckInNoticeInfo(onlineCheckinNotice.Zm(), onlineCheckinNotice.an(), onlineCheckinNotice.getTitle(), onlineCheckinNotice.e9(), onlineCheckinNotice.bn(), false));
            }
            W<OnlineCheckInNoticeInfo> w = new W<>();
            w.addAll(arrayList);
            return w;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean f(SmartKeyRealmObject smartKey) {
            G gOn = smartKey.on();
            if ((gOn == null ? -1 : C0081a.a[gOn.ordinal()]) == 1) {
                return false;
            }
            return smartKey.wn();
        }
    }

    /* JADX INFO: compiled from: SmartKeyConverter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        public static SmartKeyRealmObject a(p pVar, String str, String str2, EnumC0729v enumC0729v, EnumC0707f enumC0707f, Date date, boolean z, M m) {
            t.f(str, "smartKeyId");
            t.f(str2, "reservationNumber");
            t.f(enumC0729v, "hotelCode");
            t.f(date, "checkInDate");
            t.f(m, "realm");
            C1508f0<SmartKeyRealmObject> c1508f0W = m.x1(SmartKeyRealmObject.class).t("receiptNo", str2).t("hotelCodeValue", enumC0729v.getValue()).w();
            SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) m.x1(SmartKeyRealmObject.class).t("id", str).x();
            t.c(c1508f0W);
            for (SmartKeyRealmObject smartKeyRealmObject2 : c1508f0W) {
                String strA = jp.tokyodisneyresort.portalapp.utils.M.a(smartKeyRealmObject2.cn(), "yyyy-MM-dd");
                String strA2 = jp.tokyodisneyresort.portalapp.utils.M.a(smartKeyRealmObject2.dn(), "yyyy-MM-dd");
                String strA3 = jp.tokyodisneyresort.portalapp.utils.M.a(date, "yyyy-MM-dd");
                if (strA3.compareTo(strA) >= 0 && strA3.compareTo(strA2) <= 0) {
                    if (smartKeyRealmObject2.on() != G.NONE) {
                        smartKeyRealmObject2 = null;
                    }
                    if (smartKeyRealmObject2 == null) {
                        return null;
                    }
                    smartKeyRealmObject2.Bn(ya.p.a(date, 1));
                    return smartKeyRealmObject2;
                }
            }
            if (smartKeyRealmObject == null) {
                return pVar.a(str, str2, enumC0729v, enumC0707f, date, z);
            }
            return null;
        }

        public static void b(p pVar, SmartKeyRealmObject smartKeyRealmObject, long j, OnlineCheckinKeyResponseV4 onlineCheckinKeyResponseV4) {
            String url;
            W<HotelRoomGuideRoute> w;
            HotelMapCoordinate coordinate;
            HotelMapCoordinate coordinate2;
            t.f(smartKeyRealmObject, "$receiver");
            t.f(onlineCheckinKeyResponseV4, "onlineCheckInKeyResponseV4");
            G gO = onlineCheckinKeyResponseV4.getKeyStatus().o();
            if (gO == null) {
                gO = G.NONE;
            }
            smartKeyRealmObject.Kn(gO);
            smartKeyRealmObject.Jn(Long.valueOf(j));
            smartKeyRealmObject.On(onlineCheckinKeyResponseV4.getKeyData().getLoungeFlg());
            smartKeyRealmObject.Cn(onlineCheckinKeyResponseV4.getKeyStatus().getDownloadableNoticeDateTime());
            smartKeyRealmObject.Qn(onlineCheckinKeyResponseV4.getKeyStatus().getOwner());
            smartKeyRealmObject.xn(onlineCheckinKeyResponseV4.getKeyStatus().getAssign());
            smartKeyRealmObject.En(onlineCheckinKeyResponseV4.getKeyStatus().g());
            smartKeyRealmObject.Pn(p.INSTANCE.d(smartKeyRealmObject, onlineCheckinKeyResponseV4.getKeyStatus().k()));
            smartKeyRealmObject.Sn(Integer.valueOf(onlineCheckinKeyResponseV4.getKeyData().getRoomNumber1()));
            smartKeyRealmObject.Dn(onlineCheckinKeyResponseV4.getKeyData().getGuestName());
            smartKeyRealmObject.An(onlineCheckinKeyResponseV4.getKeyData().getCheckInDatetime());
            smartKeyRealmObject.Bn(onlineCheckinKeyResponseV4.getKeyData().getCheckOutDatetime());
            smartKeyRealmObject.Nn(onlineCheckinKeyResponseV4.getKeyData().getKeyValidStartDatetime());
            smartKeyRealmObject.Mn(onlineCheckinKeyResponseV4.getKeyData().getKeyValidEndDatetime());
            SmartCheckinHotelMap hotelMap = onlineCheckinKeyResponseV4.getKeyData().getHotelMap();
            if (hotelMap == null || (url = hotelMap.getUrl()) == null) {
                url = "";
            }
            smartKeyRealmObject.Hn(url);
            SmartCheckinHotelMap hotelMap2 = onlineCheckinKeyResponseV4.getKeyData().getHotelMap();
            smartKeyRealmObject.Rn(hotelMap2 != null ? hotelMap2.getFloor() : 0);
            SmartCheckinHotelMap hotelMap3 = onlineCheckinKeyResponseV4.getKeyData().getHotelMap();
            int y = -1;
            smartKeyRealmObject.Fn((hotelMap3 == null || (coordinate2 = hotelMap3.getCoordinate()) == null) ? -1 : coordinate2.getX());
            SmartCheckinHotelMap hotelMap4 = onlineCheckinKeyResponseV4.getKeyData().getHotelMap();
            if (hotelMap4 != null && (coordinate = hotelMap4.getCoordinate()) != null) {
                y = coordinate.getY();
            }
            smartKeyRealmObject.Gn(y);
            SmartCheckinHotelMap hotelMap5 = onlineCheckinKeyResponseV4.getKeyData().getHotelMap();
            if (hotelMap5 == null || (w = hotelMap5.c()) == null) {
                w = new W<>();
            }
            smartKeyRealmObject.In(w);
        }

        public static SmartKeyRealmObject c(p pVar, String str, SmartKeyRealmObject smartKeyRealmObject, OnlineCheckinKeyStatus onlineCheckinKeyStatus) {
            t.f(str, "smartKeyId");
            t.f(onlineCheckinKeyStatus, "onlineCheckInKeyStatus");
            if (smartKeyRealmObject != null) {
                smartKeyRealmObject.Ln(onlineCheckinKeyStatus.getOnlineCheckinStatusTypeValue());
                smartKeyRealmObject.yn(onlineCheckinKeyStatus.b());
                smartKeyRealmObject.Cn(onlineCheckinKeyStatus.getDownloadableNoticeDateTime());
                smartKeyRealmObject.Qn(onlineCheckinKeyStatus.getOwner());
                smartKeyRealmObject.xn(onlineCheckinKeyStatus.getAssign());
                Date checkInDate = onlineCheckinKeyStatus.getCheckInDate();
                if (checkInDate == null) {
                    checkInDate = new Date();
                }
                smartKeyRealmObject.An(checkInDate);
                Date checkOutDate = onlineCheckinKeyStatus.getCheckOutDate();
                if (checkOutDate == null) {
                    checkOutDate = new Date();
                }
                smartKeyRealmObject.Bn(checkOutDate);
                smartKeyRealmObject.En(onlineCheckinKeyStatus.g());
                Companion companion = p.INSTANCE;
                smartKeyRealmObject.Pn(companion.d(smartKeyRealmObject, onlineCheckinKeyStatus.k()));
                smartKeyRealmObject.Tn(companion.f(smartKeyRealmObject));
                return smartKeyRealmObject;
            }
            String reservationNumber = onlineCheckinKeyStatus.getReservationNumber();
            String hotelCodeValue = onlineCheckinKeyStatus.getHotelCodeValue();
            if (hotelCodeValue == null) {
                hotelCodeValue = EnumC0729v.DAH.getValue();
            }
            String str2 = hotelCodeValue;
            String buildingCodeValue = onlineCheckinKeyStatus.getBuildingCodeValue();
            String onlineCheckinStatusTypeValue = onlineCheckinKeyStatus.getOnlineCheckinStatusTypeValue();
            Date downloadableNoticeDateTime = onlineCheckinKeyStatus.getDownloadableNoticeDateTime();
            boolean owner = onlineCheckinKeyStatus.getOwner();
            boolean assign = onlineCheckinKeyStatus.getAssign();
            Date checkInDate2 = onlineCheckinKeyStatus.getCheckInDate();
            if (checkInDate2 == null) {
                checkInDate2 = new Date();
            }
            Date date = checkInDate2;
            Date checkOutDate2 = onlineCheckinKeyStatus.getCheckOutDate();
            if (checkOutDate2 == null) {
                checkOutDate2 = new Date();
            }
            return new SmartKeyRealmObject(str, reservationNumber, str2, buildingCodeValue, onlineCheckinStatusTypeValue, owner, assign, downloadableNoticeDateTime, null, false, false, onlineCheckinKeyStatus.g(), p.INSTANCE.e(onlineCheckinKeyStatus.k()), null, null, date, checkOutDate2, null, null, null, 0, 0, 0, null, 16672512, null);
        }

        public static void d(p pVar, SmartKeyRealmObject smartKeyRealmObject, OnlineCheckinResponseV4 onlineCheckinResponseV4) {
            t.f(smartKeyRealmObject, "$receiver");
            t.f(onlineCheckinResponseV4, "onlineCheckInResponseV4");
            G gO = onlineCheckinResponseV4.getKeyStatus().o();
            if (gO == null) {
                gO = G.NONE;
            }
            smartKeyRealmObject.Kn(gO);
            smartKeyRealmObject.En(onlineCheckinResponseV4.getKeyStatus().g());
            smartKeyRealmObject.Pn(p.INSTANCE.d(smartKeyRealmObject, onlineCheckinResponseV4.getKeyStatus().k()));
        }

        public static SmartKeyRealmObject e(p pVar, String str, String str2, EnumC0729v enumC0729v, EnumC0707f enumC0707f, Date date, boolean z) {
            t.f(str, "smartKeyId");
            t.f(str2, "receiptNo");
            t.f(enumC0729v, "hotelCode");
            t.f(date, "useDate");
            return new SmartKeyRealmObject(str, str2, enumC0729v.getValue(), enumC0707f != null ? enumC0707f.getValue() : null, G.NONE.getValue(), z, true, null, null, false, false, null, null, null, null, date, ya.p.a(date, 1), null, null, null, 0, 0, 0, null, 16678784, null);
        }
    }

    SmartKeyRealmObject a(String smartKeyId, String receiptNo, EnumC0729v hotelCode, EnumC0707f buildingCode, Date useDate, boolean owner);
}
