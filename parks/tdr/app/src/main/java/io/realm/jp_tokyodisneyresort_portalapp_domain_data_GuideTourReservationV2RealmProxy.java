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
import jp.tokyodisneyresort.portalapp.domain.data.EventProgram;
import jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy extends GuideTourReservationV2 implements io.realm.internal.o, InterfaceC1613u2 {
    private static final OsObjectSchemaInfo F = sn();
    private a B;
    private J<GuideTourReservationV2> C;
    private W<RealmString> D;
    private W<RealmString> E;

    static final class a extends io.realm.internal.c {
        long A;
        long B;
        long C;
        long D;
        long E;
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
            super(27);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("GuideTourReservationV2");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("owner", "owner", osObjectSchemaInfoB);
            this.g = a("url", "url", osObjectSchemaInfoB);
            this.h = a("displayDates", "displayDates", osObjectSchemaInfoB);
            this.i = a("receiptNo", "receiptNo", osObjectSchemaInfoB);
            this.j = a("reservationNo", "reservationNo", osObjectSchemaInfoB);
            this.k = a("receiptDatetime", "receiptDatetime", osObjectSchemaInfoB);
            this.l = a("changeReceiptDatetime", "changeReceiptDatetime", osObjectSchemaInfoB);
            this.m = a("reservationName", "reservationName", osObjectSchemaInfoB);
            this.n = a("allInclusive", "allInclusive", osObjectSchemaInfoB);
            this.o = a("eventProgram", "eventProgram", osObjectSchemaInfoB);
            this.p = a("productName", "productName", osObjectSchemaInfoB);
            this.q = a("useDate", "useDate", osObjectSchemaInfoB);
            this.r = a("useDateTime", "useDateTime", osObjectSchemaInfoB);
            this.s = a("seqNum", "seqNum", osObjectSchemaInfoB);
            this.t = a("adultNum", "adultNum", osObjectSchemaInfoB);
            this.u = a("childNum", "childNum", osObjectSchemaInfoB);
            this.v = a("childDetails", "childDetails", osObjectSchemaInfoB);
            this.w = a("wheelChairNum", "wheelChairNum", osObjectSchemaInfoB);
            this.x = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.y = a("mapId", "mapId", osObjectSchemaInfoB);
            this.z = a("latitude", "latitude", osObjectSchemaInfoB);
            this.A = a("longitude", "longitude", osObjectSchemaInfoB);
            this.B = a("insideMap", "insideMap", osObjectSchemaInfoB);
            this.C = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.D = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.E = a("title", "title", osObjectSchemaInfoB);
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
            aVar2.C = aVar.C;
            aVar2.D = aVar.D;
            aVar2.E = aVar.E;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy() {
        this.C.k();
    }

    public static GuideTourReservationV2 on(M m, a aVar, GuideTourReservationV2 guideTourReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(guideTourReservationV2);
        if (oVar != null) {
            return (GuideTourReservationV2) oVar;
        }
        Set<EnumC1610u> set2 = set;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(GuideTourReservationV2.class), set2);
        osObjectBuilder.n1(aVar.e, guideTourReservationV2.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(guideTourReservationV2.getOwner()));
        osObjectBuilder.n1(aVar.g, guideTourReservationV2.getUrl());
        osObjectBuilder.n1(aVar.i, guideTourReservationV2.getReceiptNo());
        osObjectBuilder.n1(aVar.j, guideTourReservationV2.getReservationNo());
        osObjectBuilder.d1(aVar.k, guideTourReservationV2.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, guideTourReservationV2.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, guideTourReservationV2.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(guideTourReservationV2.getAllInclusive()));
        osObjectBuilder.n1(aVar.p, guideTourReservationV2.getProductName());
        osObjectBuilder.d1(aVar.q, guideTourReservationV2.getUseDate());
        osObjectBuilder.d1(aVar.r, guideTourReservationV2.getUseDateTime());
        osObjectBuilder.h1(aVar.s, Integer.valueOf(guideTourReservationV2.getSeqNum()));
        osObjectBuilder.h1(aVar.t, guideTourReservationV2.getAdultNum());
        osObjectBuilder.h1(aVar.u, guideTourReservationV2.getChildNum());
        osObjectBuilder.h1(aVar.w, guideTourReservationV2.getWheelChairNum());
        osObjectBuilder.n1(aVar.x, guideTourReservationV2.getAnalyticsName());
        osObjectBuilder.n1(aVar.y, guideTourReservationV2.getMapId());
        osObjectBuilder.n1(aVar.z, guideTourReservationV2.getLatitude());
        osObjectBuilder.n1(aVar.A, guideTourReservationV2.getLongitude());
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(guideTourReservationV2.getInsideMap()));
        osObjectBuilder.h1(aVar.C, Integer.valueOf(guideTourReservationV2.getIconRes()));
        osObjectBuilder.h1(aVar.D, Integer.valueOf(guideTourReservationV2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.E, guideTourReservationV2.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxyYn = yn(m, osObjectBuilder.o1());
        map.put(guideTourReservationV2, jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxyYn);
        W<RealmString> displayDates = guideTourReservationV2.getDisplayDates();
        if (displayDates != null) {
            W<RealmString> displayDates2 = jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxyYn.getDisplayDates();
            displayDates2.clear();
            int i = 0;
            while (i < displayDates.size()) {
                RealmString realmString = displayDates.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    displayDates2.add(realmString2);
                } else {
                    displayDates2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z, map, set2));
                }
                i++;
                set2 = set;
            }
        }
        EventProgram eventProgram = guideTourReservationV2.getEventProgram();
        if (eventProgram == null) {
            jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxyYn.k6(null);
        } else {
            EventProgram eventProgram2 = (EventProgram) map.get(eventProgram);
            if (eventProgram2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxyYn.k6(eventProgram2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxyYn.k6(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.a) m.Y().h(EventProgram.class), eventProgram, z, map, set));
            }
        }
        W<RealmString> childDetails = guideTourReservationV2.getChildDetails();
        if (childDetails != null) {
            W<RealmString> childDetails2 = jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxyYn.getChildDetails();
            childDetails2.clear();
            for (int i2 = 0; i2 < childDetails.size(); i2++) {
                RealmString realmString3 = childDetails.get(i2);
                RealmString realmString4 = (RealmString) map.get(realmString3);
                if (realmString4 != null) {
                    childDetails2.add(realmString4);
                } else {
                    childDetails2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString3, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxyYn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GuideTourReservationV2 pn(M m, a aVar, GuideTourReservationV2 guideTourReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((guideTourReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(guideTourReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) guideTourReservationV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return guideTourReservationV2;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(guideTourReservationV2);
        if (oVar2 != null) {
            return (GuideTourReservationV2) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(GuideTourReservationV2.class);
            long jI = tableN1.i(aVar.e, guideTourReservationV2.getId());
            if (jI == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jI), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy();
                    map.put(guideTourReservationV2, jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxy);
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
        return z2 ? zn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxy, guideTourReservationV2, map, set) : on(m, aVar, guideTourReservationV2, z, map, set);
    }

    public static a qn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GuideTourReservationV2 rn(GuideTourReservationV2 guideTourReservationV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        GuideTourReservationV2 guideTourReservationV3;
        if (i > i2 || guideTourReservationV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(guideTourReservationV2);
        if (aVar == null) {
            guideTourReservationV3 = new GuideTourReservationV2();
            map.put(guideTourReservationV2, new io.realm.internal.o.a<>(i, guideTourReservationV3));
        } else {
            if (i >= aVar.a) {
                return (GuideTourReservationV2) aVar.b;
            }
            GuideTourReservationV2 guideTourReservationV4 = (GuideTourReservationV2) aVar.b;
            aVar.a = i;
            guideTourReservationV3 = guideTourReservationV4;
        }
        guideTourReservationV3.N(guideTourReservationV2.getId());
        guideTourReservationV3.I(guideTourReservationV2.getOwner());
        guideTourReservationV3.u(guideTourReservationV2.getUrl());
        if (i == i2) {
            guideTourReservationV3.k0(null);
        } else {
            W<RealmString> displayDates = guideTourReservationV2.getDisplayDates();
            W<RealmString> w = new W<>();
            guideTourReservationV3.k0(w);
            int i3 = i + 1;
            int size = displayDates.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(displayDates.get(i4), i3, i2, map));
            }
        }
        guideTourReservationV3.h0(guideTourReservationV2.getReceiptNo());
        guideTourReservationV3.Q0(guideTourReservationV2.getReservationNo());
        guideTourReservationV3.w0(guideTourReservationV2.getReceiptDatetime());
        guideTourReservationV3.B0(guideTourReservationV2.getChangeReceiptDatetime());
        guideTourReservationV3.F0(guideTourReservationV2.getReservationName());
        guideTourReservationV3.E0(guideTourReservationV2.getAllInclusive());
        int i9 = i + 1;
        guideTourReservationV3.k6(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.gn(guideTourReservationV2.getEventProgram(), i9, i2, map));
        guideTourReservationV3.I2(guideTourReservationV2.getProductName());
        guideTourReservationV3.a0(guideTourReservationV2.getUseDate());
        guideTourReservationV3.g1(guideTourReservationV2.getUseDateTime());
        guideTourReservationV3.q1(guideTourReservationV2.getSeqNum());
        guideTourReservationV3.C1(guideTourReservationV2.getAdultNum());
        guideTourReservationV3.z1(guideTourReservationV2.getChildNum());
        if (i == i2) {
            guideTourReservationV3.o1(null);
        } else {
            W<RealmString> childDetails = guideTourReservationV2.getChildDetails();
            W<RealmString> w2 = new W<>();
            guideTourReservationV3.o1(w2);
            int size2 = childDetails.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(childDetails.get(i10), i9, i2, map));
            }
        }
        guideTourReservationV3.R2(guideTourReservationV2.getWheelChairNum());
        guideTourReservationV3.q(guideTourReservationV2.getAnalyticsName());
        guideTourReservationV3.z(guideTourReservationV2.getMapId());
        guideTourReservationV3.p(guideTourReservationV2.getLatitude());
        guideTourReservationV3.o(guideTourReservationV2.getLongitude());
        guideTourReservationV3.t(guideTourReservationV2.getInsideMap());
        guideTourReservationV3.y(guideTourReservationV2.getIconRes());
        guideTourReservationV3.x(guideTourReservationV2.getSelectedIconRes());
        guideTourReservationV3.i(guideTourReservationV2.getTitle());
        return guideTourReservationV3;
    }

    private static OsObjectSchemaInfo sn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "GuideTourReservationV2", false, 27, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.BOOLEAN;
        bVar.b("", "owner", realmFieldType2, false, false, true);
        bVar.b("", "url", realmFieldType, false, false, false);
        RealmFieldType realmFieldType3 = RealmFieldType.LIST;
        bVar.a("", "displayDates", realmFieldType3, "RealmString");
        bVar.b("", "receiptNo", realmFieldType, false, false, true);
        bVar.b("", "reservationNo", realmFieldType, false, false, true);
        RealmFieldType realmFieldType4 = RealmFieldType.DATE;
        bVar.b("", "receiptDatetime", realmFieldType4, false, false, true);
        bVar.b("", "changeReceiptDatetime", realmFieldType4, false, false, false);
        bVar.b("", "reservationName", realmFieldType, false, false, false);
        bVar.b("", "allInclusive", realmFieldType2, false, false, true);
        bVar.a("", "eventProgram", RealmFieldType.OBJECT, "EventProgram");
        bVar.b("", "productName", realmFieldType, false, false, false);
        bVar.b("", "useDate", realmFieldType4, false, false, true);
        bVar.b("", "useDateTime", realmFieldType4, false, false, false);
        RealmFieldType realmFieldType5 = RealmFieldType.INTEGER;
        bVar.b("", "seqNum", realmFieldType5, false, false, true);
        bVar.b("", "adultNum", realmFieldType5, false, false, false);
        bVar.b("", "childNum", realmFieldType5, false, false, false);
        bVar.a("", "childDetails", realmFieldType3, "RealmString");
        bVar.b("", "wheelChairNum", realmFieldType5, false, false, false);
        bVar.b("", "analyticsName", realmFieldType, false, false, true);
        bVar.b("", "mapId", realmFieldType, false, false, true);
        bVar.b("", "latitude", realmFieldType, false, false, false);
        bVar.b("", "longitude", realmFieldType, false, false, false);
        bVar.b("", "insideMap", realmFieldType2, false, false, true);
        bVar.b("", "iconRes", realmFieldType5, false, false, true);
        bVar.b("", "selectedIconRes", realmFieldType5, false, false, true);
        bVar.b("", "title", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo tn() {
        return F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long un(M m, GuideTourReservationV2 guideTourReservationV2, Map<Z, Long> map) {
        if ((guideTourReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(guideTourReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) guideTourReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(GuideTourReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GuideTourReservationV2.class);
        long j = aVar.e;
        String id = guideTourReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
        } else {
            Table.Q(id);
        }
        long j2 = jNativeFindFirstString;
        map.put(guideTourReservationV2, Long.valueOf(j2));
        Table.nativeSetBoolean(nativePtr, aVar.f, j2, guideTourReservationV2.getOwner(), false);
        String url = guideTourReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
        }
        W<RealmString> displayDates = guideTourReservationV2.getDisplayDates();
        if (displayDates != null) {
            OsList osList = new OsList(tableN1.v(j2), aVar.h);
            for (RealmString realmString : displayDates) {
                Long lValueOf = map.get(realmString);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        String receiptNo = guideTourReservationV2.getReceiptNo();
        if (receiptNo != null) {
            Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
        }
        String reservationNo = guideTourReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
        }
        Date receiptDatetime = guideTourReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
        }
        Date changeReceiptDatetime = guideTourReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
        }
        String reservationName = guideTourReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.n, j2, guideTourReservationV2.getAllInclusive(), false);
        EventProgram eventProgram = guideTourReservationV2.getEventProgram();
        if (eventProgram != null) {
            Long lValueOf2 = map.get(eventProgram);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.jn(m, eventProgram, map));
            }
            Table.nativeSetLink(nativePtr, aVar.o, j2, lValueOf2.longValue(), false);
        }
        String productName = guideTourReservationV2.getProductName();
        if (productName != null) {
            Table.nativeSetString(nativePtr, aVar.p, j2, productName, false);
        }
        Date useDate = guideTourReservationV2.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.q, j2, useDate.getTime(), false);
        }
        Date useDateTime = guideTourReservationV2.getUseDateTime();
        if (useDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.r, j2, useDateTime.getTime(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.s, j2, guideTourReservationV2.getSeqNum(), false);
        Integer adultNum = guideTourReservationV2.getAdultNum();
        if (adultNum != null) {
            Table.nativeSetLong(nativePtr, aVar.t, j2, adultNum.longValue(), false);
        }
        Integer childNum = guideTourReservationV2.getChildNum();
        if (childNum != null) {
            Table.nativeSetLong(nativePtr, aVar.u, j2, childNum.longValue(), false);
        }
        W<RealmString> childDetails = guideTourReservationV2.getChildDetails();
        if (childDetails != null) {
            OsList osList2 = new OsList(tableN1.v(j2), aVar.v);
            for (RealmString realmString2 : childDetails) {
                Long lValueOf3 = map.get(realmString2);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString2, map));
                }
                osList2.k(lValueOf3.longValue());
            }
        }
        Integer wheelChairNum = guideTourReservationV2.getWheelChairNum();
        if (wheelChairNum != null) {
            Table.nativeSetLong(nativePtr, aVar.w, j2, wheelChairNum.longValue(), false);
        }
        String analyticsName = guideTourReservationV2.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.x, j2, analyticsName, false);
        }
        String mapId = guideTourReservationV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.y, j2, mapId, false);
        }
        String latitude = guideTourReservationV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.z, j2, latitude, false);
        }
        String longitude = guideTourReservationV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.A, j2, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.B, j2, guideTourReservationV2.getInsideMap(), false);
        Table.nativeSetLong(nativePtr, aVar.C, j2, guideTourReservationV2.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.D, j2, guideTourReservationV2.getSelectedIconRes(), false);
        String title = guideTourReservationV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.E, j2, title, false);
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void vn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(GuideTourReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GuideTourReservationV2.class);
        long j = aVar.e;
        while (it.hasNext()) {
            GuideTourReservationV2 guideTourReservationV2 = (GuideTourReservationV2) it.next();
            if (!map.containsKey(guideTourReservationV2)) {
                if ((guideTourReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(guideTourReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) guideTourReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(guideTourReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = guideTourReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
                } else {
                    Table.Q(id);
                }
                long j2 = jNativeFindFirstString;
                map.put(guideTourReservationV2, Long.valueOf(j2));
                Table.nativeSetBoolean(nativePtr, aVar.f, j2, guideTourReservationV2.getOwner(), false);
                String url = guideTourReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
                }
                W<RealmString> displayDates = guideTourReservationV2.getDisplayDates();
                if (displayDates != null) {
                    OsList osList = new OsList(tableN1.v(j2), aVar.h);
                    for (RealmString realmString : displayDates) {
                        Long lValueOf = map.get(realmString);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                String receiptNo = guideTourReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
                }
                String reservationNo = guideTourReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
                }
                Date receiptDatetime = guideTourReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
                }
                Date changeReceiptDatetime = guideTourReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
                }
                String reservationName = guideTourReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.n, j2, guideTourReservationV2.getAllInclusive(), false);
                EventProgram eventProgram = guideTourReservationV2.getEventProgram();
                if (eventProgram != null) {
                    Long lValueOf2 = map.get(eventProgram);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.jn(m, eventProgram, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.o, j2, lValueOf2.longValue(), false);
                }
                String productName = guideTourReservationV2.getProductName();
                if (productName != null) {
                    Table.nativeSetString(nativePtr, aVar.p, j2, productName, false);
                }
                Date useDate = guideTourReservationV2.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.q, j2, useDate.getTime(), false);
                }
                Date useDateTime = guideTourReservationV2.getUseDateTime();
                if (useDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.r, j2, useDateTime.getTime(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.s, j2, guideTourReservationV2.getSeqNum(), false);
                Integer adultNum = guideTourReservationV2.getAdultNum();
                if (adultNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.t, j2, adultNum.longValue(), false);
                }
                Integer childNum = guideTourReservationV2.getChildNum();
                if (childNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.u, j2, childNum.longValue(), false);
                }
                W<RealmString> childDetails = guideTourReservationV2.getChildDetails();
                if (childDetails != null) {
                    OsList osList2 = new OsList(tableN1.v(j2), aVar.v);
                    for (RealmString realmString2 : childDetails) {
                        Long lValueOf3 = map.get(realmString2);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString2, map));
                        }
                        osList2.k(lValueOf3.longValue());
                    }
                }
                Integer wheelChairNum = guideTourReservationV2.getWheelChairNum();
                if (wheelChairNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.w, j2, wheelChairNum.longValue(), false);
                }
                String analyticsName = guideTourReservationV2.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.x, j2, analyticsName, false);
                }
                String mapId = guideTourReservationV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.y, j2, mapId, false);
                }
                String latitude = guideTourReservationV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.z, j2, latitude, false);
                }
                String longitude = guideTourReservationV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.A, j2, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.B, j2, guideTourReservationV2.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.C, j2, guideTourReservationV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.D, j2, guideTourReservationV2.getSelectedIconRes(), false);
                String title = guideTourReservationV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.E, j2, title, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long wn(M m, GuideTourReservationV2 guideTourReservationV2, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        if ((guideTourReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(guideTourReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) guideTourReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(GuideTourReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GuideTourReservationV2.class);
        long j9 = aVar.e;
        String id = guideTourReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j9, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j9, id);
        }
        long j10 = jNativeFindFirstString;
        map.put(guideTourReservationV2, Long.valueOf(j10));
        Table.nativeSetBoolean(nativePtr, aVar.f, j10, guideTourReservationV2.getOwner(), false);
        String url = guideTourReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j10, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, j10, false);
        }
        OsList osList = new OsList(tableN1.v(j10), aVar.h);
        W<RealmString> displayDates = guideTourReservationV2.getDisplayDates();
        if (displayDates == null || displayDates.size() != osList.Y()) {
            j = nativePtr;
            osList.K();
            if (displayDates != null) {
                for (RealmString realmString : displayDates) {
                    Long lValueOf = map.get(realmString);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = displayDates.size();
            int i = 0;
            while (i < size) {
                RealmString realmString2 = displayDates.get(i);
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf2.longValue());
                i++;
                nativePtr = nativePtr;
            }
            j = nativePtr;
        }
        String receiptNo = guideTourReservationV2.getReceiptNo();
        if (receiptNo != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.i, j10, receiptNo, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.i, j10, false);
        }
        String reservationNo = guideTourReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(j2, aVar.j, j10, reservationNo, false);
        } else {
            Table.nativeSetNull(j2, aVar.j, j10, false);
        }
        Date receiptDatetime = guideTourReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.k, j10, receiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.k, j10, false);
        }
        Date changeReceiptDatetime = guideTourReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.l, j10, changeReceiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.l, j10, false);
        }
        String reservationName = guideTourReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(j2, aVar.m, j10, reservationName, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, j10, false);
        }
        Table.nativeSetBoolean(j2, aVar.n, j10, guideTourReservationV2.getAllInclusive(), false);
        EventProgram eventProgram = guideTourReservationV2.getEventProgram();
        if (eventProgram != null) {
            Long lValueOf3 = map.get(eventProgram);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.ln(m, eventProgram, map));
            }
            Table.nativeSetLink(j2, aVar.o, j10, lValueOf3.longValue(), false);
        } else {
            Table.nativeNullifyLink(j2, aVar.o, j10);
        }
        String productName = guideTourReservationV2.getProductName();
        if (productName != null) {
            Table.nativeSetString(j2, aVar.p, j10, productName, false);
        } else {
            Table.nativeSetNull(j2, aVar.p, j10, false);
        }
        Date useDate = guideTourReservationV2.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(j2, aVar.q, j10, useDate.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.q, j10, false);
        }
        Date useDateTime = guideTourReservationV2.getUseDateTime();
        if (useDateTime != null) {
            Table.nativeSetTimestamp(j2, aVar.r, j10, useDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.r, j10, false);
        }
        Table.nativeSetLong(j2, aVar.s, j10, guideTourReservationV2.getSeqNum(), false);
        Integer adultNum = guideTourReservationV2.getAdultNum();
        if (adultNum != null) {
            Table.nativeSetLong(j2, aVar.t, j10, adultNum.longValue(), false);
        } else {
            Table.nativeSetNull(j2, aVar.t, j10, false);
        }
        Integer childNum = guideTourReservationV2.getChildNum();
        if (childNum != null) {
            Table.nativeSetLong(j2, aVar.u, j10, childNum.longValue(), false);
        } else {
            Table.nativeSetNull(j2, aVar.u, j10, false);
        }
        OsList osList2 = new OsList(tableN1.v(j10), aVar.v);
        W<RealmString> childDetails = guideTourReservationV2.getChildDetails();
        if (childDetails == null || childDetails.size() != osList2.Y()) {
            j3 = j2;
            osList2.K();
            if (childDetails != null) {
                for (RealmString realmString3 : childDetails) {
                    Long lValueOf4 = map.get(realmString3);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString3, map));
                    }
                    osList2.k(lValueOf4.longValue());
                }
            }
        } else {
            int size2 = childDetails.size();
            int i2 = 0;
            while (i2 < size2) {
                RealmString realmString4 = childDetails.get(i2);
                Long lValueOf5 = map.get(realmString4);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString4, map));
                }
                osList2.V(i2, lValueOf5.longValue());
                i2++;
                childDetails = childDetails;
                j2 = j2;
            }
            j3 = j2;
        }
        Integer wheelChairNum = guideTourReservationV2.getWheelChairNum();
        if (wheelChairNum != null) {
            j4 = j3;
            Table.nativeSetLong(j4, aVar.w, j10, wheelChairNum.longValue(), false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.w, j10, false);
        }
        String analyticsName = guideTourReservationV2.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(j4, aVar.x, j10, analyticsName, false);
        } else {
            Table.nativeSetNull(j4, aVar.x, j10, false);
        }
        String mapId = guideTourReservationV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(j4, aVar.y, j10, mapId, false);
        } else {
            Table.nativeSetNull(j4, aVar.y, j10, false);
        }
        String latitude = guideTourReservationV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(j4, aVar.z, j10, latitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.z, j10, false);
        }
        String longitude = guideTourReservationV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(j4, aVar.A, j10, longitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.A, j10, false);
        }
        Table.nativeSetBoolean(j4, aVar.B, j10, guideTourReservationV2.getInsideMap(), false);
        Table.nativeSetLong(j4, aVar.C, j10, guideTourReservationV2.getIconRes(), false);
        Table.nativeSetLong(j4, aVar.D, j10, guideTourReservationV2.getSelectedIconRes(), false);
        String title = guideTourReservationV2.getTitle();
        if (title != null) {
            Table.nativeSetString(j4, aVar.E, j10, title, false);
            return j10;
        }
        Table.nativeSetNull(j4, aVar.E, j10, false);
        return j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void xn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        Table table;
        long j9;
        long j10;
        long j11;
        Table tableN1 = m.n1(GuideTourReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GuideTourReservationV2.class);
        long j12 = aVar.e;
        while (it.hasNext()) {
            GuideTourReservationV2 guideTourReservationV2 = (GuideTourReservationV2) it.next();
            if (!map.containsKey(guideTourReservationV2)) {
                if ((guideTourReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(guideTourReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) guideTourReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(guideTourReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = guideTourReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j12, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j12, id);
                }
                long j13 = jNativeFindFirstString;
                map.put(guideTourReservationV2, Long.valueOf(j13));
                Table.nativeSetBoolean(nativePtr, aVar.f, j13, guideTourReservationV2.getOwner(), false);
                String url = guideTourReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j13, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, j13, false);
                }
                OsList osList = new OsList(tableN1.v(j13), aVar.h);
                W<RealmString> displayDates = guideTourReservationV2.getDisplayDates();
                if (displayDates == null || displayDates.size() != osList.Y()) {
                    j = nativePtr;
                    j2 = j13;
                    osList.K();
                    if (displayDates != null) {
                        for (RealmString realmString : displayDates) {
                            Long lValueOf = map.get(realmString);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = displayDates.size();
                    int i = 0;
                    while (i < size) {
                        RealmString realmString2 = displayDates.get(i);
                        Long lValueOf2 = map.get(realmString2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        displayDates = displayDates;
                        nativePtr = nativePtr;
                        j13 = j13;
                    }
                    j = nativePtr;
                    j2 = j13;
                }
                String receiptNo = guideTourReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetString(j3, aVar.i, j4, receiptNo, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar.i, j4, false);
                }
                String reservationNo = guideTourReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(j3, aVar.j, j4, reservationNo, false);
                } else {
                    Table.nativeSetNull(j3, aVar.j, j4, false);
                }
                Date receiptDatetime = guideTourReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar.k, j4, receiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.k, j4, false);
                }
                Date changeReceiptDatetime = guideTourReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar.l, j4, changeReceiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.l, j4, false);
                }
                String reservationName = guideTourReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(j3, aVar.m, j4, reservationName, false);
                } else {
                    Table.nativeSetNull(j3, aVar.m, j4, false);
                }
                Table.nativeSetBoolean(j3, aVar.n, j4, guideTourReservationV2.getAllInclusive(), false);
                EventProgram eventProgram = guideTourReservationV2.getEventProgram();
                if (eventProgram != null) {
                    Long lValueOf3 = map.get(eventProgram);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.ln(m, eventProgram, map));
                    }
                    Table.nativeSetLink(j3, aVar.o, j4, lValueOf3.longValue(), false);
                } else {
                    Table.nativeNullifyLink(j3, aVar.o, j4);
                }
                String productName = guideTourReservationV2.getProductName();
                if (productName != null) {
                    Table.nativeSetString(j3, aVar.p, j4, productName, false);
                } else {
                    Table.nativeSetNull(j3, aVar.p, j4, false);
                }
                Date useDate = guideTourReservationV2.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(j3, aVar.q, j4, useDate.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.q, j4, false);
                }
                Date useDateTime = guideTourReservationV2.getUseDateTime();
                if (useDateTime != null) {
                    Table.nativeSetTimestamp(j3, aVar.r, j4, useDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.r, j4, false);
                }
                Table.nativeSetLong(j3, aVar.s, j4, guideTourReservationV2.getSeqNum(), false);
                Integer adultNum = guideTourReservationV2.getAdultNum();
                if (adultNum != null) {
                    Table.nativeSetLong(j3, aVar.t, j4, adultNum.longValue(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.t, j4, false);
                }
                Integer childNum = guideTourReservationV2.getChildNum();
                if (childNum != null) {
                    Table.nativeSetLong(j3, aVar.u, j4, childNum.longValue(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.u, j4, false);
                }
                OsList osList2 = new OsList(tableN1.v(j4), aVar.v);
                W<RealmString> childDetails = guideTourReservationV2.getChildDetails();
                if (childDetails == null || childDetails.size() != osList2.Y()) {
                    table = tableN1;
                    j9 = j3;
                    j10 = j4;
                    osList2.K();
                    if (childDetails != null) {
                        for (RealmString realmString3 : childDetails) {
                            Long lValueOf4 = map.get(realmString3);
                            if (lValueOf4 == null) {
                                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString3, map));
                            }
                            osList2.k(lValueOf4.longValue());
                        }
                    }
                } else {
                    int size2 = childDetails.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        RealmString realmString4 = childDetails.get(i2);
                        Long lValueOf5 = map.get(realmString4);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString4, map));
                        }
                        osList2.V(i2, lValueOf5.longValue());
                        i2++;
                        childDetails = childDetails;
                        tableN1 = tableN1;
                        j3 = j3;
                        j4 = j4;
                    }
                    table = tableN1;
                    j9 = j3;
                    j10 = j4;
                }
                Integer wheelChairNum = guideTourReservationV2.getWheelChairNum();
                if (wheelChairNum != null) {
                    nativePtr = j9;
                    j11 = j10;
                    Table.nativeSetLong(nativePtr, aVar.w, j11, wheelChairNum.longValue(), false);
                } else {
                    nativePtr = j9;
                    j11 = j10;
                    Table.nativeSetNull(nativePtr, aVar.w, j11, false);
                }
                String analyticsName = guideTourReservationV2.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.x, j11, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.x, j11, false);
                }
                String mapId = guideTourReservationV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.y, j11, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.y, j11, false);
                }
                String latitude = guideTourReservationV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.z, j11, latitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.z, j11, false);
                }
                String longitude = guideTourReservationV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.A, j11, longitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.A, j11, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.B, j11, guideTourReservationV2.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.C, j11, guideTourReservationV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.D, j11, guideTourReservationV2.getSelectedIconRes(), false);
                String title = guideTourReservationV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.E, j11, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.E, j11, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy yn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(GuideTourReservationV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_guidetourreservationv2realmproxy;
    }

    static GuideTourReservationV2 zn(M m, a aVar, GuideTourReservationV2 guideTourReservationV2, GuideTourReservationV2 guideTourReservationV3, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        Map<Z, io.realm.internal.o> map2 = map;
        Set<EnumC1610u> set2 = set;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(GuideTourReservationV2.class), set2);
        osObjectBuilder.n1(aVar.e, guideTourReservationV3.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(guideTourReservationV3.getOwner()));
        osObjectBuilder.n1(aVar.g, guideTourReservationV3.getUrl());
        W<RealmString> displayDates = guideTourReservationV3.getDisplayDates();
        int i = 0;
        if (displayDates != null) {
            W w = new W();
            int i2 = 0;
            while (i2 < displayDates.size()) {
                RealmString realmString = displayDates.get(i2);
                RealmString realmString2 = (RealmString) map2.get(realmString);
                if (realmString2 != null) {
                    w.add(realmString2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, true, map2, set2));
                }
                i2++;
                set2 = set;
            }
            osObjectBuilder.m1(aVar.h, w);
        } else {
            osObjectBuilder.m1(aVar.h, new W());
        }
        osObjectBuilder.n1(aVar.i, guideTourReservationV3.getReceiptNo());
        osObjectBuilder.n1(aVar.j, guideTourReservationV3.getReservationNo());
        osObjectBuilder.d1(aVar.k, guideTourReservationV3.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, guideTourReservationV3.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, guideTourReservationV3.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(guideTourReservationV3.getAllInclusive()));
        EventProgram eventProgram = guideTourReservationV3.getEventProgram();
        if (eventProgram == null) {
            osObjectBuilder.k1(aVar.o);
        } else {
            EventProgram eventProgram2 = (EventProgram) map2.get(eventProgram);
            if (eventProgram2 != null) {
                osObjectBuilder.l1(aVar.o, eventProgram2);
            } else {
                osObjectBuilder.l1(aVar.o, jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.a) m.Y().h(EventProgram.class), eventProgram, true, map2, set));
            }
        }
        osObjectBuilder.n1(aVar.p, guideTourReservationV3.getProductName());
        osObjectBuilder.d1(aVar.q, guideTourReservationV3.getUseDate());
        osObjectBuilder.d1(aVar.r, guideTourReservationV3.getUseDateTime());
        osObjectBuilder.h1(aVar.s, Integer.valueOf(guideTourReservationV3.getSeqNum()));
        osObjectBuilder.h1(aVar.t, guideTourReservationV3.getAdultNum());
        osObjectBuilder.h1(aVar.u, guideTourReservationV3.getChildNum());
        W<RealmString> childDetails = guideTourReservationV3.getChildDetails();
        if (childDetails != null) {
            W w2 = new W();
            while (i < childDetails.size()) {
                RealmString realmString3 = childDetails.get(i);
                RealmString realmString4 = (RealmString) map2.get(realmString3);
                if (realmString4 != null) {
                    w2.add(realmString4);
                } else {
                    w2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString3, true, map2, set));
                }
                i++;
                map2 = map;
            }
            osObjectBuilder.m1(aVar.v, w2);
        } else {
            osObjectBuilder.m1(aVar.v, new W());
        }
        osObjectBuilder.h1(aVar.w, guideTourReservationV3.getWheelChairNum());
        osObjectBuilder.n1(aVar.x, guideTourReservationV3.getAnalyticsName());
        osObjectBuilder.n1(aVar.y, guideTourReservationV3.getMapId());
        osObjectBuilder.n1(aVar.z, guideTourReservationV3.getLatitude());
        osObjectBuilder.n1(aVar.A, guideTourReservationV3.getLongitude());
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(guideTourReservationV3.getInsideMap()));
        osObjectBuilder.h1(aVar.C, Integer.valueOf(guideTourReservationV3.getIconRes()));
        osObjectBuilder.h1(aVar.D, Integer.valueOf(guideTourReservationV3.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.E, guideTourReservationV3.getTitle());
        osObjectBuilder.p1();
        return guideTourReservationV2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.C.e().i();
        return this.C.f().O(this.B.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void B0(Date date) {
        if (!this.C.g()) {
            this.C.e().i();
            if (date == null) {
                this.C.f().n(this.B.l);
                return;
            } else {
                this.C.f().t(this.B.l, date);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (date == null) {
                qVarF.b().N(this.B.l, qVarF.T(), true);
            } else {
                qVarF.b().J(this.B.l, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.C.e().i();
        return this.C.f().O(this.B.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void C1(Integer num) {
        if (!this.C.g()) {
            this.C.e().i();
            if (num == null) {
                this.C.f().n(this.B.t);
                return;
            } else {
                this.C.f().j(this.B.t, num.intValue());
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (num == null) {
                qVarF.b().N(this.B.t, qVarF.T(), true);
            } else {
                qVarF.b().M(this.B.t, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.C.e().i();
        return (int) this.C.f().E(this.B.D);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void E0(boolean z) {
        if (!this.C.g()) {
            this.C.e().i();
            this.C.f().x(this.B.n, z);
        } else if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            qVarF.b().I(this.B.n, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void F0(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                this.C.f().n(this.B.m);
                return;
            } else {
                this.C.f().a(this.B.m, str);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                qVarF.b().N(this.B.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.B.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: F1 */
    public Integer getChildNum() {
        this.C.e().i();
        if (this.C.f().k(this.B.u)) {
            return null;
        }
        return Integer.valueOf((int) this.C.f().E(this.B.u));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: G0 */
    public Date getChangeReceiptDatetime() {
        this.C.e().i();
        if (this.C.f().k(this.B.l)) {
            return null;
        }
        return this.C.f().H(this.B.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: H1 */
    public Integer getAdultNum() {
        this.C.e().i();
        if (this.C.f().k(this.B.t)) {
            return null;
        }
        return Integer.valueOf((int) this.C.f().E(this.B.t));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: H6 */
    public EventProgram getEventProgram() {
        this.C.e().i();
        if (this.C.f().N(this.B.o)) {
            return null;
        }
        return (EventProgram) this.C.e().Q(EventProgram.class, this.C.f().q(this.B.o), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void I(boolean z) {
        if (!this.C.g()) {
            this.C.e().i();
            this.C.f().x(this.B.f, z);
        } else if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            qVarF.b().I(this.B.f, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void I2(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                this.C.f().n(this.B.p);
                return;
            } else {
                this.C.f().a(this.B.p, str);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                qVarF.b().N(this.B.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.B.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.C != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.B = (a) dVar.c();
        J<GuideTourReservationV2> j = new J<>(this);
        this.C = j;
        j.m(dVar.e());
        this.C.n(dVar.f());
        this.C.j(dVar.b());
        this.C.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: L */
    public boolean getOwner() {
        this.C.e().i();
        return this.C.f().D(this.B.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void N(String str) {
        if (this.C.g()) {
            return;
        }
        this.C.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: P0 */
    public String getReservationName() {
        this.C.e().i();
        return this.C.f().O(this.B.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void Q0(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            this.C.f().a(this.B.j, str);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            qVarF.b().O(this.B.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void R2(Integer num) {
        if (!this.C.g()) {
            this.C.e().i();
            if (num == null) {
                this.C.f().n(this.B.w);
                return;
            } else {
                this.C.f().j(this.B.w, num.intValue());
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (num == null) {
                qVarF.b().N(this.B.w, qVarF.T(), true);
            } else {
                qVarF.b().M(this.B.w, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: S2 */
    public String getProductName() {
        this.C.e().i();
        return this.C.f().O(this.B.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: a */
    public String getId() {
        this.C.e().i();
        return this.C.f().O(this.B.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void a0(Date date) {
        if (!this.C.g()) {
            this.C.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            this.C.f().t(this.B.q, date);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            qVarF.b().J(this.B.q, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: b1 */
    public W<RealmString> getChildDetails() {
        this.C.e().i();
        W<RealmString> w = this.E;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.C.f().G(this.B.v), this.C.e());
        this.E = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: d0 */
    public W<RealmString> getDisplayDates() {
        this.C.e().i();
        W<RealmString> w = this.D;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.C.f().G(this.B.h), this.C.e());
        this.D = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: d1 */
    public int getSeqNum() {
        this.C.e().i();
        return (int) this.C.f().E(this.B.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void g1(Date date) {
        if (!this.C.g()) {
            this.C.e().i();
            if (date == null) {
                this.C.f().n(this.B.r);
                return;
            } else {
                this.C.f().t(this.B.r, date);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (date == null) {
                qVarF.b().N(this.B.r, qVarF.T(), true);
            } else {
                qVarF.b().J(this.B.r, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void h0(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            this.C.f().a(this.B.i, str);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            qVarF.b().O(this.B.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void i(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.C.f().a(this.B.E, str);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.B.E, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: i0 */
    public Date getUseDate() {
        this.C.e().i();
        return this.C.f().H(this.B.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: i1 */
    public Date getUseDateTime() {
        this.C.e().i();
        if (this.C.f().k(this.B.r)) {
            return null;
        }
        return this.C.f().H(this.B.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.C.e().i();
        return this.C.f().O(this.B.E);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void k0(W<RealmString> w) {
        int i = 0;
        if (this.C.g()) {
            if (!this.C.c() || this.C.d().contains("displayDates")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.C.e();
                W<RealmString> w2 = new W<>();
                for (RealmString realmString : w) {
                    if (realmString == null || AbstractC1490c0.Wm(realmString)) {
                        w2.add(realmString);
                    } else {
                        w2.add((RealmString) m.Z0(realmString, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.C.e().i();
        OsList osListG = this.C.f().G(this.B.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.C.b(z);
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
            Z z2 = (RealmString) w.get(i);
            this.C.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void k6(EventProgram eventProgram) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.C.e();
        if (!this.C.g()) {
            this.C.e().i();
            if (eventProgram == 0) {
                this.C.f().J(this.B.o);
                return;
            } else {
                this.C.b(eventProgram);
                this.C.f().i(this.B.o, ((io.realm.internal.o) eventProgram).wd().f().T());
                return;
            }
        }
        if (this.C.c()) {
            if (this.C.d().contains("eventProgram")) {
                abstractC1490c0 = eventProgram;
                return;
            }
            if (eventProgram != 0) {
                boolean zWm = AbstractC1490c0.Wm(eventProgram);
                abstractC1490c0 = eventProgram;
                if (!zWm) {
                    abstractC1490c0 = (EventProgram) m.b1(eventProgram, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.C.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.B.o);
            } else {
                this.C.b(abstractC1490c0);
                qVarF.b().L(this.B.o, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: l0 */
    public String getReceiptNo() {
        this.C.e().i();
        return this.C.f().O(this.B.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.C.e().i();
        return this.C.f().O(this.B.z);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.C.e().i();
        return this.C.f().O(this.B.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void o(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                this.C.f().n(this.B.A);
                return;
            } else {
                this.C.f().a(this.B.A, str);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                qVarF.b().N(this.B.A, qVarF.T(), true);
            } else {
                qVarF.b().O(this.B.A, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void o1(W<RealmString> w) {
        int i = 0;
        if (this.C.g()) {
            if (!this.C.c() || this.C.d().contains("childDetails")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.C.e();
                W<RealmString> w2 = new W<>();
                for (RealmString realmString : w) {
                    if (realmString == null || AbstractC1490c0.Wm(realmString)) {
                        w2.add(realmString);
                    } else {
                        w2.add((RealmString) m.Z0(realmString, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.C.e().i();
        OsList osListG = this.C.f().G(this.B.v);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.C.b(z);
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
            Z z2 = (RealmString) w.get(i);
            this.C.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void p(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                this.C.f().n(this.B.z);
                return;
            } else {
                this.C.f().a(this.B.z, str);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                qVarF.b().N(this.B.z, qVarF.T(), true);
            } else {
                qVarF.b().O(this.B.z, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void q(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.C.f().a(this.B.x, str);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.B.x, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void q1(int i) {
        if (!this.C.g()) {
            this.C.e().i();
            this.C.f().j(this.B.s, i);
        } else if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            qVarF.b().M(this.B.s, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.C.e().i();
        return this.C.f().O(this.B.x);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.C.e().i();
        return this.C.f().D(this.B.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: s0 */
    public boolean getAllInclusive() {
        this.C.e().i();
        return this.C.f().D(this.B.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void t(boolean z) {
        if (!this.C.g()) {
            this.C.e().i();
            this.C.f().x(this.B.B, z);
        } else if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            qVarF.b().I(this.B.B, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: t0 */
    public String getReservationNo() {
        this.C.e().i();
        return this.C.f().O(this.B.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void u(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                this.C.f().n(this.B.g);
                return;
            } else {
                this.C.f().a(this.B.g, str);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                qVarF.b().N(this.B.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.B.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.C.e().i();
        return (int) this.C.f().E(this.B.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: v0 */
    public Date getReceiptDatetime() {
        this.C.e().i();
        return this.C.f().H(this.B.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void w0(Date date) {
        if (!this.C.g()) {
            this.C.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            this.C.f().t(this.B.k, date);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            qVarF.b().J(this.B.k, qVarF.T(), date, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.C;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void x(int i) {
        if (!this.C.g()) {
            this.C.e().i();
            this.C.f().j(this.B.D, i);
        } else if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            qVarF.b().M(this.B.D, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void y(int i) {
        if (!this.C.g()) {
            this.C.e().i();
            this.C.f().j(this.B.C, i);
        } else if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            qVarF.b().M(this.B.C, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    /* JADX INFO: renamed from: y2 */
    public Integer getWheelChairNum() {
        this.C.e().i();
        if (this.C.f().k(this.B.w)) {
            return null;
        }
        return Integer.valueOf((int) this.C.f().E(this.B.w));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void z(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.C.f().a(this.B.y, str);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.B.y, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2, io.realm.InterfaceC1613u2
    public void z1(Integer num) {
        if (!this.C.g()) {
            this.C.e().i();
            if (num == null) {
                this.C.f().n(this.B.u);
                return;
            } else {
                this.C.f().j(this.B.u, num.intValue());
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (num == null) {
                qVarF.b().N(this.B.u, qVarF.T(), true);
            } else {
                qVarF.b().M(this.B.u, qVarF.T(), num.intValue(), true);
            }
        }
    }
}
