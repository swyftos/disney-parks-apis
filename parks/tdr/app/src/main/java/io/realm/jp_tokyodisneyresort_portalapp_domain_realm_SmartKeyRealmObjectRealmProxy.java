package io.realm;

import io.realm.exceptions.RealmException;
import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy extends SmartKeyRealmObject implements io.realm.internal.o, J4 {
    private static final OsObjectSchemaInfo D = Yn();
    private W<OnlineCheckinGuide> A;
    private W<OnlineCheckInNoticeInfo> B;
    private W<HotelRoomGuideRoute> C;
    private a y;
    private J<SmartKeyRealmObject> z;

    static final class a extends io.realm.internal.c {
        long A;
        long B;
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;
        long m;
        long n;
        long o;
        long p;
        long q;
        long r;
        long s;
        long t;
        long u;
        long v;
        long w;
        long x;
        long y;
        long z;

        a(OsSchemaInfo osSchemaInfo) {
            super(24);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("SmartKeyRealmObject");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("receiptNo", "receiptNo", osObjectSchemaInfoB);
            this.g = a("hotelCodeValue", "hotelCodeValue", osObjectSchemaInfoB);
            this.h = a("buildingCodeValue", "buildingCodeValue", osObjectSchemaInfoB);
            this.i = a("keyStateValue", "keyStateValue", osObjectSchemaInfoB);
            this.j = a("owner", "owner", osObjectSchemaInfoB);
            this.k = a("assign", "assign", osObjectSchemaInfoB);
            this.l = a("downloadableNoticeDateTime", "downloadableNoticeDateTime", osObjectSchemaInfoB);
            this.m = a("keyId", "keyId", osObjectSchemaInfoB);
            this.n = a("isLounge", "isLounge", osObjectSchemaInfoB);
            this.o = a("isUnlocked", "isUnlocked", osObjectSchemaInfoB);
            this.p = a("guides", "guides", osObjectSchemaInfoB);
            this.q = a("notices", "notices", osObjectSchemaInfoB);
            this.r = a("roomNumber", "roomNumber", osObjectSchemaInfoB);
            this.s = a("guestNameKana", "guestNameKana", osObjectSchemaInfoB);
            this.t = a("checkInDatetime", "checkInDatetime", osObjectSchemaInfoB);
            this.u = a("checkOutDatetime", "checkOutDatetime", osObjectSchemaInfoB);
            this.v = a("keyValidStartDatetime", "keyValidStartDatetime", osObjectSchemaInfoB);
            this.w = a("keyValidEndDatetime", "keyValidEndDatetime", osObjectSchemaInfoB);
            this.x = a("hotelMapUrl", "hotelMapUrl", osObjectSchemaInfoB);
            this.y = a("roomFloor", "roomFloor", osObjectSchemaInfoB);
            this.z = a("hotelMapCoordinateX", "hotelMapCoordinateX", osObjectSchemaInfoB);
            this.A = a("hotelMapCoordinateY", "hotelMapCoordinateY", osObjectSchemaInfoB);
            this.B = a("hotelRoomGuideRoutes", "hotelRoomGuideRoutes", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
            aVar2.i = aVar.i;
            aVar2.j = aVar.j;
            aVar2.k = aVar.k;
            aVar2.l = aVar.l;
            aVar2.m = aVar.m;
            aVar2.n = aVar.n;
            aVar2.o = aVar.o;
            aVar2.p = aVar.p;
            aVar2.q = aVar.q;
            aVar2.r = aVar.r;
            aVar2.s = aVar.s;
            aVar2.t = aVar.t;
            aVar2.u = aVar.u;
            aVar2.v = aVar.v;
            aVar2.w = aVar.w;
            aVar2.x = aVar.x;
            aVar2.y = aVar.y;
            aVar2.z = aVar.z;
            aVar2.A = aVar.A;
            aVar2.B = aVar.B;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy() {
        this.z.k();
    }

    public static SmartKeyRealmObject Un(M m, a aVar, SmartKeyRealmObject smartKeyRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(smartKeyRealmObject);
        if (oVar != null) {
            return (SmartKeyRealmObject) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SmartKeyRealmObject.class), set);
        osObjectBuilder.n1(aVar.e, smartKeyRealmObject.getId());
        osObjectBuilder.n1(aVar.f, smartKeyRealmObject.getReceiptNo());
        osObjectBuilder.n1(aVar.g, smartKeyRealmObject.getHotelCodeValue());
        osObjectBuilder.n1(aVar.h, smartKeyRealmObject.getBuildingCodeValue());
        osObjectBuilder.n1(aVar.i, smartKeyRealmObject.getKeyStateValue());
        osObjectBuilder.b1(aVar.j, Boolean.valueOf(smartKeyRealmObject.getOwner()));
        osObjectBuilder.b1(aVar.k, Boolean.valueOf(smartKeyRealmObject.getAssign()));
        osObjectBuilder.d1(aVar.l, smartKeyRealmObject.getDownloadableNoticeDateTime());
        osObjectBuilder.i1(aVar.m, smartKeyRealmObject.getKeyId());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(smartKeyRealmObject.getIsLounge()));
        osObjectBuilder.b1(aVar.o, Boolean.valueOf(smartKeyRealmObject.getIsUnlocked()));
        osObjectBuilder.h1(aVar.r, smartKeyRealmObject.getRoomNumber());
        osObjectBuilder.n1(aVar.s, smartKeyRealmObject.getGuestNameKana());
        osObjectBuilder.d1(aVar.t, smartKeyRealmObject.getCheckInDatetime());
        osObjectBuilder.d1(aVar.u, smartKeyRealmObject.getCheckOutDatetime());
        osObjectBuilder.d1(aVar.v, smartKeyRealmObject.getKeyValidStartDatetime());
        osObjectBuilder.d1(aVar.w, smartKeyRealmObject.getKeyValidEndDatetime());
        osObjectBuilder.n1(aVar.x, smartKeyRealmObject.getHotelMapUrl());
        osObjectBuilder.h1(aVar.y, Integer.valueOf(smartKeyRealmObject.getRoomFloor()));
        osObjectBuilder.h1(aVar.z, Integer.valueOf(smartKeyRealmObject.getHotelMapCoordinateX()));
        osObjectBuilder.h1(aVar.A, Integer.valueOf(smartKeyRealmObject.getHotelMapCoordinateY()));
        jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_smartkeyrealmobjectrealmproxyFo = fo(m, osObjectBuilder.o1());
        map.put(smartKeyRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_smartkeyrealmobjectrealmproxyFo);
        W<OnlineCheckinGuide> guides = smartKeyRealmObject.getGuides();
        if (guides != null) {
            W<OnlineCheckinGuide> guides2 = jp_tokyodisneyresort_portalapp_domain_realm_smartkeyrealmobjectrealmproxyFo.getGuides();
            guides2.clear();
            for (int i = 0; i < guides.size(); i++) {
                OnlineCheckinGuide onlineCheckinGuide = guides.get(i);
                OnlineCheckinGuide onlineCheckinGuide2 = (OnlineCheckinGuide) map.get(onlineCheckinGuide);
                if (onlineCheckinGuide2 != null) {
                    guides2.add(onlineCheckinGuide2);
                } else {
                    guides2.add(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.a) m.Y().h(OnlineCheckinGuide.class), onlineCheckinGuide, z, map, set));
                }
            }
        }
        W<OnlineCheckInNoticeInfo> notices = smartKeyRealmObject.getNotices();
        if (notices != null) {
            W<OnlineCheckInNoticeInfo> notices2 = jp_tokyodisneyresort_portalapp_domain_realm_smartkeyrealmobjectrealmproxyFo.getNotices();
            notices2.clear();
            for (int i2 = 0; i2 < notices.size(); i2++) {
                OnlineCheckInNoticeInfo onlineCheckInNoticeInfo = notices.get(i2);
                OnlineCheckInNoticeInfo onlineCheckInNoticeInfo2 = (OnlineCheckInNoticeInfo) map.get(onlineCheckInNoticeInfo);
                if (onlineCheckInNoticeInfo2 != null) {
                    notices2.add(onlineCheckInNoticeInfo2);
                } else {
                    notices2.add(jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.jn(m, (jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.a) m.Y().h(OnlineCheckInNoticeInfo.class), onlineCheckInNoticeInfo, z, map, set));
                }
            }
        }
        W<HotelRoomGuideRoute> hotelRoomGuideRoutes = smartKeyRealmObject.getHotelRoomGuideRoutes();
        if (hotelRoomGuideRoutes != null) {
            W<HotelRoomGuideRoute> hotelRoomGuideRoutes2 = jp_tokyodisneyresort_portalapp_domain_realm_smartkeyrealmobjectrealmproxyFo.getHotelRoomGuideRoutes();
            hotelRoomGuideRoutes2.clear();
            for (int i3 = 0; i3 < hotelRoomGuideRoutes.size(); i3++) {
                HotelRoomGuideRoute hotelRoomGuideRoute = hotelRoomGuideRoutes.get(i3);
                HotelRoomGuideRoute hotelRoomGuideRoute2 = (HotelRoomGuideRoute) map.get(hotelRoomGuideRoute);
                if (hotelRoomGuideRoute2 != null) {
                    hotelRoomGuideRoutes2.add(hotelRoomGuideRoute2);
                } else {
                    hotelRoomGuideRoutes2.add(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.a) m.Y().h(HotelRoomGuideRoute.class), hotelRoomGuideRoute, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_realm_smartkeyrealmobjectrealmproxyFo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SmartKeyRealmObject Vn(M m, a aVar, SmartKeyRealmObject smartKeyRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((smartKeyRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(smartKeyRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) smartKeyRealmObject;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return smartKeyRealmObject;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(smartKeyRealmObject);
        if (oVar2 != null) {
            return (SmartKeyRealmObject) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_smartkeyrealmobjectrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(SmartKeyRealmObject.class);
            long jI = tableN1.i(aVar.e, smartKeyRealmObject.getId());
            if (jI == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jI), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_realm_smartkeyrealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy();
                    map.put(smartKeyRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_smartkeyrealmobjectrealmproxy);
                    dVar.a();
                    z2 = z;
                } catch (Throwable th) {
                    dVar.a();
                    throw th;
                }
            }
        } else {
            z2 = z;
        }
        return z2 ? go(m, aVar, jp_tokyodisneyresort_portalapp_domain_realm_smartkeyrealmobjectrealmproxy, smartKeyRealmObject, map, set) : Un(m, aVar, smartKeyRealmObject, z, map, set);
    }

    public static a Wn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SmartKeyRealmObject Xn(SmartKeyRealmObject smartKeyRealmObject, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SmartKeyRealmObject smartKeyRealmObject2;
        if (i > i2 || smartKeyRealmObject == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(smartKeyRealmObject);
        if (aVar == null) {
            smartKeyRealmObject2 = new SmartKeyRealmObject();
            map.put(smartKeyRealmObject, new io.realm.internal.o.a<>(i, smartKeyRealmObject2));
        } else {
            if (i >= aVar.a) {
                return (SmartKeyRealmObject) aVar.b;
            }
            SmartKeyRealmObject smartKeyRealmObject3 = (SmartKeyRealmObject) aVar.b;
            aVar.a = i;
            smartKeyRealmObject2 = smartKeyRealmObject3;
        }
        smartKeyRealmObject2.N(smartKeyRealmObject.getId());
        smartKeyRealmObject2.h0(smartKeyRealmObject.getReceiptNo());
        smartKeyRealmObject2.z3(smartKeyRealmObject.getHotelCodeValue());
        smartKeyRealmObject2.Ui(smartKeyRealmObject.getBuildingCodeValue());
        smartKeyRealmObject2.h9(smartKeyRealmObject.getKeyStateValue());
        smartKeyRealmObject2.I(smartKeyRealmObject.getOwner());
        smartKeyRealmObject2.Jm(smartKeyRealmObject.getAssign());
        smartKeyRealmObject2.ph(smartKeyRealmObject.getDownloadableNoticeDateTime());
        smartKeyRealmObject2.ye(smartKeyRealmObject.getKeyId());
        smartKeyRealmObject2.km(smartKeyRealmObject.getIsLounge());
        smartKeyRealmObject2.ui(smartKeyRealmObject.getIsUnlocked());
        if (i == i2) {
            smartKeyRealmObject2.lg(null);
        } else {
            W<OnlineCheckinGuide> guides = smartKeyRealmObject.getGuides();
            W<OnlineCheckinGuide> w = new W<>();
            smartKeyRealmObject2.lg(w);
            int i3 = i + 1;
            int size = guides.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.in(guides.get(i4), i3, i2, map));
            }
        }
        if (i == i2) {
            smartKeyRealmObject2.si(null);
        } else {
            W<OnlineCheckInNoticeInfo> notices = smartKeyRealmObject.getNotices();
            W<OnlineCheckInNoticeInfo> w2 = new W<>();
            smartKeyRealmObject2.si(w2);
            int i9 = i + 1;
            int size2 = notices.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.ln(notices.get(i10), i9, i2, map));
            }
        }
        smartKeyRealmObject2.ml(smartKeyRealmObject.getRoomNumber());
        smartKeyRealmObject2.Am(smartKeyRealmObject.getGuestNameKana());
        smartKeyRealmObject2.vc(smartKeyRealmObject.getCheckInDatetime());
        smartKeyRealmObject2.Ag(smartKeyRealmObject.getCheckOutDatetime());
        smartKeyRealmObject2.om(smartKeyRealmObject.getKeyValidStartDatetime());
        smartKeyRealmObject2.Aa(smartKeyRealmObject.getKeyValidEndDatetime());
        smartKeyRealmObject2.Ml(smartKeyRealmObject.getHotelMapUrl());
        smartKeyRealmObject2.Fd(smartKeyRealmObject.getRoomFloor());
        smartKeyRealmObject2.l7(smartKeyRealmObject.getHotelMapCoordinateX());
        smartKeyRealmObject2.qa(smartKeyRealmObject.getHotelMapCoordinateY());
        if (i == i2) {
            smartKeyRealmObject2.G8(null);
            return smartKeyRealmObject2;
        }
        W<HotelRoomGuideRoute> hotelRoomGuideRoutes = smartKeyRealmObject.getHotelRoomGuideRoutes();
        W<HotelRoomGuideRoute> w3 = new W<>();
        smartKeyRealmObject2.G8(w3);
        int i11 = i + 1;
        int size3 = hotelRoomGuideRoutes.size();
        for (int i12 = 0; i12 < size3; i12++) {
            w3.add(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.fn(hotelRoomGuideRoutes.get(i12), i11, i2, map));
        }
        return smartKeyRealmObject2;
    }

    private static OsObjectSchemaInfo Yn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SmartKeyRealmObject", false, 24, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "id", realmFieldType, true, false, true);
        bVar.b("", "receiptNo", realmFieldType, false, false, true);
        bVar.b("", "hotelCodeValue", realmFieldType, false, false, true);
        bVar.b("", "buildingCodeValue", realmFieldType, false, false, false);
        bVar.b("", "keyStateValue", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.BOOLEAN;
        bVar.b("", "owner", realmFieldType2, false, false, true);
        bVar.b("", "assign", realmFieldType2, false, false, true);
        RealmFieldType realmFieldType3 = RealmFieldType.DATE;
        bVar.b("", "downloadableNoticeDateTime", realmFieldType3, false, false, false);
        RealmFieldType realmFieldType4 = RealmFieldType.INTEGER;
        bVar.b("", "keyId", realmFieldType4, false, false, false);
        bVar.b("", "isLounge", realmFieldType2, false, false, true);
        bVar.b("", "isUnlocked", realmFieldType2, false, false, true);
        RealmFieldType realmFieldType5 = RealmFieldType.LIST;
        bVar.a("", "guides", realmFieldType5, "OnlineCheckinGuide");
        bVar.a("", "notices", realmFieldType5, "OnlineCheckInNoticeInfo");
        bVar.b("", "roomNumber", realmFieldType4, false, false, false);
        bVar.b("", "guestNameKana", realmFieldType, false, false, false);
        bVar.b("", "checkInDatetime", realmFieldType3, false, false, true);
        bVar.b("", "checkOutDatetime", realmFieldType3, false, false, true);
        bVar.b("", "keyValidStartDatetime", realmFieldType3, false, false, false);
        bVar.b("", "keyValidEndDatetime", realmFieldType3, false, false, false);
        bVar.b("", "hotelMapUrl", realmFieldType, false, false, true);
        bVar.b("", "roomFloor", realmFieldType4, false, false, true);
        bVar.b("", "hotelMapCoordinateX", realmFieldType4, false, false, true);
        bVar.b("", "hotelMapCoordinateY", realmFieldType4, false, false, true);
        bVar.a("", "hotelRoomGuideRoutes", realmFieldType5, "HotelRoomGuideRoute");
        return bVar.d();
    }

    public static OsObjectSchemaInfo Zn() {
        return D;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ao(M m, SmartKeyRealmObject smartKeyRealmObject, Map<Z, Long> map) {
        if ((smartKeyRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(smartKeyRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) smartKeyRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SmartKeyRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SmartKeyRealmObject.class);
        long j = aVar.e;
        String id = smartKeyRealmObject.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
        } else {
            Table.Q(id);
        }
        long j2 = jNativeFindFirstString;
        map.put(smartKeyRealmObject, Long.valueOf(j2));
        String receiptNo = smartKeyRealmObject.getReceiptNo();
        if (receiptNo != null) {
            Table.nativeSetString(nativePtr, aVar.f, j2, receiptNo, false);
        }
        String hotelCodeValue = smartKeyRealmObject.getHotelCodeValue();
        if (hotelCodeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, j2, hotelCodeValue, false);
        }
        String buildingCodeValue = smartKeyRealmObject.getBuildingCodeValue();
        if (buildingCodeValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, j2, buildingCodeValue, false);
        }
        String keyStateValue = smartKeyRealmObject.getKeyStateValue();
        if (keyStateValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, j2, keyStateValue, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.j, j2, smartKeyRealmObject.getOwner(), false);
        Table.nativeSetBoolean(nativePtr, aVar.k, j2, smartKeyRealmObject.getAssign(), false);
        Date downloadableNoticeDateTime = smartKeyRealmObject.getDownloadableNoticeDateTime();
        if (downloadableNoticeDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.l, j2, downloadableNoticeDateTime.getTime(), false);
        }
        Long keyId = smartKeyRealmObject.getKeyId();
        if (keyId != null) {
            Table.nativeSetLong(nativePtr, aVar.m, j2, keyId.longValue(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.n, j2, smartKeyRealmObject.getIsLounge(), false);
        Table.nativeSetBoolean(nativePtr, aVar.o, j2, smartKeyRealmObject.getIsUnlocked(), false);
        W<OnlineCheckinGuide> guides = smartKeyRealmObject.getGuides();
        if (guides != null) {
            OsList osList = new OsList(tableN1.v(j2), aVar.p);
            for (OnlineCheckinGuide onlineCheckinGuide : guides) {
                Long lValueOf = map.get(onlineCheckinGuide);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.ln(m, onlineCheckinGuide, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        W<OnlineCheckInNoticeInfo> notices = smartKeyRealmObject.getNotices();
        if (notices != null) {
            OsList osList2 = new OsList(tableN1.v(j2), aVar.q);
            for (OnlineCheckInNoticeInfo onlineCheckInNoticeInfo : notices) {
                Long lValueOf2 = map.get(onlineCheckInNoticeInfo);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.on(m, onlineCheckInNoticeInfo, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        Integer roomNumber = smartKeyRealmObject.getRoomNumber();
        if (roomNumber != null) {
            Table.nativeSetLong(nativePtr, aVar.r, j2, roomNumber.longValue(), false);
        }
        String guestNameKana = smartKeyRealmObject.getGuestNameKana();
        if (guestNameKana != null) {
            Table.nativeSetString(nativePtr, aVar.s, j2, guestNameKana, false);
        }
        Date checkInDatetime = smartKeyRealmObject.getCheckInDatetime();
        if (checkInDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.t, j2, checkInDatetime.getTime(), false);
        }
        Date checkOutDatetime = smartKeyRealmObject.getCheckOutDatetime();
        if (checkOutDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.u, j2, checkOutDatetime.getTime(), false);
        }
        Date keyValidStartDatetime = smartKeyRealmObject.getKeyValidStartDatetime();
        if (keyValidStartDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.v, j2, keyValidStartDatetime.getTime(), false);
        }
        Date keyValidEndDatetime = smartKeyRealmObject.getKeyValidEndDatetime();
        if (keyValidEndDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.w, j2, keyValidEndDatetime.getTime(), false);
        }
        String hotelMapUrl = smartKeyRealmObject.getHotelMapUrl();
        if (hotelMapUrl != null) {
            Table.nativeSetString(nativePtr, aVar.x, j2, hotelMapUrl, false);
        }
        Table.nativeSetLong(nativePtr, aVar.y, j2, smartKeyRealmObject.getRoomFloor(), false);
        Table.nativeSetLong(nativePtr, aVar.z, j2, smartKeyRealmObject.getHotelMapCoordinateX(), false);
        Table.nativeSetLong(nativePtr, aVar.A, j2, smartKeyRealmObject.getHotelMapCoordinateY(), false);
        W<HotelRoomGuideRoute> hotelRoomGuideRoutes = smartKeyRealmObject.getHotelRoomGuideRoutes();
        if (hotelRoomGuideRoutes != null) {
            OsList osList3 = new OsList(tableN1.v(j2), aVar.B);
            for (HotelRoomGuideRoute hotelRoomGuideRoute : hotelRoomGuideRoutes) {
                Long lValueOf3 = map.get(hotelRoomGuideRoute);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.in(m, hotelRoomGuideRoute, map));
                }
                osList3.k(lValueOf3.longValue());
            }
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void bo(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SmartKeyRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SmartKeyRealmObject.class);
        long j = aVar.e;
        while (it.hasNext()) {
            SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) it.next();
            if (!map.containsKey(smartKeyRealmObject)) {
                if ((smartKeyRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(smartKeyRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) smartKeyRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(smartKeyRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = smartKeyRealmObject.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
                } else {
                    Table.Q(id);
                }
                long j2 = jNativeFindFirstString;
                map.put(smartKeyRealmObject, Long.valueOf(j2));
                String receiptNo = smartKeyRealmObject.getReceiptNo();
                if (receiptNo != null) {
                    Table.nativeSetString(nativePtr, aVar.f, j2, receiptNo, false);
                }
                String hotelCodeValue = smartKeyRealmObject.getHotelCodeValue();
                if (hotelCodeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j2, hotelCodeValue, false);
                }
                String buildingCodeValue = smartKeyRealmObject.getBuildingCodeValue();
                if (buildingCodeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, j2, buildingCodeValue, false);
                }
                String keyStateValue = smartKeyRealmObject.getKeyStateValue();
                if (keyStateValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, j2, keyStateValue, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.j, j2, smartKeyRealmObject.getOwner(), false);
                Table.nativeSetBoolean(nativePtr, aVar.k, j2, smartKeyRealmObject.getAssign(), false);
                Date downloadableNoticeDateTime = smartKeyRealmObject.getDownloadableNoticeDateTime();
                if (downloadableNoticeDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.l, j2, downloadableNoticeDateTime.getTime(), false);
                }
                Long keyId = smartKeyRealmObject.getKeyId();
                if (keyId != null) {
                    Table.nativeSetLong(nativePtr, aVar.m, j2, keyId.longValue(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.n, j2, smartKeyRealmObject.getIsLounge(), false);
                Table.nativeSetBoolean(nativePtr, aVar.o, j2, smartKeyRealmObject.getIsUnlocked(), false);
                W<OnlineCheckinGuide> guides = smartKeyRealmObject.getGuides();
                if (guides != null) {
                    OsList osList = new OsList(tableN1.v(j2), aVar.p);
                    for (OnlineCheckinGuide onlineCheckinGuide : guides) {
                        Long lValueOf = map.get(onlineCheckinGuide);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.ln(m, onlineCheckinGuide, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                W<OnlineCheckInNoticeInfo> notices = smartKeyRealmObject.getNotices();
                if (notices != null) {
                    OsList osList2 = new OsList(tableN1.v(j2), aVar.q);
                    for (OnlineCheckInNoticeInfo onlineCheckInNoticeInfo : notices) {
                        Long lValueOf2 = map.get(onlineCheckInNoticeInfo);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.on(m, onlineCheckInNoticeInfo, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
                Integer roomNumber = smartKeyRealmObject.getRoomNumber();
                if (roomNumber != null) {
                    Table.nativeSetLong(nativePtr, aVar.r, j2, roomNumber.longValue(), false);
                }
                String guestNameKana = smartKeyRealmObject.getGuestNameKana();
                if (guestNameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.s, j2, guestNameKana, false);
                }
                Date checkInDatetime = smartKeyRealmObject.getCheckInDatetime();
                if (checkInDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.t, j2, checkInDatetime.getTime(), false);
                }
                Date checkOutDatetime = smartKeyRealmObject.getCheckOutDatetime();
                if (checkOutDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.u, j2, checkOutDatetime.getTime(), false);
                }
                Date keyValidStartDatetime = smartKeyRealmObject.getKeyValidStartDatetime();
                if (keyValidStartDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.v, j2, keyValidStartDatetime.getTime(), false);
                }
                Date keyValidEndDatetime = smartKeyRealmObject.getKeyValidEndDatetime();
                if (keyValidEndDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.w, j2, keyValidEndDatetime.getTime(), false);
                }
                String hotelMapUrl = smartKeyRealmObject.getHotelMapUrl();
                if (hotelMapUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.x, j2, hotelMapUrl, false);
                }
                Table.nativeSetLong(nativePtr, aVar.y, j2, smartKeyRealmObject.getRoomFloor(), false);
                Table.nativeSetLong(nativePtr, aVar.z, j2, smartKeyRealmObject.getHotelMapCoordinateX(), false);
                Table.nativeSetLong(nativePtr, aVar.A, j2, smartKeyRealmObject.getHotelMapCoordinateY(), false);
                W<HotelRoomGuideRoute> hotelRoomGuideRoutes = smartKeyRealmObject.getHotelRoomGuideRoutes();
                if (hotelRoomGuideRoutes != null) {
                    OsList osList3 = new OsList(tableN1.v(j2), aVar.B);
                    for (HotelRoomGuideRoute hotelRoomGuideRoute : hotelRoomGuideRoutes) {
                        Long lValueOf3 = map.get(hotelRoomGuideRoute);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.in(m, hotelRoomGuideRoute, map));
                        }
                        osList3.k(lValueOf3.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long co(M m, SmartKeyRealmObject smartKeyRealmObject, Map<Z, Long> map) {
        long j;
        long j2;
        if ((smartKeyRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(smartKeyRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) smartKeyRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SmartKeyRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SmartKeyRealmObject.class);
        long j3 = aVar.e;
        String id = smartKeyRealmObject.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j3, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j3, id);
        }
        long j4 = jNativeFindFirstString;
        map.put(smartKeyRealmObject, Long.valueOf(j4));
        String receiptNo = smartKeyRealmObject.getReceiptNo();
        if (receiptNo != null) {
            Table.nativeSetString(nativePtr, aVar.f, j4, receiptNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, j4, false);
        }
        String hotelCodeValue = smartKeyRealmObject.getHotelCodeValue();
        if (hotelCodeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, j4, hotelCodeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, j4, false);
        }
        String buildingCodeValue = smartKeyRealmObject.getBuildingCodeValue();
        if (buildingCodeValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, j4, buildingCodeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, j4, false);
        }
        String keyStateValue = smartKeyRealmObject.getKeyStateValue();
        if (keyStateValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, j4, keyStateValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, j4, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.j, j4, smartKeyRealmObject.getOwner(), false);
        Table.nativeSetBoolean(nativePtr, aVar.k, j4, smartKeyRealmObject.getAssign(), false);
        Date downloadableNoticeDateTime = smartKeyRealmObject.getDownloadableNoticeDateTime();
        if (downloadableNoticeDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.l, j4, downloadableNoticeDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, j4, false);
        }
        Long keyId = smartKeyRealmObject.getKeyId();
        if (keyId != null) {
            Table.nativeSetLong(nativePtr, aVar.m, j4, keyId.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.m, j4, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.n, j4, smartKeyRealmObject.getIsLounge(), false);
        Table.nativeSetBoolean(nativePtr, aVar.o, j4, smartKeyRealmObject.getIsUnlocked(), false);
        OsList osList = new OsList(tableN1.v(j4), aVar.p);
        W<OnlineCheckinGuide> guides = smartKeyRealmObject.getGuides();
        if (guides == null || guides.size() != osList.Y()) {
            j = nativePtr;
            osList.K();
            if (guides != null) {
                for (OnlineCheckinGuide onlineCheckinGuide : guides) {
                    Long lValueOf = map.get(onlineCheckinGuide);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.nn(m, onlineCheckinGuide, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = guides.size();
            int i = 0;
            while (i < size) {
                OnlineCheckinGuide onlineCheckinGuide2 = guides.get(i);
                Long lValueOf2 = map.get(onlineCheckinGuide2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.nn(m, onlineCheckinGuide2, map));
                }
                osList.V(i, lValueOf2.longValue());
                i++;
                nativePtr = nativePtr;
            }
            j = nativePtr;
        }
        OsList osList2 = new OsList(tableN1.v(j4), aVar.q);
        W<OnlineCheckInNoticeInfo> notices = smartKeyRealmObject.getNotices();
        if (notices == null || notices.size() != osList2.Y()) {
            osList2.K();
            if (notices != null) {
                for (OnlineCheckInNoticeInfo onlineCheckInNoticeInfo : notices) {
                    Long lValueOf3 = map.get(onlineCheckInNoticeInfo);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.qn(m, onlineCheckInNoticeInfo, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = notices.size();
            for (int i2 = 0; i2 < size2; i2++) {
                OnlineCheckInNoticeInfo onlineCheckInNoticeInfo2 = notices.get(i2);
                Long lValueOf4 = map.get(onlineCheckInNoticeInfo2);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.qn(m, onlineCheckInNoticeInfo2, map));
                }
                osList2.V(i2, lValueOf4.longValue());
            }
        }
        Integer roomNumber = smartKeyRealmObject.getRoomNumber();
        if (roomNumber != null) {
            long j9 = aVar.r;
            long jLongValue = roomNumber.longValue();
            j2 = j;
            Table.nativeSetLong(j2, j9, j4, jLongValue, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.r, j4, false);
        }
        String guestNameKana = smartKeyRealmObject.getGuestNameKana();
        if (guestNameKana != null) {
            Table.nativeSetString(j2, aVar.s, j4, guestNameKana, false);
        } else {
            Table.nativeSetNull(j2, aVar.s, j4, false);
        }
        Date checkInDatetime = smartKeyRealmObject.getCheckInDatetime();
        if (checkInDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.t, j4, checkInDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.t, j4, false);
        }
        Date checkOutDatetime = smartKeyRealmObject.getCheckOutDatetime();
        if (checkOutDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.u, j4, checkOutDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.u, j4, false);
        }
        Date keyValidStartDatetime = smartKeyRealmObject.getKeyValidStartDatetime();
        if (keyValidStartDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.v, j4, keyValidStartDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.v, j4, false);
        }
        Date keyValidEndDatetime = smartKeyRealmObject.getKeyValidEndDatetime();
        if (keyValidEndDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.w, j4, keyValidEndDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.w, j4, false);
        }
        String hotelMapUrl = smartKeyRealmObject.getHotelMapUrl();
        if (hotelMapUrl != null) {
            Table.nativeSetString(j2, aVar.x, j4, hotelMapUrl, false);
        } else {
            Table.nativeSetNull(j2, aVar.x, j4, false);
        }
        Table.nativeSetLong(j2, aVar.y, j4, smartKeyRealmObject.getRoomFloor(), false);
        Table.nativeSetLong(j2, aVar.z, j4, smartKeyRealmObject.getHotelMapCoordinateX(), false);
        Table.nativeSetLong(j2, aVar.A, j4, smartKeyRealmObject.getHotelMapCoordinateY(), false);
        OsList osList3 = new OsList(tableN1.v(j4), aVar.B);
        W<HotelRoomGuideRoute> hotelRoomGuideRoutes = smartKeyRealmObject.getHotelRoomGuideRoutes();
        if (hotelRoomGuideRoutes == null || hotelRoomGuideRoutes.size() != osList3.Y()) {
            osList3.K();
            if (hotelRoomGuideRoutes != null) {
                for (HotelRoomGuideRoute hotelRoomGuideRoute : hotelRoomGuideRoutes) {
                    Long lValueOf5 = map.get(hotelRoomGuideRoute);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.kn(m, hotelRoomGuideRoute, map));
                    }
                    osList3.k(lValueOf5.longValue());
                }
            }
        } else {
            int size3 = hotelRoomGuideRoutes.size();
            for (int i3 = 0; i3 < size3; i3++) {
                HotelRoomGuideRoute hotelRoomGuideRoute2 = hotelRoomGuideRoutes.get(i3);
                Long lValueOf6 = map.get(hotelRoomGuideRoute2);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.kn(m, hotelRoomGuideRoute2, map));
                }
                osList3.V(i3, lValueOf6.longValue());
            }
        }
        return j4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void eo(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        a aVar;
        Table table;
        long j9;
        Table tableN1 = m.n1(SmartKeyRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar2 = (a) m.Y().h(SmartKeyRealmObject.class);
        long j10 = aVar2.e;
        while (it.hasNext()) {
            SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) it.next();
            if (!map.containsKey(smartKeyRealmObject)) {
                if ((smartKeyRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(smartKeyRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) smartKeyRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(smartKeyRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = smartKeyRealmObject.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j10, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j10, id);
                }
                long j11 = jNativeFindFirstString;
                map.put(smartKeyRealmObject, Long.valueOf(j11));
                String receiptNo = smartKeyRealmObject.getReceiptNo();
                if (receiptNo != null) {
                    Table.nativeSetString(nativePtr, aVar2.f, j11, receiptNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar2.f, j11, false);
                }
                String hotelCodeValue = smartKeyRealmObject.getHotelCodeValue();
                if (hotelCodeValue != null) {
                    Table.nativeSetString(nativePtr, aVar2.g, j11, hotelCodeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar2.g, j11, false);
                }
                String buildingCodeValue = smartKeyRealmObject.getBuildingCodeValue();
                if (buildingCodeValue != null) {
                    Table.nativeSetString(nativePtr, aVar2.h, j11, buildingCodeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar2.h, j11, false);
                }
                String keyStateValue = smartKeyRealmObject.getKeyStateValue();
                if (keyStateValue != null) {
                    Table.nativeSetString(nativePtr, aVar2.i, j11, keyStateValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar2.i, j11, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar2.j, j11, smartKeyRealmObject.getOwner(), false);
                Table.nativeSetBoolean(nativePtr, aVar2.k, j11, smartKeyRealmObject.getAssign(), false);
                Date downloadableNoticeDateTime = smartKeyRealmObject.getDownloadableNoticeDateTime();
                if (downloadableNoticeDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar2.l, j11, downloadableNoticeDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar2.l, j11, false);
                }
                Long keyId = smartKeyRealmObject.getKeyId();
                if (keyId != null) {
                    Table.nativeSetLong(nativePtr, aVar2.m, j11, keyId.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar2.m, j11, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar2.n, j11, smartKeyRealmObject.getIsLounge(), false);
                Table.nativeSetBoolean(nativePtr, aVar2.o, j11, smartKeyRealmObject.getIsUnlocked(), false);
                OsList osList = new OsList(tableN1.v(j11), aVar2.p);
                W<OnlineCheckinGuide> guides = smartKeyRealmObject.getGuides();
                if (guides == null || guides.size() != osList.Y()) {
                    j = nativePtr;
                    osList.K();
                    if (guides != null) {
                        for (OnlineCheckinGuide onlineCheckinGuide : guides) {
                            Long lValueOf = map.get(onlineCheckinGuide);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.nn(m, onlineCheckinGuide, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = guides.size();
                    int i = 0;
                    while (i < size) {
                        OnlineCheckinGuide onlineCheckinGuide2 = guides.get(i);
                        Long lValueOf2 = map.get(onlineCheckinGuide2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.nn(m, onlineCheckinGuide2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        size = size;
                        nativePtr = nativePtr;
                    }
                    j = nativePtr;
                }
                OsList osList2 = new OsList(tableN1.v(j11), aVar2.q);
                W<OnlineCheckInNoticeInfo> notices = smartKeyRealmObject.getNotices();
                if (notices == null || notices.size() != osList2.Y()) {
                    j2 = j11;
                    osList2.K();
                    if (notices != null) {
                        for (OnlineCheckInNoticeInfo onlineCheckInNoticeInfo : notices) {
                            Long lValueOf3 = map.get(onlineCheckInNoticeInfo);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.qn(m, onlineCheckInNoticeInfo, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = notices.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        OnlineCheckInNoticeInfo onlineCheckInNoticeInfo2 = notices.get(i2);
                        Long lValueOf4 = map.get(onlineCheckInNoticeInfo2);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.qn(m, onlineCheckInNoticeInfo2, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                        i2++;
                        notices = notices;
                        size2 = size2;
                        j11 = j11;
                    }
                    j2 = j11;
                }
                Integer roomNumber = smartKeyRealmObject.getRoomNumber();
                if (roomNumber != null) {
                    long j12 = aVar2.r;
                    long jLongValue = roomNumber.longValue();
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetLong(j3, j12, j4, jLongValue, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar2.r, j4, false);
                }
                String guestNameKana = smartKeyRealmObject.getGuestNameKana();
                if (guestNameKana != null) {
                    Table.nativeSetString(j3, aVar2.s, j4, guestNameKana, false);
                } else {
                    Table.nativeSetNull(j3, aVar2.s, j4, false);
                }
                Date checkInDatetime = smartKeyRealmObject.getCheckInDatetime();
                if (checkInDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar2.t, j4, checkInDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar2.t, j4, false);
                }
                Date checkOutDatetime = smartKeyRealmObject.getCheckOutDatetime();
                if (checkOutDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar2.u, j4, checkOutDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar2.u, j4, false);
                }
                Date keyValidStartDatetime = smartKeyRealmObject.getKeyValidStartDatetime();
                if (keyValidStartDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar2.v, j4, keyValidStartDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar2.v, j4, false);
                }
                Date keyValidEndDatetime = smartKeyRealmObject.getKeyValidEndDatetime();
                if (keyValidEndDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar2.w, j4, keyValidEndDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar2.w, j4, false);
                }
                String hotelMapUrl = smartKeyRealmObject.getHotelMapUrl();
                if (hotelMapUrl != null) {
                    Table.nativeSetString(j3, aVar2.x, j4, hotelMapUrl, false);
                } else {
                    Table.nativeSetNull(j3, aVar2.x, j4, false);
                }
                Table.nativeSetLong(j3, aVar2.y, j4, smartKeyRealmObject.getRoomFloor(), false);
                Table.nativeSetLong(j3, aVar2.z, j4, smartKeyRealmObject.getHotelMapCoordinateX(), false);
                Table.nativeSetLong(j3, aVar2.A, j4, smartKeyRealmObject.getHotelMapCoordinateY(), false);
                OsList osList3 = new OsList(tableN1.v(j4), aVar2.B);
                W<HotelRoomGuideRoute> hotelRoomGuideRoutes = smartKeyRealmObject.getHotelRoomGuideRoutes();
                if (hotelRoomGuideRoutes == null || hotelRoomGuideRoutes.size() != osList3.Y()) {
                    aVar = aVar2;
                    table = tableN1;
                    j9 = j3;
                    osList3.K();
                    if (hotelRoomGuideRoutes != null) {
                        for (HotelRoomGuideRoute hotelRoomGuideRoute : hotelRoomGuideRoutes) {
                            Long lValueOf5 = map.get(hotelRoomGuideRoute);
                            if (lValueOf5 == null) {
                                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.kn(m, hotelRoomGuideRoute, map));
                            }
                            osList3.k(lValueOf5.longValue());
                        }
                    }
                } else {
                    int size3 = hotelRoomGuideRoutes.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        HotelRoomGuideRoute hotelRoomGuideRoute2 = hotelRoomGuideRoutes.get(i3);
                        Long lValueOf6 = map.get(hotelRoomGuideRoute2);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.kn(m, hotelRoomGuideRoute2, map));
                        }
                        osList3.V(i3, lValueOf6.longValue());
                        i3++;
                        tableN1 = tableN1;
                        aVar2 = aVar2;
                        j3 = j3;
                    }
                    aVar = aVar2;
                    table = tableN1;
                    j9 = j3;
                }
                tableN1 = table;
                aVar2 = aVar;
                nativePtr = j9;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy fo(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SmartKeyRealmObject.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_smartkeyrealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_smartkeyrealmobjectrealmproxy;
    }

    static SmartKeyRealmObject go(M m, a aVar, SmartKeyRealmObject smartKeyRealmObject, SmartKeyRealmObject smartKeyRealmObject2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        Set<EnumC1610u> set2 = set;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SmartKeyRealmObject.class), set2);
        osObjectBuilder.n1(aVar.e, smartKeyRealmObject2.getId());
        osObjectBuilder.n1(aVar.f, smartKeyRealmObject2.getReceiptNo());
        osObjectBuilder.n1(aVar.g, smartKeyRealmObject2.getHotelCodeValue());
        osObjectBuilder.n1(aVar.h, smartKeyRealmObject2.getBuildingCodeValue());
        osObjectBuilder.n1(aVar.i, smartKeyRealmObject2.getKeyStateValue());
        osObjectBuilder.b1(aVar.j, Boolean.valueOf(smartKeyRealmObject2.getOwner()));
        osObjectBuilder.b1(aVar.k, Boolean.valueOf(smartKeyRealmObject2.getAssign()));
        osObjectBuilder.d1(aVar.l, smartKeyRealmObject2.getDownloadableNoticeDateTime());
        osObjectBuilder.i1(aVar.m, smartKeyRealmObject2.getKeyId());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(smartKeyRealmObject2.getIsLounge()));
        osObjectBuilder.b1(aVar.o, Boolean.valueOf(smartKeyRealmObject2.getIsUnlocked()));
        W<OnlineCheckinGuide> guides = smartKeyRealmObject2.getGuides();
        if (guides != null) {
            W w = new W();
            int i = 0;
            while (i < guides.size()) {
                OnlineCheckinGuide onlineCheckinGuide = guides.get(i);
                OnlineCheckinGuide onlineCheckinGuide2 = (OnlineCheckinGuide) map.get(onlineCheckinGuide);
                if (onlineCheckinGuide2 != null) {
                    w.add(onlineCheckinGuide2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy.a) m.Y().h(OnlineCheckinGuide.class), onlineCheckinGuide, true, map, set2));
                }
                i++;
                set2 = set;
            }
            osObjectBuilder.m1(aVar.p, w);
        } else {
            osObjectBuilder.m1(aVar.p, new W());
        }
        W<OnlineCheckInNoticeInfo> notices = smartKeyRealmObject2.getNotices();
        if (notices != null) {
            W w2 = new W();
            for (int i2 = 0; i2 < notices.size(); i2++) {
                OnlineCheckInNoticeInfo onlineCheckInNoticeInfo = notices.get(i2);
                OnlineCheckInNoticeInfo onlineCheckInNoticeInfo2 = (OnlineCheckInNoticeInfo) map.get(onlineCheckInNoticeInfo);
                if (onlineCheckInNoticeInfo2 != null) {
                    w2.add(onlineCheckInNoticeInfo2);
                } else {
                    w2.add(jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.jn(m, (jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy.a) m.Y().h(OnlineCheckInNoticeInfo.class), onlineCheckInNoticeInfo, true, map, set));
                }
            }
            osObjectBuilder.m1(aVar.q, w2);
        } else {
            osObjectBuilder.m1(aVar.q, new W());
        }
        osObjectBuilder.h1(aVar.r, smartKeyRealmObject2.getRoomNumber());
        osObjectBuilder.n1(aVar.s, smartKeyRealmObject2.getGuestNameKana());
        osObjectBuilder.d1(aVar.t, smartKeyRealmObject2.getCheckInDatetime());
        osObjectBuilder.d1(aVar.u, smartKeyRealmObject2.getCheckOutDatetime());
        osObjectBuilder.d1(aVar.v, smartKeyRealmObject2.getKeyValidStartDatetime());
        osObjectBuilder.d1(aVar.w, smartKeyRealmObject2.getKeyValidEndDatetime());
        osObjectBuilder.n1(aVar.x, smartKeyRealmObject2.getHotelMapUrl());
        osObjectBuilder.h1(aVar.y, Integer.valueOf(smartKeyRealmObject2.getRoomFloor()));
        osObjectBuilder.h1(aVar.z, Integer.valueOf(smartKeyRealmObject2.getHotelMapCoordinateX()));
        osObjectBuilder.h1(aVar.A, Integer.valueOf(smartKeyRealmObject2.getHotelMapCoordinateY()));
        W<HotelRoomGuideRoute> hotelRoomGuideRoutes = smartKeyRealmObject2.getHotelRoomGuideRoutes();
        if (hotelRoomGuideRoutes != null) {
            W w3 = new W();
            for (int i3 = 0; i3 < hotelRoomGuideRoutes.size(); i3++) {
                HotelRoomGuideRoute hotelRoomGuideRoute = hotelRoomGuideRoutes.get(i3);
                HotelRoomGuideRoute hotelRoomGuideRoute2 = (HotelRoomGuideRoute) map.get(hotelRoomGuideRoute);
                if (hotelRoomGuideRoute2 != null) {
                    w3.add(hotelRoomGuideRoute2);
                } else {
                    w3.add(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy.a) m.Y().h(HotelRoomGuideRoute.class), hotelRoomGuideRoute, true, map, set));
                }
            }
            osObjectBuilder.m1(aVar.B, w3);
        } else {
            osObjectBuilder.m1(aVar.B, new W());
        }
        osObjectBuilder.p1();
        return smartKeyRealmObject;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: A8 */
    public boolean getIsLounge() {
        this.z.e().i();
        return this.z.f().D(this.y.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void Aa(Date date) {
        if (!this.z.g()) {
            this.z.e().i();
            if (date == null) {
                this.z.f().n(this.y.w);
                return;
            } else {
                this.z.f().t(this.y.w, date);
                return;
            }
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (date == null) {
                qVarF.b().N(this.y.w, qVarF.T(), true);
            } else {
                qVarF.b().J(this.y.w, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void Ag(Date date) {
        if (!this.z.g()) {
            this.z.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'checkOutDatetime' to null.");
            }
            this.z.f().t(this.y.u, date);
            return;
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'checkOutDatetime' to null.");
            }
            qVarF.b().J(this.y.u, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void Am(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                this.z.f().n(this.y.s);
                return;
            } else {
                this.z.f().a(this.y.s, str);
                return;
            }
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                qVarF.b().N(this.y.s, qVarF.T(), true);
            } else {
                qVarF.b().O(this.y.s, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void Fd(int i) {
        if (!this.z.g()) {
            this.z.e().i();
            this.z.f().j(this.y.y, i);
        } else if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            qVarF.b().M(this.y.y, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void G8(W<HotelRoomGuideRoute> w) {
        int i = 0;
        if (this.z.g()) {
            if (!this.z.c() || this.z.d().contains("hotelRoomGuideRoutes")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.z.e();
                W<HotelRoomGuideRoute> w2 = new W<>();
                for (HotelRoomGuideRoute hotelRoomGuideRoute : w) {
                    if (hotelRoomGuideRoute == null || AbstractC1490c0.Wm(hotelRoomGuideRoute)) {
                        w2.add(hotelRoomGuideRoute);
                    } else {
                        w2.add((HotelRoomGuideRoute) m.Z0(hotelRoomGuideRoute, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.z.e().i();
        OsList osListG = this.z.f().G(this.y.B);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (HotelRoomGuideRoute) w.get(i);
                this.z.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (HotelRoomGuideRoute) w.get(i);
            this.z.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: Gb */
    public Date getDownloadableNoticeDateTime() {
        this.z.e().i();
        if (this.z.f().k(this.y.l)) {
            return null;
        }
        return this.z.f().H(this.y.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void I(boolean z) {
        if (!this.z.g()) {
            this.z.e().i();
            this.z.f().x(this.y.j, z);
        } else if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            qVarF.b().I(this.y.j, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: Ig */
    public String getKeyStateValue() {
        this.z.e().i();
        return this.z.f().O(this.y.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void Jm(boolean z) {
        if (!this.z.g()) {
            this.z.e().i();
            this.z.f().x(this.y.k, z);
        } else if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            qVarF.b().I(this.y.k, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.z != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.y = (a) dVar.c();
        J<SmartKeyRealmObject> j = new J<>(this);
        this.z = j;
        j.m(dVar.e());
        this.z.n(dVar.f());
        this.z.j(dVar.b());
        this.z.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: L */
    public boolean getOwner() {
        this.z.e().i();
        return this.z.f().D(this.y.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: Ld */
    public W<OnlineCheckInNoticeInfo> getNotices() {
        this.z.e().i();
        W<OnlineCheckInNoticeInfo> w = this.B;
        if (w != null) {
            return w;
        }
        W<OnlineCheckInNoticeInfo> w2 = new W<>(OnlineCheckInNoticeInfo.class, this.z.f().G(this.y.q), this.z.e());
        this.B = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void Ml(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'hotelMapUrl' to null.");
            }
            this.z.f().a(this.y.x, str);
            return;
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'hotelMapUrl' to null.");
            }
            qVarF.b().O(this.y.x, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void N(String str) {
        if (this.z.g()) {
            return;
        }
        this.z.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: N8 */
    public Date getKeyValidEndDatetime() {
        this.z.e().i();
        if (this.z.f().k(this.y.w)) {
            return null;
        }
        return this.z.f().H(this.y.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: Ob */
    public Integer getRoomNumber() {
        this.z.e().i();
        if (this.z.f().k(this.y.r)) {
            return null;
        }
        return Integer.valueOf((int) this.z.f().E(this.y.r));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: P3 */
    public String getHotelCodeValue() {
        this.z.e().i();
        return this.z.f().O(this.y.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: R6 */
    public W<OnlineCheckinGuide> getGuides() {
        this.z.e().i();
        W<OnlineCheckinGuide> w = this.A;
        if (w != null) {
            return w;
        }
        W<OnlineCheckinGuide> w2 = new W<>(OnlineCheckinGuide.class, this.z.f().G(this.y.p), this.z.e());
        this.A = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: T8 */
    public int getHotelMapCoordinateX() {
        this.z.e().i();
        return (int) this.z.f().E(this.y.z);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void Ui(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                this.z.f().n(this.y.h);
                return;
            } else {
                this.z.f().a(this.y.h, str);
                return;
            }
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                qVarF.b().N(this.y.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.y.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: Xd */
    public String getGuestNameKana() {
        this.z.e().i();
        return this.z.f().O(this.y.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: a */
    public String getId() {
        this.z.e().i();
        return this.z.f().O(this.y.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: al */
    public Date getCheckOutDatetime() {
        this.z.e().i();
        return this.z.f().H(this.y.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: cm */
    public Date getKeyValidStartDatetime() {
        this.z.e().i();
        if (this.z.f().k(this.y.v)) {
            return null;
        }
        return this.z.f().H(this.y.v);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: ec */
    public int getRoomFloor() {
        this.z.e().i();
        return (int) this.z.f().E(this.y.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: ee */
    public String getHotelMapUrl() {
        this.z.e().i();
        return this.z.f().O(this.y.x);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void h0(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            this.z.f().a(this.y.f, str);
            return;
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            qVarF.b().O(this.y.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: h8 */
    public Long getKeyId() {
        this.z.e().i();
        if (this.z.f().k(this.y.m)) {
            return null;
        }
        return Long.valueOf(this.z.f().E(this.y.m));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void h9(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'keyStateValue' to null.");
            }
            this.z.f().a(this.y.i, str);
            return;
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'keyStateValue' to null.");
            }
            qVarF.b().O(this.y.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void km(boolean z) {
        if (!this.z.g()) {
            this.z.e().i();
            this.z.f().x(this.y.n, z);
        } else if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            qVarF.b().I(this.y.n, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: l0 */
    public String getReceiptNo() {
        this.z.e().i();
        return this.z.f().O(this.y.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void l7(int i) {
        if (!this.z.g()) {
            this.z.e().i();
            this.z.f().j(this.y.z, i);
        } else if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            qVarF.b().M(this.y.z, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: l9 */
    public boolean getAssign() {
        this.z.e().i();
        return this.z.f().D(this.y.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void lg(W<OnlineCheckinGuide> w) {
        int i = 0;
        if (this.z.g()) {
            if (!this.z.c() || this.z.d().contains("guides")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.z.e();
                W<OnlineCheckinGuide> w2 = new W<>();
                for (OnlineCheckinGuide onlineCheckinGuide : w) {
                    if (onlineCheckinGuide == null || AbstractC1490c0.Wm(onlineCheckinGuide)) {
                        w2.add(onlineCheckinGuide);
                    } else {
                        w2.add((OnlineCheckinGuide) m.b1(onlineCheckinGuide, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.z.e().i();
        OsList osListG = this.z.f().G(this.y.p);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (OnlineCheckinGuide) w.get(i);
                this.z.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (OnlineCheckinGuide) w.get(i);
            this.z.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: lk */
    public int getHotelMapCoordinateY() {
        this.z.e().i();
        return (int) this.z.f().E(this.y.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void ml(Integer num) {
        if (!this.z.g()) {
            this.z.e().i();
            if (num == null) {
                this.z.f().n(this.y.r);
                return;
            } else {
                this.z.f().j(this.y.r, num.intValue());
                return;
            }
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (num == null) {
                qVarF.b().N(this.y.r, qVarF.T(), true);
            } else {
                qVarF.b().M(this.y.r, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: oj */
    public boolean getIsUnlocked() {
        this.z.e().i();
        return this.z.f().D(this.y.o);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void om(Date date) {
        if (!this.z.g()) {
            this.z.e().i();
            if (date == null) {
                this.z.f().n(this.y.v);
                return;
            } else {
                this.z.f().t(this.y.v, date);
                return;
            }
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (date == null) {
                qVarF.b().N(this.y.v, qVarF.T(), true);
            } else {
                qVarF.b().J(this.y.v, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: p8 */
    public Date getCheckInDatetime() {
        this.z.e().i();
        return this.z.f().H(this.y.t);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void ph(Date date) {
        if (!this.z.g()) {
            this.z.e().i();
            if (date == null) {
                this.z.f().n(this.y.l);
                return;
            } else {
                this.z.f().t(this.y.l, date);
                return;
            }
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (date == null) {
                qVarF.b().N(this.y.l, qVarF.T(), true);
            } else {
                qVarF.b().J(this.y.l, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void qa(int i) {
        if (!this.z.g()) {
            this.z.e().i();
            this.z.f().j(this.y.A, i);
        } else if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            qVarF.b().M(this.y.A, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: qm */
    public W<HotelRoomGuideRoute> getHotelRoomGuideRoutes() {
        this.z.e().i();
        W<HotelRoomGuideRoute> w = this.C;
        if (w != null) {
            return w;
        }
        W<HotelRoomGuideRoute> w2 = new W<>(HotelRoomGuideRoute.class, this.z.f().G(this.y.B), this.z.e());
        this.C = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void si(W<OnlineCheckInNoticeInfo> w) {
        int i = 0;
        if (this.z.g()) {
            if (!this.z.c() || this.z.d().contains("notices")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.z.e();
                W<OnlineCheckInNoticeInfo> w2 = new W<>();
                for (OnlineCheckInNoticeInfo onlineCheckInNoticeInfo : w) {
                    if (onlineCheckInNoticeInfo == null || AbstractC1490c0.Wm(onlineCheckInNoticeInfo)) {
                        w2.add(onlineCheckInNoticeInfo);
                    } else {
                        w2.add((OnlineCheckInNoticeInfo) m.b1(onlineCheckInNoticeInfo, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.z.e().i();
        OsList osListG = this.z.f().G(this.y.q);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (OnlineCheckInNoticeInfo) w.get(i);
                this.z.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (OnlineCheckInNoticeInfo) w.get(i);
            this.z.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    /* JADX INFO: renamed from: t9 */
    public String getBuildingCodeValue() {
        this.z.e().i();
        return this.z.f().O(this.y.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void ui(boolean z) {
        if (!this.z.g()) {
            this.z.e().i();
            this.z.f().x(this.y.o, z);
        } else if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            qVarF.b().I(this.y.o, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void vc(Date date) {
        if (!this.z.g()) {
            this.z.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'checkInDatetime' to null.");
            }
            this.z.f().t(this.y.t, date);
            return;
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'checkInDatetime' to null.");
            }
            qVarF.b().J(this.y.t, qVarF.T(), date, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.z;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void ye(Long l) {
        if (!this.z.g()) {
            this.z.e().i();
            if (l == null) {
                this.z.f().n(this.y.m);
                return;
            } else {
                this.z.f().j(this.y.m, l.longValue());
                return;
            }
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (l == null) {
                qVarF.b().N(this.y.m, qVarF.T(), true);
            } else {
                qVarF.b().M(this.y.m, qVarF.T(), l.longValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject, io.realm.J4
    public void z3(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'hotelCodeValue' to null.");
            }
            this.z.f().a(this.y.g, str);
            return;
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'hotelCodeValue' to null.");
            }
            qVarF.b().O(this.y.g, qVarF.T(), str, true);
        }
    }
}
