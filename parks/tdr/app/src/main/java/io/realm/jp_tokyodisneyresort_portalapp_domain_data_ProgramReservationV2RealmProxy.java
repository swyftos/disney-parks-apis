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
import jp.tokyodisneyresort.portalapp.domain.data.ChildDetail;
import jp.tokyodisneyresort.portalapp.domain.data.EventProgram;
import jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy extends ProgramReservationV2 implements io.realm.internal.o, InterfaceC1619v3 {
    private static final OsObjectSchemaInfo C = qn();
    private W<RealmString> A;
    private W<ChildDetail> B;
    private a y;
    private J<ProgramReservationV2> z;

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
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ProgramReservationV2");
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
            this.p = a("programName", "programName", osObjectSchemaInfoB);
            this.q = a("useDate", "useDate", osObjectSchemaInfoB);
            this.r = a("useDateTime", "useDateTime", osObjectSchemaInfoB);
            this.s = a("seqNum", "seqNum", osObjectSchemaInfoB);
            this.t = a("childDetails", "childDetails", osObjectSchemaInfoB);
            this.u = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.v = a("mapId", "mapId", osObjectSchemaInfoB);
            this.w = a("latitude", "latitude", osObjectSchemaInfoB);
            this.x = a("longitude", "longitude", osObjectSchemaInfoB);
            this.y = a("insideMap", "insideMap", osObjectSchemaInfoB);
            this.z = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.A = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.B = a("title", "title", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy() {
        this.z.k();
    }

    public static ProgramReservationV2 mn(M m, a aVar, ProgramReservationV2 programReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(programReservationV2);
        if (oVar != null) {
            return (ProgramReservationV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ProgramReservationV2.class), set);
        osObjectBuilder.n1(aVar.e, programReservationV2.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(programReservationV2.getOwner()));
        osObjectBuilder.n1(aVar.g, programReservationV2.getUrl());
        osObjectBuilder.n1(aVar.i, programReservationV2.getReceiptNo());
        osObjectBuilder.n1(aVar.j, programReservationV2.getReservationNo());
        osObjectBuilder.d1(aVar.k, programReservationV2.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, programReservationV2.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, programReservationV2.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(programReservationV2.getAllInclusive()));
        osObjectBuilder.n1(aVar.p, programReservationV2.getProgramName());
        osObjectBuilder.d1(aVar.q, programReservationV2.getUseDate());
        osObjectBuilder.d1(aVar.r, programReservationV2.getUseDateTime());
        osObjectBuilder.h1(aVar.s, Integer.valueOf(programReservationV2.getSeqNum()));
        osObjectBuilder.n1(aVar.u, programReservationV2.getAnalyticsName());
        osObjectBuilder.n1(aVar.v, programReservationV2.getMapId());
        osObjectBuilder.n1(aVar.w, programReservationV2.getLatitude());
        osObjectBuilder.n1(aVar.x, programReservationV2.getLongitude());
        osObjectBuilder.b1(aVar.y, Boolean.valueOf(programReservationV2.getInsideMap()));
        osObjectBuilder.h1(aVar.z, Integer.valueOf(programReservationV2.getIconRes()));
        osObjectBuilder.h1(aVar.A, Integer.valueOf(programReservationV2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.B, programReservationV2.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxyWn = wn(m, osObjectBuilder.o1());
        map.put(programReservationV2, jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxyWn);
        W<RealmString> displayDates = programReservationV2.getDisplayDates();
        if (displayDates != null) {
            W<RealmString> displayDates2 = jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxyWn.getDisplayDates();
            displayDates2.clear();
            for (int i = 0; i < displayDates.size(); i++) {
                RealmString realmString = displayDates.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    displayDates2.add(realmString2);
                } else {
                    displayDates2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z, map, set));
                }
            }
        }
        EventProgram eventProgram = programReservationV2.getEventProgram();
        if (eventProgram == null) {
            jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxyWn.k6(null);
        } else {
            EventProgram eventProgram2 = (EventProgram) map.get(eventProgram);
            if (eventProgram2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxyWn.k6(eventProgram2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxyWn.k6(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.a) m.Y().h(EventProgram.class), eventProgram, z, map, set));
            }
        }
        W<ChildDetail> childDetails = programReservationV2.getChildDetails();
        if (childDetails != null) {
            W<ChildDetail> childDetails2 = jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxyWn.getChildDetails();
            childDetails2.clear();
            for (int i2 = 0; i2 < childDetails.size(); i2++) {
                ChildDetail childDetail = childDetails.get(i2);
                ChildDetail childDetail2 = (ChildDetail) map.get(childDetail);
                if (childDetail2 != null) {
                    childDetails2.add(childDetail2);
                } else {
                    childDetails2.add(jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.a) m.Y().h(ChildDetail.class), childDetail, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxyWn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ProgramReservationV2 nn(M m, a aVar, ProgramReservationV2 programReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((programReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(programReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) programReservationV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return programReservationV2;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(programReservationV2);
        if (oVar2 != null) {
            return (ProgramReservationV2) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(ProgramReservationV2.class);
            long jI = tableN1.i(aVar.e, programReservationV2.getId());
            if (jI == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jI), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy();
                    map.put(programReservationV2, jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxy);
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
        return z2 ? xn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxy, programReservationV2, map, set) : mn(m, aVar, programReservationV2, z, map, set);
    }

    public static a on(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ProgramReservationV2 pn(ProgramReservationV2 programReservationV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ProgramReservationV2 programReservationV3;
        if (i > i2 || programReservationV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(programReservationV2);
        if (aVar == null) {
            programReservationV3 = new ProgramReservationV2();
            map.put(programReservationV2, new io.realm.internal.o.a<>(i, programReservationV3));
        } else {
            if (i >= aVar.a) {
                return (ProgramReservationV2) aVar.b;
            }
            ProgramReservationV2 programReservationV4 = (ProgramReservationV2) aVar.b;
            aVar.a = i;
            programReservationV3 = programReservationV4;
        }
        programReservationV3.N(programReservationV2.getId());
        programReservationV3.I(programReservationV2.getOwner());
        programReservationV3.u(programReservationV2.getUrl());
        if (i == i2) {
            programReservationV3.k0(null);
        } else {
            W<RealmString> displayDates = programReservationV2.getDisplayDates();
            W<RealmString> w = new W<>();
            programReservationV3.k0(w);
            int i3 = i + 1;
            int size = displayDates.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(displayDates.get(i4), i3, i2, map));
            }
        }
        programReservationV3.h0(programReservationV2.getReceiptNo());
        programReservationV3.Q0(programReservationV2.getReservationNo());
        programReservationV3.w0(programReservationV2.getReceiptDatetime());
        programReservationV3.B0(programReservationV2.getChangeReceiptDatetime());
        programReservationV3.F0(programReservationV2.getReservationName());
        programReservationV3.E0(programReservationV2.getAllInclusive());
        int i9 = i + 1;
        programReservationV3.k6(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.gn(programReservationV2.getEventProgram(), i9, i2, map));
        programReservationV3.Om(programReservationV2.getProgramName());
        programReservationV3.a0(programReservationV2.getUseDate());
        programReservationV3.g1(programReservationV2.getUseDateTime());
        programReservationV3.q1(programReservationV2.getSeqNum());
        if (i == i2) {
            programReservationV3.o1(null);
        } else {
            W<ChildDetail> childDetails = programReservationV2.getChildDetails();
            W<ChildDetail> w2 = new W<>();
            programReservationV3.o1(w2);
            int size2 = childDetails.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.en(childDetails.get(i10), i9, i2, map));
            }
        }
        programReservationV3.q(programReservationV2.getAnalyticsName());
        programReservationV3.z(programReservationV2.getMapId());
        programReservationV3.p(programReservationV2.getLatitude());
        programReservationV3.o(programReservationV2.getLongitude());
        programReservationV3.t(programReservationV2.getInsideMap());
        programReservationV3.y(programReservationV2.getIconRes());
        programReservationV3.x(programReservationV2.getSelectedIconRes());
        programReservationV3.i(programReservationV2.getTitle());
        return programReservationV3;
    }

    private static OsObjectSchemaInfo qn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ProgramReservationV2", false, 24, 0);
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
        bVar.b("", "programName", realmFieldType, false, false, false);
        bVar.b("", "useDate", realmFieldType4, false, false, true);
        bVar.b("", "useDateTime", realmFieldType4, false, false, false);
        RealmFieldType realmFieldType5 = RealmFieldType.INTEGER;
        bVar.b("", "seqNum", realmFieldType5, false, false, true);
        bVar.a("", "childDetails", realmFieldType3, "ChildDetail");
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

    public static OsObjectSchemaInfo rn() {
        return C;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long sn(M m, ProgramReservationV2 programReservationV2, Map<Z, Long> map) {
        if ((programReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(programReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) programReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ProgramReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ProgramReservationV2.class);
        long j = aVar.e;
        String id = programReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
        } else {
            Table.Q(id);
        }
        long j2 = jNativeFindFirstString;
        map.put(programReservationV2, Long.valueOf(j2));
        Table.nativeSetBoolean(nativePtr, aVar.f, j2, programReservationV2.getOwner(), false);
        String url = programReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
        }
        W<RealmString> displayDates = programReservationV2.getDisplayDates();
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
        String receiptNo = programReservationV2.getReceiptNo();
        if (receiptNo != null) {
            Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
        }
        String reservationNo = programReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
        }
        Date receiptDatetime = programReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
        }
        Date changeReceiptDatetime = programReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
        }
        String reservationName = programReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.n, j2, programReservationV2.getAllInclusive(), false);
        EventProgram eventProgram = programReservationV2.getEventProgram();
        if (eventProgram != null) {
            Long lValueOf2 = map.get(eventProgram);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.jn(m, eventProgram, map));
            }
            Table.nativeSetLink(nativePtr, aVar.o, j2, lValueOf2.longValue(), false);
        }
        String programName = programReservationV2.getProgramName();
        if (programName != null) {
            Table.nativeSetString(nativePtr, aVar.p, j2, programName, false);
        }
        Date useDate = programReservationV2.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.q, j2, useDate.getTime(), false);
        }
        Date useDateTime = programReservationV2.getUseDateTime();
        if (useDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.r, j2, useDateTime.getTime(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.s, j2, programReservationV2.getSeqNum(), false);
        W<ChildDetail> childDetails = programReservationV2.getChildDetails();
        if (childDetails != null) {
            OsList osList2 = new OsList(tableN1.v(j2), aVar.t);
            for (ChildDetail childDetail : childDetails) {
                Long lValueOf3 = map.get(childDetail);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.hn(m, childDetail, map));
                }
                osList2.k(lValueOf3.longValue());
            }
        }
        String analyticsName = programReservationV2.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.u, j2, analyticsName, false);
        }
        String mapId = programReservationV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.v, j2, mapId, false);
        }
        String latitude = programReservationV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.w, j2, latitude, false);
        }
        String longitude = programReservationV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.x, j2, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.y, j2, programReservationV2.getInsideMap(), false);
        Table.nativeSetLong(nativePtr, aVar.z, j2, programReservationV2.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.A, j2, programReservationV2.getSelectedIconRes(), false);
        String title = programReservationV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.B, j2, title, false);
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void tn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ProgramReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ProgramReservationV2.class);
        long j = aVar.e;
        while (it.hasNext()) {
            ProgramReservationV2 programReservationV2 = (ProgramReservationV2) it.next();
            if (!map.containsKey(programReservationV2)) {
                if ((programReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(programReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) programReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(programReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = programReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
                } else {
                    Table.Q(id);
                }
                long j2 = jNativeFindFirstString;
                map.put(programReservationV2, Long.valueOf(j2));
                Table.nativeSetBoolean(nativePtr, aVar.f, j2, programReservationV2.getOwner(), false);
                String url = programReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
                }
                W<RealmString> displayDates = programReservationV2.getDisplayDates();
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
                String receiptNo = programReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
                }
                String reservationNo = programReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
                }
                Date receiptDatetime = programReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
                }
                Date changeReceiptDatetime = programReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
                }
                String reservationName = programReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.n, j2, programReservationV2.getAllInclusive(), false);
                EventProgram eventProgram = programReservationV2.getEventProgram();
                if (eventProgram != null) {
                    Long lValueOf2 = map.get(eventProgram);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.jn(m, eventProgram, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.o, j2, lValueOf2.longValue(), false);
                }
                String programName = programReservationV2.getProgramName();
                if (programName != null) {
                    Table.nativeSetString(nativePtr, aVar.p, j2, programName, false);
                }
                Date useDate = programReservationV2.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.q, j2, useDate.getTime(), false);
                }
                Date useDateTime = programReservationV2.getUseDateTime();
                if (useDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.r, j2, useDateTime.getTime(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.s, j2, programReservationV2.getSeqNum(), false);
                W<ChildDetail> childDetails = programReservationV2.getChildDetails();
                if (childDetails != null) {
                    OsList osList2 = new OsList(tableN1.v(j2), aVar.t);
                    for (ChildDetail childDetail : childDetails) {
                        Long lValueOf3 = map.get(childDetail);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.hn(m, childDetail, map));
                        }
                        osList2.k(lValueOf3.longValue());
                    }
                }
                String analyticsName = programReservationV2.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.u, j2, analyticsName, false);
                }
                String mapId = programReservationV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.v, j2, mapId, false);
                }
                String latitude = programReservationV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.w, j2, latitude, false);
                }
                String longitude = programReservationV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.x, j2, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.y, j2, programReservationV2.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.z, j2, programReservationV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.A, j2, programReservationV2.getSelectedIconRes(), false);
                String title = programReservationV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.B, j2, title, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long un(M m, ProgramReservationV2 programReservationV2, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        if ((programReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(programReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) programReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ProgramReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ProgramReservationV2.class);
        long j9 = aVar.e;
        String id = programReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j9, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j9, id);
        }
        long j10 = jNativeFindFirstString;
        map.put(programReservationV2, Long.valueOf(j10));
        Table.nativeSetBoolean(nativePtr, aVar.f, j10, programReservationV2.getOwner(), false);
        String url = programReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j10, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, j10, false);
        }
        OsList osList = new OsList(tableN1.v(j10), aVar.h);
        W<RealmString> displayDates = programReservationV2.getDisplayDates();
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
        String receiptNo = programReservationV2.getReceiptNo();
        if (receiptNo != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.i, j10, receiptNo, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.i, j10, false);
        }
        String reservationNo = programReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(j2, aVar.j, j10, reservationNo, false);
        } else {
            Table.nativeSetNull(j2, aVar.j, j10, false);
        }
        Date receiptDatetime = programReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.k, j10, receiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.k, j10, false);
        }
        Date changeReceiptDatetime = programReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.l, j10, changeReceiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.l, j10, false);
        }
        String reservationName = programReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(j2, aVar.m, j10, reservationName, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, j10, false);
        }
        Table.nativeSetBoolean(j2, aVar.n, j10, programReservationV2.getAllInclusive(), false);
        EventProgram eventProgram = programReservationV2.getEventProgram();
        if (eventProgram != null) {
            Long lValueOf3 = map.get(eventProgram);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.ln(m, eventProgram, map));
            }
            Table.nativeSetLink(j2, aVar.o, j10, lValueOf3.longValue(), false);
        } else {
            Table.nativeNullifyLink(j2, aVar.o, j10);
        }
        String programName = programReservationV2.getProgramName();
        if (programName != null) {
            Table.nativeSetString(j2, aVar.p, j10, programName, false);
        } else {
            Table.nativeSetNull(j2, aVar.p, j10, false);
        }
        Date useDate = programReservationV2.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(j2, aVar.q, j10, useDate.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.q, j10, false);
        }
        Date useDateTime = programReservationV2.getUseDateTime();
        if (useDateTime != null) {
            Table.nativeSetTimestamp(j2, aVar.r, j10, useDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.r, j10, false);
        }
        Table.nativeSetLong(j2, aVar.s, j10, programReservationV2.getSeqNum(), false);
        OsList osList2 = new OsList(tableN1.v(j10), aVar.t);
        W<ChildDetail> childDetails = programReservationV2.getChildDetails();
        if (childDetails == null || childDetails.size() != osList2.Y()) {
            j3 = j2;
            osList2.K();
            if (childDetails != null) {
                for (ChildDetail childDetail : childDetails) {
                    Long lValueOf4 = map.get(childDetail);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.jn(m, childDetail, map));
                    }
                    osList2.k(lValueOf4.longValue());
                }
            }
        } else {
            int size2 = childDetails.size();
            int i2 = 0;
            while (i2 < size2) {
                ChildDetail childDetail2 = childDetails.get(i2);
                Long lValueOf5 = map.get(childDetail2);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.jn(m, childDetail2, map));
                }
                osList2.V(i2, lValueOf5.longValue());
                i2++;
                childDetails = childDetails;
                j2 = j2;
            }
            j3 = j2;
        }
        String analyticsName = programReservationV2.getAnalyticsName();
        if (analyticsName != null) {
            j4 = j3;
            Table.nativeSetString(j4, aVar.u, j10, analyticsName, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.u, j10, false);
        }
        String mapId = programReservationV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(j4, aVar.v, j10, mapId, false);
        } else {
            Table.nativeSetNull(j4, aVar.v, j10, false);
        }
        String latitude = programReservationV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(j4, aVar.w, j10, latitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.w, j10, false);
        }
        String longitude = programReservationV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(j4, aVar.x, j10, longitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.x, j10, false);
        }
        Table.nativeSetBoolean(j4, aVar.y, j10, programReservationV2.getInsideMap(), false);
        Table.nativeSetLong(j4, aVar.z, j10, programReservationV2.getIconRes(), false);
        Table.nativeSetLong(j4, aVar.A, j10, programReservationV2.getSelectedIconRes(), false);
        String title = programReservationV2.getTitle();
        if (title != null) {
            Table.nativeSetString(j4, aVar.B, j10, title, false);
            return j10;
        }
        Table.nativeSetNull(j4, aVar.B, j10, false);
        return j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void vn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        Table table;
        long j9;
        long j10;
        long j11;
        Table tableN1 = m.n1(ProgramReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ProgramReservationV2.class);
        long j12 = aVar.e;
        while (it.hasNext()) {
            ProgramReservationV2 programReservationV2 = (ProgramReservationV2) it.next();
            if (!map.containsKey(programReservationV2)) {
                if ((programReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(programReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) programReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(programReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = programReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j12, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j12, id);
                }
                long j13 = jNativeFindFirstString;
                map.put(programReservationV2, Long.valueOf(j13));
                Table.nativeSetBoolean(nativePtr, aVar.f, j13, programReservationV2.getOwner(), false);
                String url = programReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j13, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, j13, false);
                }
                OsList osList = new OsList(tableN1.v(j13), aVar.h);
                W<RealmString> displayDates = programReservationV2.getDisplayDates();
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
                String receiptNo = programReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetString(j3, aVar.i, j4, receiptNo, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar.i, j4, false);
                }
                String reservationNo = programReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(j3, aVar.j, j4, reservationNo, false);
                } else {
                    Table.nativeSetNull(j3, aVar.j, j4, false);
                }
                Date receiptDatetime = programReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar.k, j4, receiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.k, j4, false);
                }
                Date changeReceiptDatetime = programReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar.l, j4, changeReceiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.l, j4, false);
                }
                String reservationName = programReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(j3, aVar.m, j4, reservationName, false);
                } else {
                    Table.nativeSetNull(j3, aVar.m, j4, false);
                }
                Table.nativeSetBoolean(j3, aVar.n, j4, programReservationV2.getAllInclusive(), false);
                EventProgram eventProgram = programReservationV2.getEventProgram();
                if (eventProgram != null) {
                    Long lValueOf3 = map.get(eventProgram);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.ln(m, eventProgram, map));
                    }
                    Table.nativeSetLink(j3, aVar.o, j4, lValueOf3.longValue(), false);
                } else {
                    Table.nativeNullifyLink(j3, aVar.o, j4);
                }
                String programName = programReservationV2.getProgramName();
                if (programName != null) {
                    Table.nativeSetString(j3, aVar.p, j4, programName, false);
                } else {
                    Table.nativeSetNull(j3, aVar.p, j4, false);
                }
                Date useDate = programReservationV2.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(j3, aVar.q, j4, useDate.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.q, j4, false);
                }
                Date useDateTime = programReservationV2.getUseDateTime();
                if (useDateTime != null) {
                    Table.nativeSetTimestamp(j3, aVar.r, j4, useDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.r, j4, false);
                }
                Table.nativeSetLong(j3, aVar.s, j4, programReservationV2.getSeqNum(), false);
                OsList osList2 = new OsList(tableN1.v(j4), aVar.t);
                W<ChildDetail> childDetails = programReservationV2.getChildDetails();
                if (childDetails == null || childDetails.size() != osList2.Y()) {
                    table = tableN1;
                    j9 = j3;
                    j10 = j4;
                    osList2.K();
                    if (childDetails != null) {
                        for (ChildDetail childDetail : childDetails) {
                            Long lValueOf4 = map.get(childDetail);
                            if (lValueOf4 == null) {
                                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.jn(m, childDetail, map));
                            }
                            osList2.k(lValueOf4.longValue());
                        }
                    }
                } else {
                    int size2 = childDetails.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        ChildDetail childDetail2 = childDetails.get(i2);
                        Long lValueOf5 = map.get(childDetail2);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.jn(m, childDetail2, map));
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
                String analyticsName = programReservationV2.getAnalyticsName();
                if (analyticsName != null) {
                    nativePtr = j9;
                    j11 = j10;
                    Table.nativeSetString(nativePtr, aVar.u, j11, analyticsName, false);
                } else {
                    nativePtr = j9;
                    j11 = j10;
                    Table.nativeSetNull(nativePtr, aVar.u, j11, false);
                }
                String mapId = programReservationV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.v, j11, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.v, j11, false);
                }
                String latitude = programReservationV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.w, j11, latitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.w, j11, false);
                }
                String longitude = programReservationV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.x, j11, longitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.x, j11, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.y, j11, programReservationV2.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.z, j11, programReservationV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.A, j11, programReservationV2.getSelectedIconRes(), false);
                String title = programReservationV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.B, j11, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.B, j11, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy wn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ProgramReservationV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_programreservationv2realmproxy;
    }

    static ProgramReservationV2 xn(M m, a aVar, ProgramReservationV2 programReservationV2, ProgramReservationV2 programReservationV3, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        Set<EnumC1610u> set2 = set;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ProgramReservationV2.class), set2);
        osObjectBuilder.n1(aVar.e, programReservationV3.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(programReservationV3.getOwner()));
        osObjectBuilder.n1(aVar.g, programReservationV3.getUrl());
        W<RealmString> displayDates = programReservationV3.getDisplayDates();
        if (displayDates != null) {
            W w = new W();
            int i = 0;
            while (i < displayDates.size()) {
                RealmString realmString = displayDates.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    w.add(realmString2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, true, map, set2));
                }
                i++;
                set2 = set;
            }
            osObjectBuilder.m1(aVar.h, w);
        } else {
            osObjectBuilder.m1(aVar.h, new W());
        }
        osObjectBuilder.n1(aVar.i, programReservationV3.getReceiptNo());
        osObjectBuilder.n1(aVar.j, programReservationV3.getReservationNo());
        osObjectBuilder.d1(aVar.k, programReservationV3.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, programReservationV3.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, programReservationV3.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(programReservationV3.getAllInclusive()));
        EventProgram eventProgram = programReservationV3.getEventProgram();
        if (eventProgram == null) {
            osObjectBuilder.k1(aVar.o);
        } else {
            EventProgram eventProgram2 = (EventProgram) map.get(eventProgram);
            if (eventProgram2 != null) {
                osObjectBuilder.l1(aVar.o, eventProgram2);
            } else {
                osObjectBuilder.l1(aVar.o, jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy.a) m.Y().h(EventProgram.class), eventProgram, true, map, set));
            }
        }
        osObjectBuilder.n1(aVar.p, programReservationV3.getProgramName());
        osObjectBuilder.d1(aVar.q, programReservationV3.getUseDate());
        osObjectBuilder.d1(aVar.r, programReservationV3.getUseDateTime());
        osObjectBuilder.h1(aVar.s, Integer.valueOf(programReservationV3.getSeqNum()));
        W<ChildDetail> childDetails = programReservationV3.getChildDetails();
        if (childDetails != null) {
            W w2 = new W();
            for (int i2 = 0; i2 < childDetails.size(); i2++) {
                ChildDetail childDetail = childDetails.get(i2);
                ChildDetail childDetail2 = (ChildDetail) map.get(childDetail);
                if (childDetail2 != null) {
                    w2.add(childDetail2);
                } else {
                    w2.add(jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy.a) m.Y().h(ChildDetail.class), childDetail, true, map, set));
                }
            }
            osObjectBuilder.m1(aVar.t, w2);
        } else {
            osObjectBuilder.m1(aVar.t, new W());
        }
        osObjectBuilder.n1(aVar.u, programReservationV3.getAnalyticsName());
        osObjectBuilder.n1(aVar.v, programReservationV3.getMapId());
        osObjectBuilder.n1(aVar.w, programReservationV3.getLatitude());
        osObjectBuilder.n1(aVar.x, programReservationV3.getLongitude());
        osObjectBuilder.b1(aVar.y, Boolean.valueOf(programReservationV3.getInsideMap()));
        osObjectBuilder.h1(aVar.z, Integer.valueOf(programReservationV3.getIconRes()));
        osObjectBuilder.h1(aVar.A, Integer.valueOf(programReservationV3.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.B, programReservationV3.getTitle());
        osObjectBuilder.p1();
        return programReservationV2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.z.e().i();
        return this.z.f().O(this.y.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void B0(Date date) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.z.e().i();
        return this.z.f().O(this.y.v);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.z.e().i();
        return (int) this.z.f().E(this.y.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void E0(boolean z) {
        if (!this.z.g()) {
            this.z.e().i();
            this.z.f().x(this.y.n, z);
        } else if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            qVarF.b().I(this.y.n, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void F0(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                this.z.f().n(this.y.m);
                return;
            } else {
                this.z.f().a(this.y.m, str);
                return;
            }
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                qVarF.b().N(this.y.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.y.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: G0 */
    public Date getChangeReceiptDatetime() {
        this.z.e().i();
        if (this.z.f().k(this.y.l)) {
            return null;
        }
        return this.z.f().H(this.y.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: H6 */
    public EventProgram getEventProgram() {
        this.z.e().i();
        if (this.z.f().N(this.y.o)) {
            return null;
        }
        return (EventProgram) this.z.e().Q(EventProgram.class, this.z.f().q(this.y.o), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void I(boolean z) {
        if (!this.z.g()) {
            this.z.e().i();
            this.z.f().x(this.y.f, z);
        } else if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            qVarF.b().I(this.y.f, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.z != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.y = (a) dVar.c();
        J<ProgramReservationV2> j = new J<>(this);
        this.z = j;
        j.m(dVar.e());
        this.z.n(dVar.f());
        this.z.j(dVar.b());
        this.z.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: L */
    public boolean getOwner() {
        this.z.e().i();
        return this.z.f().D(this.y.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void N(String str) {
        if (this.z.g()) {
            return;
        }
        this.z.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void Om(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                this.z.f().n(this.y.p);
                return;
            } else {
                this.z.f().a(this.y.p, str);
                return;
            }
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                qVarF.b().N(this.y.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.y.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: P0 */
    public String getReservationName() {
        this.z.e().i();
        return this.z.f().O(this.y.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void Q0(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            this.z.f().a(this.y.j, str);
            return;
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            qVarF.b().O(this.y.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: a */
    public String getId() {
        this.z.e().i();
        return this.z.f().O(this.y.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void a0(Date date) {
        if (!this.z.g()) {
            this.z.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            this.z.f().t(this.y.q, date);
            return;
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            qVarF.b().J(this.y.q, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: b1 */
    public W<ChildDetail> getChildDetails() {
        this.z.e().i();
        W<ChildDetail> w = this.B;
        if (w != null) {
            return w;
        }
        W<ChildDetail> w2 = new W<>(ChildDetail.class, this.z.f().G(this.y.t), this.z.e());
        this.B = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: d0 */
    public W<RealmString> getDisplayDates() {
        this.z.e().i();
        W<RealmString> w = this.A;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.z.f().G(this.y.h), this.z.e());
        this.A = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: d1 */
    public int getSeqNum() {
        this.z.e().i();
        return (int) this.z.f().E(this.y.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void g1(Date date) {
        if (!this.z.g()) {
            this.z.e().i();
            if (date == null) {
                this.z.f().n(this.y.r);
                return;
            } else {
                this.z.f().t(this.y.r, date);
                return;
            }
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (date == null) {
                qVarF.b().N(this.y.r, qVarF.T(), true);
            } else {
                qVarF.b().J(this.y.r, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void h0(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            this.z.f().a(this.y.i, str);
            return;
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            qVarF.b().O(this.y.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void i(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.z.f().a(this.y.B, str);
            return;
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.y.B, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: i0 */
    public Date getUseDate() {
        this.z.e().i();
        return this.z.f().H(this.y.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: i1 */
    public Date getUseDateTime() {
        this.z.e().i();
        if (this.z.f().k(this.y.r)) {
            return null;
        }
        return this.z.f().H(this.y.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.z.e().i();
        return this.z.f().O(this.y.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void k0(W<RealmString> w) {
        int i = 0;
        if (this.z.g()) {
            if (!this.z.c() || this.z.d().contains("displayDates")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.z.e();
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
        this.z.e().i();
        OsList osListG = this.z.f().G(this.y.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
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
            Z z2 = (RealmString) w.get(i);
            this.z.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void k6(EventProgram eventProgram) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.z.e();
        if (!this.z.g()) {
            this.z.e().i();
            if (eventProgram == 0) {
                this.z.f().J(this.y.o);
                return;
            } else {
                this.z.b(eventProgram);
                this.z.f().i(this.y.o, ((io.realm.internal.o) eventProgram).wd().f().T());
                return;
            }
        }
        if (this.z.c()) {
            if (this.z.d().contains("eventProgram")) {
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
            io.realm.internal.q qVarF = this.z.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.y.o);
            } else {
                this.z.b(abstractC1490c0);
                qVarF.b().L(this.y.o, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: kd */
    public String getProgramName() {
        this.z.e().i();
        return this.z.f().O(this.y.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: l0 */
    public String getReceiptNo() {
        this.z.e().i();
        return this.z.f().O(this.y.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.z.e().i();
        return this.z.f().O(this.y.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.z.e().i();
        return this.z.f().O(this.y.x);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void o(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                this.z.f().n(this.y.x);
                return;
            } else {
                this.z.f().a(this.y.x, str);
                return;
            }
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                qVarF.b().N(this.y.x, qVarF.T(), true);
            } else {
                qVarF.b().O(this.y.x, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void o1(W<ChildDetail> w) {
        int i = 0;
        if (this.z.g()) {
            if (!this.z.c() || this.z.d().contains("childDetails")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.z.e();
                W<ChildDetail> w2 = new W<>();
                for (ChildDetail childDetail : w) {
                    if (childDetail == null || AbstractC1490c0.Wm(childDetail)) {
                        w2.add(childDetail);
                    } else {
                        w2.add((ChildDetail) m.Z0(childDetail, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.z.e().i();
        OsList osListG = this.z.f().G(this.y.t);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (ChildDetail) w.get(i);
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
            Z z2 = (ChildDetail) w.get(i);
            this.z.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void p(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                this.z.f().n(this.y.w);
                return;
            } else {
                this.z.f().a(this.y.w, str);
                return;
            }
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                qVarF.b().N(this.y.w, qVarF.T(), true);
            } else {
                qVarF.b().O(this.y.w, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void q(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.z.f().a(this.y.u, str);
            return;
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.y.u, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void q1(int i) {
        if (!this.z.g()) {
            this.z.e().i();
            this.z.f().j(this.y.s, i);
        } else if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            qVarF.b().M(this.y.s, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.z.e().i();
        return this.z.f().O(this.y.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.z.e().i();
        return this.z.f().D(this.y.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: s0 */
    public boolean getAllInclusive() {
        this.z.e().i();
        return this.z.f().D(this.y.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void t(boolean z) {
        if (!this.z.g()) {
            this.z.e().i();
            this.z.f().x(this.y.y, z);
        } else if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            qVarF.b().I(this.y.y, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: t0 */
    public String getReservationNo() {
        this.z.e().i();
        return this.z.f().O(this.y.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void u(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                this.z.f().n(this.y.g);
                return;
            } else {
                this.z.f().a(this.y.g, str);
                return;
            }
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                qVarF.b().N(this.y.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.y.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.z.e().i();
        return (int) this.z.f().E(this.y.z);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    /* JADX INFO: renamed from: v0 */
    public Date getReceiptDatetime() {
        this.z.e().i();
        return this.z.f().H(this.y.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void w0(Date date) {
        if (!this.z.g()) {
            this.z.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            this.z.f().t(this.y.k, date);
            return;
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            qVarF.b().J(this.y.k, qVarF.T(), date, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.z;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void x(int i) {
        if (!this.z.g()) {
            this.z.e().i();
            this.z.f().j(this.y.A, i);
        } else if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            qVarF.b().M(this.y.A, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void y(int i) {
        if (!this.z.g()) {
            this.z.e().i();
            this.z.f().j(this.y.z, i);
        } else if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            qVarF.b().M(this.y.z, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2, io.realm.InterfaceC1619v3
    public void z(String str) {
        if (!this.z.g()) {
            this.z.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.z.f().a(this.y.v, str);
            return;
        }
        if (this.z.c()) {
            io.realm.internal.q qVarF = this.z.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.y.v, qVarF.T(), str, true);
        }
    }
}
