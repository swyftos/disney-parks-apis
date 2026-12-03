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
import jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy extends TicketReservationV2 implements io.realm.internal.o, r4 {
    private static final OsObjectSchemaInfo x = rn();
    private a u;
    private J<TicketReservationV2> v;
    private W<RealmString> w;

    static final class a extends io.realm.internal.c {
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

        a(OsSchemaInfo osSchemaInfo) {
            super(20);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("TicketReservationV2");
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
            this.o = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.p = a("encryptTicketNo", "encryptTicketNo", osObjectSchemaInfoB);
            this.q = a("verificationValue", "verificationValue", osObjectSchemaInfoB);
            this.r = a("ticketName", "ticketName", osObjectSchemaInfoB);
            this.s = a("openTicket", "openTicket", osObjectSchemaInfoB);
            this.t = a("ticketReservationPrintStatusValue", "ticketReservationPrintStatusValue", osObjectSchemaInfoB);
            this.u = a("used", "used", osObjectSchemaInfoB);
            this.v = a("useValidStartDate", "useValidStartDate", osObjectSchemaInfoB);
            this.w = a("expirationDate", "expirationDate", osObjectSchemaInfoB);
            this.x = a("validTermDay", "validTermDay", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy() {
        this.v.k();
    }

    public static TicketReservationV2 nn(M m, a aVar, TicketReservationV2 ticketReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(ticketReservationV2);
        if (z3 != null) {
            return (TicketReservationV2) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(TicketReservationV2.class), set);
        osObjectBuilder.n1(aVar.e, ticketReservationV2.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(ticketReservationV2.getOwner()));
        osObjectBuilder.n1(aVar.g, ticketReservationV2.getUrl());
        osObjectBuilder.n1(aVar.i, ticketReservationV2.getReceiptNo());
        osObjectBuilder.n1(aVar.j, ticketReservationV2.getReservationNo());
        osObjectBuilder.d1(aVar.k, ticketReservationV2.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, ticketReservationV2.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, ticketReservationV2.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(ticketReservationV2.getAllInclusive()));
        osObjectBuilder.n1(aVar.o, ticketReservationV2.getTicketNo());
        osObjectBuilder.n1(aVar.p, ticketReservationV2.getEncryptTicketNo());
        osObjectBuilder.n1(aVar.q, ticketReservationV2.getVerificationValue());
        osObjectBuilder.n1(aVar.r, ticketReservationV2.getTicketName());
        osObjectBuilder.b1(aVar.s, ticketReservationV2.getOpenTicket());
        osObjectBuilder.n1(aVar.t, ticketReservationV2.getTicketReservationPrintStatusValue());
        osObjectBuilder.b1(aVar.u, ticketReservationV2.getUsed());
        osObjectBuilder.d1(aVar.v, ticketReservationV2.getUseValidStartDate());
        osObjectBuilder.d1(aVar.w, ticketReservationV2.getExpirationDate());
        osObjectBuilder.h1(aVar.x, ticketReservationV2.getValidTermDay());
        jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketreservationv2realmproxyXn = xn(m, osObjectBuilder.o1());
        map.put(ticketReservationV2, jp_tokyodisneyresort_portalapp_domain_data_ticketreservationv2realmproxyXn);
        W<RealmString> displayDates = ticketReservationV2.getDisplayDates();
        if (displayDates != null) {
            W<RealmString> displayDates2 = jp_tokyodisneyresort_portalapp_domain_data_ticketreservationv2realmproxyXn.getDisplayDates();
            displayDates2.clear();
            int i = 0;
            while (i < displayDates.size()) {
                RealmString realmString = displayDates.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    displayDates2.add(realmString2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    displayDates2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_ticketreservationv2realmproxyXn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketReservationV2 on(M m, a aVar, TicketReservationV2 ticketReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((ticketReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketReservationV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return ticketReservationV2;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(ticketReservationV2);
        if (oVar2 != null) {
            return (TicketReservationV2) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketreservationv2realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(TicketReservationV2.class);
            long jI = tableN1.i(aVar.e, ticketReservationV2.getId());
            if (jI == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jI), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_ticketreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy();
                    map.put(ticketReservationV2, jp_tokyodisneyresort_portalapp_domain_data_ticketreservationv2realmproxy);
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
        return z2 ? yn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_ticketreservationv2realmproxy, ticketReservationV2, map, set) : nn(m, aVar, ticketReservationV2, z, map, set);
    }

    public static a pn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketReservationV2 qn(TicketReservationV2 ticketReservationV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        TicketReservationV2 ticketReservationV3;
        if (i > i2 || ticketReservationV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(ticketReservationV2);
        if (aVar == null) {
            ticketReservationV3 = new TicketReservationV2();
            map.put(ticketReservationV2, new io.realm.internal.o.a<>(i, ticketReservationV3));
        } else {
            if (i >= aVar.a) {
                return (TicketReservationV2) aVar.b;
            }
            TicketReservationV2 ticketReservationV4 = (TicketReservationV2) aVar.b;
            aVar.a = i;
            ticketReservationV3 = ticketReservationV4;
        }
        ticketReservationV3.N(ticketReservationV2.getId());
        ticketReservationV3.I(ticketReservationV2.getOwner());
        ticketReservationV3.u(ticketReservationV2.getUrl());
        if (i == i2) {
            ticketReservationV3.k0(null);
        } else {
            W<RealmString> displayDates = ticketReservationV2.getDisplayDates();
            W<RealmString> w = new W<>();
            ticketReservationV3.k0(w);
            int i3 = i + 1;
            int size = displayDates.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(displayDates.get(i4), i3, i2, map));
            }
        }
        ticketReservationV3.h0(ticketReservationV2.getReceiptNo());
        ticketReservationV3.Q0(ticketReservationV2.getReservationNo());
        ticketReservationV3.w0(ticketReservationV2.getReceiptDatetime());
        ticketReservationV3.B0(ticketReservationV2.getChangeReceiptDatetime());
        ticketReservationV3.F0(ticketReservationV2.getReservationName());
        ticketReservationV3.E0(ticketReservationV2.getAllInclusive());
        ticketReservationV3.H(ticketReservationV2.getTicketNo());
        ticketReservationV3.c1(ticketReservationV2.getEncryptTicketNo());
        ticketReservationV3.I4(ticketReservationV2.getVerificationValue());
        ticketReservationV3.I1(ticketReservationV2.getTicketName());
        ticketReservationV3.Rg(ticketReservationV2.getOpenTicket());
        ticketReservationV3.a8(ticketReservationV2.getTicketReservationPrintStatusValue());
        ticketReservationV3.w8(ticketReservationV2.getUsed());
        ticketReservationV3.J6(ticketReservationV2.getUseValidStartDate());
        ticketReservationV3.O3(ticketReservationV2.getExpirationDate());
        ticketReservationV3.t5(ticketReservationV2.getValidTermDay());
        return ticketReservationV3;
    }

    private static OsObjectSchemaInfo rn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "TicketReservationV2", false, 20, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.BOOLEAN;
        bVar.b("", "owner", realmFieldType2, false, false, true);
        bVar.b("", "url", realmFieldType, false, false, false);
        bVar.a("", "displayDates", RealmFieldType.LIST, "RealmString");
        bVar.b("", "receiptNo", realmFieldType, false, false, true);
        bVar.b("", "reservationNo", realmFieldType, false, false, true);
        RealmFieldType realmFieldType3 = RealmFieldType.DATE;
        bVar.b("", "receiptDatetime", realmFieldType3, false, false, true);
        bVar.b("", "changeReceiptDatetime", realmFieldType3, false, false, false);
        bVar.b("", "reservationName", realmFieldType, false, false, false);
        bVar.b("", "allInclusive", realmFieldType2, false, false, true);
        bVar.b("", "ticketNo", realmFieldType, false, false, true);
        bVar.b("", "encryptTicketNo", realmFieldType, false, false, true);
        bVar.b("", "verificationValue", realmFieldType, false, false, true);
        bVar.b("", "ticketName", realmFieldType, false, false, false);
        bVar.b("", "openTicket", realmFieldType2, false, false, false);
        bVar.b("", "ticketReservationPrintStatusValue", realmFieldType, false, false, false);
        bVar.b("", "used", realmFieldType2, false, false, false);
        bVar.b("", "useValidStartDate", realmFieldType3, false, false, true);
        bVar.b("", "expirationDate", realmFieldType3, false, false, true);
        bVar.b("", "validTermDay", RealmFieldType.INTEGER, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo sn() {
        return x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long tn(M m, TicketReservationV2 ticketReservationV2, Map<Z, Long> map) {
        if ((ticketReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketReservationV2.class);
        long j = aVar.e;
        String id = ticketReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
        } else {
            Table.Q(id);
        }
        long j2 = jNativeFindFirstString;
        map.put(ticketReservationV2, Long.valueOf(j2));
        Table.nativeSetBoolean(nativePtr, aVar.f, j2, ticketReservationV2.getOwner(), false);
        String url = ticketReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
        }
        W<RealmString> displayDates = ticketReservationV2.getDisplayDates();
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
        String receiptNo = ticketReservationV2.getReceiptNo();
        if (receiptNo != null) {
            Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
        }
        String reservationNo = ticketReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
        }
        Date receiptDatetime = ticketReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
        }
        Date changeReceiptDatetime = ticketReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
        }
        String reservationName = ticketReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.n, j2, ticketReservationV2.getAllInclusive(), false);
        String ticketNo = ticketReservationV2.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.o, j2, ticketNo, false);
        }
        String encryptTicketNo = ticketReservationV2.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.p, j2, encryptTicketNo, false);
        }
        String verificationValue = ticketReservationV2.getVerificationValue();
        if (verificationValue != null) {
            Table.nativeSetString(nativePtr, aVar.q, j2, verificationValue, false);
        }
        String ticketName = ticketReservationV2.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.r, j2, ticketName, false);
        }
        Boolean openTicket = ticketReservationV2.getOpenTicket();
        if (openTicket != null) {
            Table.nativeSetBoolean(nativePtr, aVar.s, j2, openTicket.booleanValue(), false);
        }
        String ticketReservationPrintStatusValue = ticketReservationV2.getTicketReservationPrintStatusValue();
        if (ticketReservationPrintStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.t, j2, ticketReservationPrintStatusValue, false);
        }
        Boolean used = ticketReservationV2.getUsed();
        if (used != null) {
            Table.nativeSetBoolean(nativePtr, aVar.u, j2, used.booleanValue(), false);
        }
        Date useValidStartDate = ticketReservationV2.getUseValidStartDate();
        if (useValidStartDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.v, j2, useValidStartDate.getTime(), false);
        }
        Date expirationDate = ticketReservationV2.getExpirationDate();
        if (expirationDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.w, j2, expirationDate.getTime(), false);
        }
        Integer validTermDay = ticketReservationV2.getValidTermDay();
        if (validTermDay != null) {
            Table.nativeSetLong(nativePtr, aVar.x, j2, validTermDay.longValue(), false);
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void un(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketReservationV2.class);
        long j = aVar.e;
        while (it.hasNext()) {
            TicketReservationV2 ticketReservationV2 = (TicketReservationV2) it.next();
            if (!map.containsKey(ticketReservationV2)) {
                if ((ticketReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = ticketReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
                } else {
                    Table.Q(id);
                }
                long j2 = jNativeFindFirstString;
                map.put(ticketReservationV2, Long.valueOf(j2));
                Table.nativeSetBoolean(nativePtr, aVar.f, j2, ticketReservationV2.getOwner(), false);
                String url = ticketReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
                }
                W<RealmString> displayDates = ticketReservationV2.getDisplayDates();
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
                String receiptNo = ticketReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
                }
                String reservationNo = ticketReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
                }
                Date receiptDatetime = ticketReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
                }
                Date changeReceiptDatetime = ticketReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
                }
                String reservationName = ticketReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.n, j2, ticketReservationV2.getAllInclusive(), false);
                String ticketNo = ticketReservationV2.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.o, j2, ticketNo, false);
                }
                String encryptTicketNo = ticketReservationV2.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.p, j2, encryptTicketNo, false);
                }
                String verificationValue = ticketReservationV2.getVerificationValue();
                if (verificationValue != null) {
                    Table.nativeSetString(nativePtr, aVar.q, j2, verificationValue, false);
                }
                String ticketName = ticketReservationV2.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.r, j2, ticketName, false);
                }
                Boolean openTicket = ticketReservationV2.getOpenTicket();
                if (openTicket != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.s, j2, openTicket.booleanValue(), false);
                }
                String ticketReservationPrintStatusValue = ticketReservationV2.getTicketReservationPrintStatusValue();
                if (ticketReservationPrintStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.t, j2, ticketReservationPrintStatusValue, false);
                }
                Boolean used = ticketReservationV2.getUsed();
                if (used != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.u, j2, used.booleanValue(), false);
                }
                Date useValidStartDate = ticketReservationV2.getUseValidStartDate();
                if (useValidStartDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.v, j2, useValidStartDate.getTime(), false);
                }
                Date expirationDate = ticketReservationV2.getExpirationDate();
                if (expirationDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.w, j2, expirationDate.getTime(), false);
                }
                Integer validTermDay = ticketReservationV2.getValidTermDay();
                if (validTermDay != null) {
                    Table.nativeSetLong(nativePtr, aVar.x, j2, validTermDay.longValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long vn(M m, TicketReservationV2 ticketReservationV2, Map<Z, Long> map) {
        if ((ticketReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketReservationV2.class);
        long j = aVar.e;
        String id = ticketReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
        }
        long j2 = jNativeFindFirstString;
        map.put(ticketReservationV2, Long.valueOf(j2));
        Table.nativeSetBoolean(nativePtr, aVar.f, j2, ticketReservationV2.getOwner(), false);
        String url = ticketReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, j2, false);
        }
        OsList osList = new OsList(tableN1.v(j2), aVar.h);
        W<RealmString> displayDates = ticketReservationV2.getDisplayDates();
        if (displayDates == null || displayDates.size() != osList.Y()) {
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
            for (int i = 0; i < size; i++) {
                RealmString realmString2 = displayDates.get(i);
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        String receiptNo = ticketReservationV2.getReceiptNo();
        if (receiptNo != null) {
            Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, j2, false);
        }
        String reservationNo = ticketReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, j2, false);
        }
        Date receiptDatetime = ticketReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, j2, false);
        }
        Date changeReceiptDatetime = ticketReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, j2, false);
        }
        String reservationName = ticketReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.m, j2, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.n, j2, ticketReservationV2.getAllInclusive(), false);
        String ticketNo = ticketReservationV2.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.o, j2, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.o, j2, false);
        }
        String encryptTicketNo = ticketReservationV2.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.p, j2, encryptTicketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.p, j2, false);
        }
        String verificationValue = ticketReservationV2.getVerificationValue();
        if (verificationValue != null) {
            Table.nativeSetString(nativePtr, aVar.q, j2, verificationValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.q, j2, false);
        }
        String ticketName = ticketReservationV2.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.r, j2, ticketName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.r, j2, false);
        }
        Boolean openTicket = ticketReservationV2.getOpenTicket();
        if (openTicket != null) {
            Table.nativeSetBoolean(nativePtr, aVar.s, j2, openTicket.booleanValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.s, j2, false);
        }
        String ticketReservationPrintStatusValue = ticketReservationV2.getTicketReservationPrintStatusValue();
        if (ticketReservationPrintStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.t, j2, ticketReservationPrintStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.t, j2, false);
        }
        Boolean used = ticketReservationV2.getUsed();
        if (used != null) {
            Table.nativeSetBoolean(nativePtr, aVar.u, j2, used.booleanValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.u, j2, false);
        }
        Date useValidStartDate = ticketReservationV2.getUseValidStartDate();
        if (useValidStartDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.v, j2, useValidStartDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.v, j2, false);
        }
        Date expirationDate = ticketReservationV2.getExpirationDate();
        if (expirationDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.w, j2, expirationDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.w, j2, false);
        }
        Integer validTermDay = ticketReservationV2.getValidTermDay();
        if (validTermDay != null) {
            Table.nativeSetLong(nativePtr, aVar.x, j2, validTermDay.longValue(), false);
            return j2;
        }
        Table.nativeSetNull(nativePtr, aVar.x, j2, false);
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void wn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        long j3;
        Table tableN1 = m.n1(TicketReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketReservationV2.class);
        long j4 = aVar.e;
        while (it.hasNext()) {
            TicketReservationV2 ticketReservationV2 = (TicketReservationV2) it.next();
            if (!map.containsKey(ticketReservationV2)) {
                if ((ticketReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = ticketReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j4, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j4, id);
                }
                long j9 = jNativeFindFirstString;
                map.put(ticketReservationV2, Long.valueOf(j9));
                Table.nativeSetBoolean(nativePtr, aVar.f, j9, ticketReservationV2.getOwner(), false);
                String url = ticketReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j9, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, j9, false);
                }
                OsList osList = new OsList(tableN1.v(j9), aVar.h);
                W<RealmString> displayDates = ticketReservationV2.getDisplayDates();
                if (displayDates == null || displayDates.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = j9;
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
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        j9 = j9;
                    }
                    table = tableN1;
                    j = nativePtr;
                    j2 = j9;
                }
                String receiptNo = ticketReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetString(nativePtr, aVar.i, j3, receiptNo, false);
                } else {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetNull(nativePtr, aVar.i, j3, false);
                }
                String reservationNo = ticketReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j3, reservationNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, j3, false);
                }
                Date receiptDatetime = ticketReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, j3, receiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, j3, false);
                }
                Date changeReceiptDatetime = ticketReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.l, j3, changeReceiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, j3, false);
                }
                String reservationName = ticketReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(nativePtr, aVar.m, j3, reservationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, j3, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.n, j3, ticketReservationV2.getAllInclusive(), false);
                String ticketNo = ticketReservationV2.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.o, j3, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.o, j3, false);
                }
                String encryptTicketNo = ticketReservationV2.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.p, j3, encryptTicketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.p, j3, false);
                }
                String verificationValue = ticketReservationV2.getVerificationValue();
                if (verificationValue != null) {
                    Table.nativeSetString(nativePtr, aVar.q, j3, verificationValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.q, j3, false);
                }
                String ticketName = ticketReservationV2.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.r, j3, ticketName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.r, j3, false);
                }
                Boolean openTicket = ticketReservationV2.getOpenTicket();
                if (openTicket != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.s, j3, openTicket.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.s, j3, false);
                }
                String ticketReservationPrintStatusValue = ticketReservationV2.getTicketReservationPrintStatusValue();
                if (ticketReservationPrintStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.t, j3, ticketReservationPrintStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.t, j3, false);
                }
                Boolean used = ticketReservationV2.getUsed();
                if (used != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.u, j3, used.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.u, j3, false);
                }
                Date useValidStartDate = ticketReservationV2.getUseValidStartDate();
                if (useValidStartDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.v, j3, useValidStartDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.v, j3, false);
                }
                Date expirationDate = ticketReservationV2.getExpirationDate();
                if (expirationDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.w, j3, expirationDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.w, j3, false);
                }
                Integer validTermDay = ticketReservationV2.getValidTermDay();
                if (validTermDay != null) {
                    Table.nativeSetLong(nativePtr, aVar.x, j3, validTermDay.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.x, j3, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy xn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(TicketReservationV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_ticketreservationv2realmproxy;
    }

    static TicketReservationV2 yn(M m, a aVar, TicketReservationV2 ticketReservationV2, TicketReservationV2 ticketReservationV3, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(TicketReservationV2.class), set);
        osObjectBuilder.n1(aVar.e, ticketReservationV3.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(ticketReservationV3.getOwner()));
        osObjectBuilder.n1(aVar.g, ticketReservationV3.getUrl());
        W<RealmString> displayDates = ticketReservationV3.getDisplayDates();
        if (displayDates != null) {
            W w = new W();
            for (int i = 0; i < displayDates.size(); i++) {
                RealmString realmString = displayDates.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    w.add(realmString2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, true, map, set));
                }
            }
            osObjectBuilder.m1(aVar.h, w);
        } else {
            osObjectBuilder.m1(aVar.h, new W());
        }
        osObjectBuilder.n1(aVar.i, ticketReservationV3.getReceiptNo());
        osObjectBuilder.n1(aVar.j, ticketReservationV3.getReservationNo());
        osObjectBuilder.d1(aVar.k, ticketReservationV3.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, ticketReservationV3.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, ticketReservationV3.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(ticketReservationV3.getAllInclusive()));
        osObjectBuilder.n1(aVar.o, ticketReservationV3.getTicketNo());
        osObjectBuilder.n1(aVar.p, ticketReservationV3.getEncryptTicketNo());
        osObjectBuilder.n1(aVar.q, ticketReservationV3.getVerificationValue());
        osObjectBuilder.n1(aVar.r, ticketReservationV3.getTicketName());
        osObjectBuilder.b1(aVar.s, ticketReservationV3.getOpenTicket());
        osObjectBuilder.n1(aVar.t, ticketReservationV3.getTicketReservationPrintStatusValue());
        osObjectBuilder.b1(aVar.u, ticketReservationV3.getUsed());
        osObjectBuilder.d1(aVar.v, ticketReservationV3.getUseValidStartDate());
        osObjectBuilder.d1(aVar.w, ticketReservationV3.getExpirationDate());
        osObjectBuilder.h1(aVar.x, ticketReservationV3.getValidTermDay());
        osObjectBuilder.p1();
        return ticketReservationV2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.v.e().i();
        return this.v.f().O(this.u.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void B0(Date date) {
        if (!this.v.g()) {
            this.v.e().i();
            if (date == null) {
                this.v.f().n(this.u.l);
                return;
            } else {
                this.v.f().t(this.u.l, date);
                return;
            }
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (date == null) {
                qVarF.b().N(this.u.l, qVarF.T(), true);
            } else {
                qVarF.b().J(this.u.l, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void E0(boolean z) {
        if (!this.v.g()) {
            this.v.e().i();
            this.v.f().x(this.u.n, z);
        } else if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            qVarF.b().I(this.u.n, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: E5 */
    public Integer getValidTermDay() {
        this.v.e().i();
        if (this.v.f().k(this.u.x)) {
            return null;
        }
        return Integer.valueOf((int) this.v.f().E(this.u.x));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void F0(String str) {
        if (!this.v.g()) {
            this.v.e().i();
            if (str == null) {
                this.v.f().n(this.u.m);
                return;
            } else {
                this.v.f().a(this.u.m, str);
                return;
            }
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (str == null) {
                qVarF.b().N(this.u.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.u.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: G0 */
    public Date getChangeReceiptDatetime() {
        this.v.e().i();
        if (this.v.f().k(this.u.l)) {
            return null;
        }
        return this.v.f().H(this.u.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void H(String str) {
        if (!this.v.g()) {
            this.v.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.v.f().a(this.u.o, str);
            return;
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.u.o, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void I(boolean z) {
        if (!this.v.g()) {
            this.v.e().i();
            this.v.f().x(this.u.f, z);
        } else if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            qVarF.b().I(this.u.f, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void I1(String str) {
        if (!this.v.g()) {
            this.v.e().i();
            if (str == null) {
                this.v.f().n(this.u.r);
                return;
            } else {
                this.v.f().a(this.u.r, str);
                return;
            }
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (str == null) {
                qVarF.b().N(this.u.r, qVarF.T(), true);
            } else {
                qVarF.b().O(this.u.r, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void I4(String str) {
        if (!this.v.g()) {
            this.v.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'verificationValue' to null.");
            }
            this.v.f().a(this.u.q, str);
            return;
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'verificationValue' to null.");
            }
            qVarF.b().O(this.u.q, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void J6(Date date) {
        if (!this.v.g()) {
            this.v.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useValidStartDate' to null.");
            }
            this.v.f().t(this.u.v, date);
            return;
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useValidStartDate' to null.");
            }
            qVarF.b().J(this.u.v, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.v.e().i();
        return this.v.f().O(this.u.o);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.v != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.u = (a) dVar.c();
        J<TicketReservationV2> j = new J<>(this);
        this.v = j;
        j.m(dVar.e());
        this.v.n(dVar.f());
        this.v.j(dVar.b());
        this.v.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: L */
    public boolean getOwner() {
        this.v.e().i();
        return this.v.f().D(this.u.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void N(String str) {
        if (this.v.g()) {
            return;
        }
        this.v.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: N3 */
    public Date getExpirationDate() {
        this.v.e().i();
        return this.v.f().H(this.u.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void O3(Date date) {
        if (!this.v.g()) {
            this.v.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'expirationDate' to null.");
            }
            this.v.f().t(this.u.w, date);
            return;
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'expirationDate' to null.");
            }
            qVarF.b().J(this.u.w, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: P0 */
    public String getReservationName() {
        this.v.e().i();
        return this.v.f().O(this.u.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void Q0(String str) {
        if (!this.v.g()) {
            this.v.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            this.v.f().a(this.u.j, str);
            return;
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            qVarF.b().O(this.u.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void Rg(Boolean bool) {
        if (!this.v.g()) {
            this.v.e().i();
            if (bool == null) {
                this.v.f().n(this.u.s);
                return;
            } else {
                this.v.f().x(this.u.s, bool.booleanValue());
                return;
            }
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (bool == null) {
                qVarF.b().N(this.u.s, qVarF.T(), true);
            } else {
                qVarF.b().I(this.u.s, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: Rh */
    public String getTicketReservationPrintStatusValue() {
        this.v.e().i();
        return this.v.f().O(this.u.t);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: Rk */
    public Boolean getUsed() {
        this.v.e().i();
        if (this.v.f().k(this.u.u)) {
            return null;
        }
        return Boolean.valueOf(this.v.f().D(this.u.u));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: Zl */
    public Boolean getOpenTicket() {
        this.v.e().i();
        if (this.v.f().k(this.u.s)) {
            return null;
        }
        return Boolean.valueOf(this.v.f().D(this.u.s));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: a */
    public String getId() {
        this.v.e().i();
        return this.v.f().O(this.u.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void a8(String str) {
        if (!this.v.g()) {
            this.v.e().i();
            if (str == null) {
                this.v.f().n(this.u.t);
                return;
            } else {
                this.v.f().a(this.u.t, str);
                return;
            }
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (str == null) {
                qVarF.b().N(this.u.t, qVarF.T(), true);
            } else {
                qVarF.b().O(this.u.t, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void c1(String str) {
        if (!this.v.g()) {
            this.v.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            this.v.f().a(this.u.p, str);
            return;
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            qVarF.b().O(this.u.p, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: d0 */
    public W<RealmString> getDisplayDates() {
        this.v.e().i();
        W<RealmString> w = this.w;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.v.f().G(this.u.h), this.v.e());
        this.w = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void h0(String str) {
        if (!this.v.g()) {
            this.v.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            this.v.f().a(this.u.i, str);
            return;
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            qVarF.b().O(this.u.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void k0(W<RealmString> w) {
        int i = 0;
        if (this.v.g()) {
            if (!this.v.c() || this.v.d().contains("displayDates")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.v.e();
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
        this.v.e().i();
        OsList osListG = this.v.f().G(this.u.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.v.b(z);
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
            this.v.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: l0 */
    public String getReceiptNo() {
        this.v.e().i();
        return this.v.f().O(this.u.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: l1 */
    public String getEncryptTicketNo() {
        this.v.e().i();
        return this.v.f().O(this.u.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: s0 */
    public boolean getAllInclusive() {
        this.v.e().i();
        return this.v.f().D(this.u.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: t0 */
    public String getReservationNo() {
        this.v.e().i();
        return this.v.f().O(this.u.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void t5(Integer num) {
        if (!this.v.g()) {
            this.v.e().i();
            if (num == null) {
                this.v.f().n(this.u.x);
                return;
            } else {
                this.v.f().j(this.u.x, num.intValue());
                return;
            }
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (num == null) {
                qVarF.b().N(this.u.x, qVarF.T(), true);
            } else {
                qVarF.b().M(this.u.x, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void u(String str) {
        if (!this.v.g()) {
            this.v.e().i();
            if (str == null) {
                this.v.f().n(this.u.g);
                return;
            } else {
                this.v.f().a(this.u.g, str);
                return;
            }
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (str == null) {
                qVarF.b().N(this.u.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.u.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: u4 */
    public String getVerificationValue() {
        this.v.e().i();
        return this.v.f().O(this.u.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: v0 */
    public Date getReceiptDatetime() {
        this.v.e().i();
        return this.v.f().H(this.u.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: v1 */
    public String getTicketName() {
        this.v.e().i();
        return this.v.f().O(this.u.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void w0(Date date) {
        if (!this.v.g()) {
            this.v.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            this.v.f().t(this.u.k, date);
            return;
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            qVarF.b().J(this.u.k, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    /* JADX INFO: renamed from: w4 */
    public Date getUseValidStartDate() {
        this.v.e().i();
        return this.v.f().H(this.u.v);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2, io.realm.r4
    public void w8(Boolean bool) {
        if (!this.v.g()) {
            this.v.e().i();
            if (bool == null) {
                this.v.f().n(this.u.u);
                return;
            } else {
                this.v.f().x(this.u.u, bool.booleanValue());
                return;
            }
        }
        if (this.v.c()) {
            io.realm.internal.q qVarF = this.v.f();
            if (bool == null) {
                qVarF.b().N(this.u.u, qVarF.T(), true);
            } else {
                qVarF.b().I(this.u.u, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.v;
    }
}
