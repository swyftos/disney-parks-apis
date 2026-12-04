package io.realm;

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
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy extends FastPassNonStandardEntitlementV3 implements io.realm.internal.o, InterfaceC1510f2 {
    private static final OsObjectSchemaInfo q = ln();
    private a o;
    private J<FastPassNonStandardEntitlementV3> p;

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

        a(OsSchemaInfo osSchemaInfo) {
            super(14);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FastPassNonStandardEntitlementV3");
            this.e = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.f = a("ticketName", "ticketName", osObjectSchemaInfoB);
            this.g = a("ticketAgeTypeValue", "ticketAgeTypeValue", osObjectSchemaInfoB);
            this.h = a("ageDivName", "ageDivName", osObjectSchemaInfoB);
            this.i = a("entitlementId", "entitlementId", osObjectSchemaInfoB);
            this.j = a("fastPassUseStatusValue", "fastPassUseStatusValue", osObjectSchemaInfoB);
            this.k = a("nickname", "nickname", osObjectSchemaInfoB);
            this.l = a("qrCode", "qrCode", osObjectSchemaInfoB);
            this.m = a("canRedeem", "canRedeem", osObjectSchemaInfoB);
            this.n = a("usesRemaining", "usesRemaining", osObjectSchemaInfoB);
            this.o = a("originalFacilityCode", "originalFacilityCode", osObjectSchemaInfoB);
            this.p = a("owner", "owner", osObjectSchemaInfoB);
            this.q = a("assigned", "assigned", osObjectSchemaInfoB);
            this.r = a("issueDate", "issueDate", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy() {
        this.p.k();
    }

    public static FastPassNonStandardEntitlementV3 hn(M m, a aVar, FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(fastPassNonStandardEntitlementV3);
        if (oVar != null) {
            return (FastPassNonStandardEntitlementV3) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FastPassNonStandardEntitlementV3.class), set);
        osObjectBuilder.n1(aVar.e, fastPassNonStandardEntitlementV3.getTicketNo());
        osObjectBuilder.n1(aVar.f, fastPassNonStandardEntitlementV3.getTicketName());
        osObjectBuilder.n1(aVar.g, fastPassNonStandardEntitlementV3.getTicketAgeTypeValue());
        osObjectBuilder.n1(aVar.h, fastPassNonStandardEntitlementV3.getAgeDivName());
        osObjectBuilder.n1(aVar.i, fastPassNonStandardEntitlementV3.getEntitlementId());
        osObjectBuilder.n1(aVar.j, fastPassNonStandardEntitlementV3.getFastPassUseStatusValue());
        osObjectBuilder.n1(aVar.k, fastPassNonStandardEntitlementV3.getNickname());
        osObjectBuilder.n1(aVar.l, fastPassNonStandardEntitlementV3.getQrCode());
        osObjectBuilder.b1(aVar.m, Boolean.valueOf(fastPassNonStandardEntitlementV3.getCanRedeem()));
        osObjectBuilder.h1(aVar.n, Integer.valueOf(fastPassNonStandardEntitlementV3.getUsesRemaining()));
        osObjectBuilder.n1(aVar.o, fastPassNonStandardEntitlementV3.getOriginalFacilityCode());
        osObjectBuilder.b1(aVar.p, Boolean.valueOf(fastPassNonStandardEntitlementV3.getOwner()));
        osObjectBuilder.b1(aVar.q, fastPassNonStandardEntitlementV3.getAssigned());
        osObjectBuilder.d1(aVar.r, fastPassNonStandardEntitlementV3.getIssueDate());
        jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardentitlementv3realmproxyRn = rn(m, osObjectBuilder.o1());
        map.put(fastPassNonStandardEntitlementV3, jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardentitlementv3realmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardentitlementv3realmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassNonStandardEntitlementV3 in(M m, a aVar, FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((fastPassNonStandardEntitlementV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardEntitlementV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardEntitlementV3;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return fastPassNonStandardEntitlementV3;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(fastPassNonStandardEntitlementV3);
        return z2 != null ? (FastPassNonStandardEntitlementV3) z2 : hn(m, aVar, fastPassNonStandardEntitlementV3, z, map, set);
    }

    public static a jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassNonStandardEntitlementV3 kn(FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV4;
        if (i > i2 || fastPassNonStandardEntitlementV3 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(fastPassNonStandardEntitlementV3);
        if (aVar == null) {
            fastPassNonStandardEntitlementV4 = new FastPassNonStandardEntitlementV3();
            map.put(fastPassNonStandardEntitlementV3, new io.realm.internal.o.a<>(i, fastPassNonStandardEntitlementV4));
        } else {
            if (i >= aVar.a) {
                return (FastPassNonStandardEntitlementV3) aVar.b;
            }
            FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV5 = (FastPassNonStandardEntitlementV3) aVar.b;
            aVar.a = i;
            fastPassNonStandardEntitlementV4 = fastPassNonStandardEntitlementV5;
        }
        fastPassNonStandardEntitlementV4.H(fastPassNonStandardEntitlementV3.getTicketNo());
        fastPassNonStandardEntitlementV4.I1(fastPassNonStandardEntitlementV3.getTicketName());
        fastPassNonStandardEntitlementV4.O1(fastPassNonStandardEntitlementV3.getTicketAgeTypeValue());
        fastPassNonStandardEntitlementV4.L1(fastPassNonStandardEntitlementV3.getAgeDivName());
        fastPassNonStandardEntitlementV4.V1(fastPassNonStandardEntitlementV3.getEntitlementId());
        fastPassNonStandardEntitlementV4.f3(fastPassNonStandardEntitlementV3.getFastPassUseStatusValue());
        fastPassNonStandardEntitlementV4.S1(fastPassNonStandardEntitlementV3.getNickname());
        fastPassNonStandardEntitlementV4.Y1(fastPassNonStandardEntitlementV3.getQrCode());
        fastPassNonStandardEntitlementV4.o4(fastPassNonStandardEntitlementV3.getCanRedeem());
        fastPassNonStandardEntitlementV4.ek(fastPassNonStandardEntitlementV3.getUsesRemaining());
        fastPassNonStandardEntitlementV4.E6(fastPassNonStandardEntitlementV3.getOriginalFacilityCode());
        fastPassNonStandardEntitlementV4.I(fastPassNonStandardEntitlementV3.getOwner());
        fastPassNonStandardEntitlementV4.wa(fastPassNonStandardEntitlementV3.getAssigned());
        fastPassNonStandardEntitlementV4.Ng(fastPassNonStandardEntitlementV3.getIssueDate());
        return fastPassNonStandardEntitlementV4;
    }

    private static OsObjectSchemaInfo ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FastPassNonStandardEntitlementV3", false, 14, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "ticketNo", realmFieldType, false, false, true);
        bVar.b("", "ticketName", realmFieldType, false, false, false);
        bVar.b("", "ticketAgeTypeValue", realmFieldType, false, false, false);
        bVar.b("", "ageDivName", realmFieldType, false, false, false);
        bVar.b("", "entitlementId", realmFieldType, false, false, true);
        bVar.b("", "fastPassUseStatusValue", realmFieldType, false, false, true);
        bVar.b("", "nickname", realmFieldType, false, false, false);
        bVar.b("", "qrCode", realmFieldType, false, false, false);
        RealmFieldType realmFieldType2 = RealmFieldType.BOOLEAN;
        bVar.b("", "canRedeem", realmFieldType2, false, false, true);
        bVar.b("", "usesRemaining", RealmFieldType.INTEGER, false, false, true);
        bVar.b("", "originalFacilityCode", realmFieldType, false, false, false);
        bVar.b("", "owner", realmFieldType2, false, false, true);
        bVar.b("", "assigned", realmFieldType2, false, false, false);
        bVar.b("", "issueDate", RealmFieldType.DATE, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo mn() {
        return q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3, Map<Z, Long> map) {
        if ((fastPassNonStandardEntitlementV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardEntitlementV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardEntitlementV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassNonStandardEntitlementV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassNonStandardEntitlementV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassNonStandardEntitlementV3, Long.valueOf(jCreateRow));
        String ticketNo = fastPassNonStandardEntitlementV3.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        }
        String ticketName = fastPassNonStandardEntitlementV3.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketName, false);
        }
        String ticketAgeTypeValue = fastPassNonStandardEntitlementV3.getTicketAgeTypeValue();
        if (ticketAgeTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketAgeTypeValue, false);
        }
        String ageDivName = fastPassNonStandardEntitlementV3.getAgeDivName();
        if (ageDivName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ageDivName, false);
        }
        String entitlementId = fastPassNonStandardEntitlementV3.getEntitlementId();
        if (entitlementId != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, entitlementId, false);
        }
        String fastPassUseStatusValue = fastPassNonStandardEntitlementV3.getFastPassUseStatusValue();
        if (fastPassUseStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassUseStatusValue, false);
        }
        String nickname = fastPassNonStandardEntitlementV3.getNickname();
        if (nickname != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, nickname, false);
        }
        String qrCode = fastPassNonStandardEntitlementV3.getQrCode();
        if (qrCode != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, qrCode, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, fastPassNonStandardEntitlementV3.getCanRedeem(), false);
        Table.nativeSetLong(nativePtr, aVar.n, jCreateRow, fastPassNonStandardEntitlementV3.getUsesRemaining(), false);
        String originalFacilityCode = fastPassNonStandardEntitlementV3.getOriginalFacilityCode();
        if (originalFacilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.o, jCreateRow, originalFacilityCode, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.p, jCreateRow, fastPassNonStandardEntitlementV3.getOwner(), false);
        Boolean assigned = fastPassNonStandardEntitlementV3.getAssigned();
        if (assigned != null) {
            Table.nativeSetBoolean(nativePtr, aVar.q, jCreateRow, assigned.booleanValue(), false);
        }
        Date issueDate = fastPassNonStandardEntitlementV3.getIssueDate();
        if (issueDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.r, jCreateRow, issueDate.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassNonStandardEntitlementV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassNonStandardEntitlementV3.class);
        while (it.hasNext()) {
            FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) it.next();
            if (!map.containsKey(fastPassNonStandardEntitlementV3)) {
                if ((fastPassNonStandardEntitlementV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardEntitlementV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardEntitlementV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassNonStandardEntitlementV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassNonStandardEntitlementV3, Long.valueOf(jCreateRow));
                String ticketNo = fastPassNonStandardEntitlementV3.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                }
                String ticketName = fastPassNonStandardEntitlementV3.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketName, false);
                }
                String ticketAgeTypeValue = fastPassNonStandardEntitlementV3.getTicketAgeTypeValue();
                if (ticketAgeTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketAgeTypeValue, false);
                }
                String ageDivName = fastPassNonStandardEntitlementV3.getAgeDivName();
                if (ageDivName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ageDivName, false);
                }
                String entitlementId = fastPassNonStandardEntitlementV3.getEntitlementId();
                if (entitlementId != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, entitlementId, false);
                }
                String fastPassUseStatusValue = fastPassNonStandardEntitlementV3.getFastPassUseStatusValue();
                if (fastPassUseStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassUseStatusValue, false);
                }
                String nickname = fastPassNonStandardEntitlementV3.getNickname();
                if (nickname != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, nickname, false);
                }
                String qrCode = fastPassNonStandardEntitlementV3.getQrCode();
                if (qrCode != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, qrCode, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, fastPassNonStandardEntitlementV3.getCanRedeem(), false);
                Table.nativeSetLong(nativePtr, aVar.n, jCreateRow, fastPassNonStandardEntitlementV3.getUsesRemaining(), false);
                String originalFacilityCode = fastPassNonStandardEntitlementV3.getOriginalFacilityCode();
                if (originalFacilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.o, jCreateRow, originalFacilityCode, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.p, jCreateRow, fastPassNonStandardEntitlementV3.getOwner(), false);
                Boolean assigned = fastPassNonStandardEntitlementV3.getAssigned();
                if (assigned != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.q, jCreateRow, assigned.booleanValue(), false);
                }
                Date issueDate = fastPassNonStandardEntitlementV3.getIssueDate();
                if (issueDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.r, jCreateRow, issueDate.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3, Map<Z, Long> map) {
        if ((fastPassNonStandardEntitlementV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardEntitlementV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardEntitlementV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassNonStandardEntitlementV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassNonStandardEntitlementV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassNonStandardEntitlementV3, Long.valueOf(jCreateRow));
        String ticketNo = fastPassNonStandardEntitlementV3.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String ticketName = fastPassNonStandardEntitlementV3.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String ticketAgeTypeValue = fastPassNonStandardEntitlementV3.getTicketAgeTypeValue();
        if (ticketAgeTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketAgeTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String ageDivName = fastPassNonStandardEntitlementV3.getAgeDivName();
        if (ageDivName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ageDivName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String entitlementId = fastPassNonStandardEntitlementV3.getEntitlementId();
        if (entitlementId != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, entitlementId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String fastPassUseStatusValue = fastPassNonStandardEntitlementV3.getFastPassUseStatusValue();
        if (fastPassUseStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassUseStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String nickname = fastPassNonStandardEntitlementV3.getNickname();
        if (nickname != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, nickname, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String qrCode = fastPassNonStandardEntitlementV3.getQrCode();
        if (qrCode != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, qrCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, fastPassNonStandardEntitlementV3.getCanRedeem(), false);
        Table.nativeSetLong(nativePtr, aVar.n, jCreateRow, fastPassNonStandardEntitlementV3.getUsesRemaining(), false);
        String originalFacilityCode = fastPassNonStandardEntitlementV3.getOriginalFacilityCode();
        if (originalFacilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.o, jCreateRow, originalFacilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.o, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.p, jCreateRow, fastPassNonStandardEntitlementV3.getOwner(), false);
        Boolean assigned = fastPassNonStandardEntitlementV3.getAssigned();
        if (assigned != null) {
            Table.nativeSetBoolean(nativePtr, aVar.q, jCreateRow, assigned.booleanValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.q, jCreateRow, false);
        }
        Date issueDate = fastPassNonStandardEntitlementV3.getIssueDate();
        if (issueDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.r, jCreateRow, issueDate.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.r, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassNonStandardEntitlementV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassNonStandardEntitlementV3.class);
        while (it.hasNext()) {
            FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) it.next();
            if (!map.containsKey(fastPassNonStandardEntitlementV3)) {
                if ((fastPassNonStandardEntitlementV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardEntitlementV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardEntitlementV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassNonStandardEntitlementV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassNonStandardEntitlementV3, Long.valueOf(jCreateRow));
                String ticketNo = fastPassNonStandardEntitlementV3.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String ticketName = fastPassNonStandardEntitlementV3.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String ticketAgeTypeValue = fastPassNonStandardEntitlementV3.getTicketAgeTypeValue();
                if (ticketAgeTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketAgeTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String ageDivName = fastPassNonStandardEntitlementV3.getAgeDivName();
                if (ageDivName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ageDivName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String entitlementId = fastPassNonStandardEntitlementV3.getEntitlementId();
                if (entitlementId != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, entitlementId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String fastPassUseStatusValue = fastPassNonStandardEntitlementV3.getFastPassUseStatusValue();
                if (fastPassUseStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassUseStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String nickname = fastPassNonStandardEntitlementV3.getNickname();
                if (nickname != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, nickname, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                String qrCode = fastPassNonStandardEntitlementV3.getQrCode();
                if (qrCode != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, qrCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, fastPassNonStandardEntitlementV3.getCanRedeem(), false);
                Table.nativeSetLong(nativePtr, aVar.n, jCreateRow, fastPassNonStandardEntitlementV3.getUsesRemaining(), false);
                String originalFacilityCode = fastPassNonStandardEntitlementV3.getOriginalFacilityCode();
                if (originalFacilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.o, jCreateRow, originalFacilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.o, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.p, jCreateRow, fastPassNonStandardEntitlementV3.getOwner(), false);
                Boolean assigned = fastPassNonStandardEntitlementV3.getAssigned();
                if (assigned != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.q, jCreateRow, assigned.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.q, jCreateRow, false);
                }
                Date issueDate = fastPassNonStandardEntitlementV3.getIssueDate();
                if (issueDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.r, jCreateRow, issueDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.r, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy rn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FastPassNonStandardEntitlementV3.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardentitlementv3realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardentitlementv3realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void E6(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                this.p.f().n(this.o.o);
                return;
            } else {
                this.p.f().a(this.o.o, str);
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                qVarF.b().N(this.o.o, qVarF.T(), true);
            } else {
                qVarF.b().O(this.o.o, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void H(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.p.f().a(this.o.e, str);
            return;
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.o.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: Hj */
    public int getUsesRemaining() {
        this.p.e().i();
        return (int) this.p.f().E(this.o.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void I(boolean z) {
        if (!this.p.g()) {
            this.p.e().i();
            this.p.f().x(this.o.p, z);
        } else if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            qVarF.b().I(this.o.p, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void I1(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                this.p.f().n(this.o.f);
                return;
            } else {
                this.p.f().a(this.o.f, str);
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                qVarF.b().N(this.o.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.o.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.p.e().i();
        return this.p.f().O(this.o.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.p != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.o = (a) dVar.c();
        J<FastPassNonStandardEntitlementV3> j = new J<>(this);
        this.p = j;
        j.m(dVar.e());
        this.p.n(dVar.f());
        this.p.j(dVar.b());
        this.p.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: L */
    public boolean getOwner() {
        this.p.e().i();
        return this.p.f().D(this.o.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void L1(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                this.p.f().n(this.o.h);
                return;
            } else {
                this.p.f().a(this.o.h, str);
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                qVarF.b().N(this.o.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.o.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: M1 */
    public String getAgeDivName() {
        this.p.e().i();
        return this.p.f().O(this.o.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void Ng(Date date) {
        if (!this.p.g()) {
            this.p.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'issueDate' to null.");
            }
            this.p.f().t(this.o.r, date);
            return;
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'issueDate' to null.");
            }
            qVarF.b().J(this.o.r, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void O1(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                this.p.f().n(this.o.g);
                return;
            } else {
                this.p.f().a(this.o.g, str);
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                qVarF.b().N(this.o.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.o.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: O5 */
    public String getOriginalFacilityCode() {
        this.p.e().i();
        return this.p.f().O(this.o.o);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void S1(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                this.p.f().n(this.o.k);
                return;
            } else {
                this.p.f().a(this.o.k, str);
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                qVarF.b().N(this.o.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.o.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void V1(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'entitlementId' to null.");
            }
            this.p.f().a(this.o.i, str);
            return;
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'entitlementId' to null.");
            }
            qVarF.b().O(this.o.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: W5 */
    public boolean getCanRedeem() {
        this.p.e().i();
        return this.p.f().D(this.o.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void Y1(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                this.p.f().n(this.o.l);
                return;
            } else {
                this.p.f().a(this.o.l, str);
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                qVarF.b().N(this.o.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.o.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: d5 */
    public Boolean getAssigned() {
        this.p.e().i();
        if (this.p.f().k(this.o.q)) {
            return null;
        }
        return Boolean.valueOf(this.p.f().D(this.o.q));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: e2 */
    public String getNickname() {
        this.p.e().i();
        return this.p.f().O(this.o.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: e3 */
    public String getFastPassUseStatusValue() {
        this.p.e().i();
        return this.p.f().O(this.o.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void ek(int i) {
        if (!this.p.g()) {
            this.p.e().i();
            this.p.f().j(this.o.n, i);
        } else if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            qVarF.b().M(this.o.n, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void f3(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'fastPassUseStatusValue' to null.");
            }
            this.p.f().a(this.o.j, str);
            return;
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'fastPassUseStatusValue' to null.");
            }
            qVarF.b().O(this.o.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: g2 */
    public String getQrCode() {
        this.p.e().i();
        return this.p.f().O(this.o.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: ia */
    public Date getIssueDate() {
        this.p.e().i();
        return this.p.f().H(this.o.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: l2 */
    public String getTicketAgeTypeValue() {
        this.p.e().i();
        return this.p.f().O(this.o.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: m2 */
    public String getEntitlementId() {
        this.p.e().i();
        return this.p.f().O(this.o.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void o4(boolean z) {
        if (!this.p.g()) {
            this.p.e().i();
            this.p.f().x(this.o.m, z);
        } else if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            qVarF.b().I(this.o.m, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    /* JADX INFO: renamed from: v1 */
    public String getTicketName() {
        this.p.e().i();
        return this.p.f().O(this.o.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3, io.realm.InterfaceC1510f2
    public void wa(Boolean bool) {
        if (!this.p.g()) {
            this.p.e().i();
            if (bool == null) {
                this.p.f().n(this.o.q);
                return;
            } else {
                this.p.f().x(this.o.q, bool.booleanValue());
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (bool == null) {
                qVarF.b().N(this.o.q, qVarF.T(), true);
            } else {
                qVarF.b().I(this.o.q, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.p;
    }
}
