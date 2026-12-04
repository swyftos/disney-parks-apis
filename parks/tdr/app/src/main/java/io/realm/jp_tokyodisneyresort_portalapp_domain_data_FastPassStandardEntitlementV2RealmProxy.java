package io.realm;

import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy extends FastPassStandardEntitlementV2 implements io.realm.internal.o, InterfaceC1528i2 {
    private static final OsObjectSchemaInfo l = gn();
    private a j;
    private J<FastPassStandardEntitlementV2> k;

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

        a(OsSchemaInfo osSchemaInfo) {
            super(9);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FastPassStandardEntitlementV2");
            this.e = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.f = a("ticketName", "ticketName", osObjectSchemaInfoB);
            this.g = a("ticketAgeTypeValue", "ticketAgeTypeValue", osObjectSchemaInfoB);
            this.h = a("ageDivName", "ageDivName", osObjectSchemaInfoB);
            this.i = a("entitlementId", "entitlementId", osObjectSchemaInfoB);
            this.j = a("fastPassUseStatusValue", "fastPassUseStatusValue", osObjectSchemaInfoB);
            this.k = a("nickname", "nickname", osObjectSchemaInfoB);
            this.l = a("qrCode", "qrCode", osObjectSchemaInfoB);
            this.m = a("canCancel", "canCancel", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy() {
        this.k.k();
    }

    public static FastPassStandardEntitlementV2 cn(M m, a aVar, FastPassStandardEntitlementV2 fastPassStandardEntitlementV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(fastPassStandardEntitlementV2);
        if (oVar != null) {
            return (FastPassStandardEntitlementV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FastPassStandardEntitlementV2.class), set);
        osObjectBuilder.n1(aVar.e, fastPassStandardEntitlementV2.getTicketNo());
        osObjectBuilder.n1(aVar.f, fastPassStandardEntitlementV2.getTicketName());
        osObjectBuilder.n1(aVar.g, fastPassStandardEntitlementV2.getTicketAgeTypeValue());
        osObjectBuilder.n1(aVar.h, fastPassStandardEntitlementV2.getAgeDivName());
        osObjectBuilder.n1(aVar.i, fastPassStandardEntitlementV2.getEntitlementId());
        osObjectBuilder.n1(aVar.j, fastPassStandardEntitlementV2.getFastPassUseStatusValue());
        osObjectBuilder.n1(aVar.k, fastPassStandardEntitlementV2.getNickname());
        osObjectBuilder.n1(aVar.l, fastPassStandardEntitlementV2.getQrCode());
        osObjectBuilder.b1(aVar.m, Boolean.valueOf(fastPassStandardEntitlementV2.getCanCancel()));
        jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardentitlementv2realmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(fastPassStandardEntitlementV2, jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardentitlementv2realmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardentitlementv2realmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassStandardEntitlementV2 dn(M m, a aVar, FastPassStandardEntitlementV2 fastPassStandardEntitlementV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((fastPassStandardEntitlementV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassStandardEntitlementV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassStandardEntitlementV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return fastPassStandardEntitlementV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(fastPassStandardEntitlementV2);
        return z2 != null ? (FastPassStandardEntitlementV2) z2 : cn(m, aVar, fastPassStandardEntitlementV2, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassStandardEntitlementV2 fn(FastPassStandardEntitlementV2 fastPassStandardEntitlementV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FastPassStandardEntitlementV2 fastPassStandardEntitlementV3;
        if (i > i2 || fastPassStandardEntitlementV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(fastPassStandardEntitlementV2);
        if (aVar == null) {
            fastPassStandardEntitlementV3 = new FastPassStandardEntitlementV2();
            map.put(fastPassStandardEntitlementV2, new io.realm.internal.o.a<>(i, fastPassStandardEntitlementV3));
        } else {
            if (i >= aVar.a) {
                return (FastPassStandardEntitlementV2) aVar.b;
            }
            FastPassStandardEntitlementV2 fastPassStandardEntitlementV4 = (FastPassStandardEntitlementV2) aVar.b;
            aVar.a = i;
            fastPassStandardEntitlementV3 = fastPassStandardEntitlementV4;
        }
        fastPassStandardEntitlementV3.H(fastPassStandardEntitlementV2.getTicketNo());
        fastPassStandardEntitlementV3.I1(fastPassStandardEntitlementV2.getTicketName());
        fastPassStandardEntitlementV3.O1(fastPassStandardEntitlementV2.getTicketAgeTypeValue());
        fastPassStandardEntitlementV3.L1(fastPassStandardEntitlementV2.getAgeDivName());
        fastPassStandardEntitlementV3.V1(fastPassStandardEntitlementV2.getEntitlementId());
        fastPassStandardEntitlementV3.f3(fastPassStandardEntitlementV2.getFastPassUseStatusValue());
        fastPassStandardEntitlementV3.S1(fastPassStandardEntitlementV2.getNickname());
        fastPassStandardEntitlementV3.Y1(fastPassStandardEntitlementV2.getQrCode());
        fastPassStandardEntitlementV3.n8(fastPassStandardEntitlementV2.getCanCancel());
        return fastPassStandardEntitlementV3;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FastPassStandardEntitlementV2", false, 9, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "ticketNo", realmFieldType, false, false, true);
        bVar.b("", "ticketName", realmFieldType, false, false, false);
        bVar.b("", "ticketAgeTypeValue", realmFieldType, false, false, false);
        bVar.b("", "ageDivName", realmFieldType, false, false, false);
        bVar.b("", "entitlementId", realmFieldType, false, false, true);
        bVar.b("", "fastPassUseStatusValue", realmFieldType, false, false, true);
        bVar.b("", "nickname", realmFieldType, false, false, false);
        bVar.b("", "qrCode", realmFieldType, false, false, false);
        bVar.b("", "canCancel", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, FastPassStandardEntitlementV2 fastPassStandardEntitlementV2, Map<Z, Long> map) {
        if ((fastPassStandardEntitlementV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassStandardEntitlementV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassStandardEntitlementV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassStandardEntitlementV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassStandardEntitlementV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassStandardEntitlementV2, Long.valueOf(jCreateRow));
        String ticketNo = fastPassStandardEntitlementV2.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        }
        String ticketName = fastPassStandardEntitlementV2.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketName, false);
        }
        String ticketAgeTypeValue = fastPassStandardEntitlementV2.getTicketAgeTypeValue();
        if (ticketAgeTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketAgeTypeValue, false);
        }
        String ageDivName = fastPassStandardEntitlementV2.getAgeDivName();
        if (ageDivName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ageDivName, false);
        }
        String entitlementId = fastPassStandardEntitlementV2.getEntitlementId();
        if (entitlementId != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, entitlementId, false);
        }
        String fastPassUseStatusValue = fastPassStandardEntitlementV2.getFastPassUseStatusValue();
        if (fastPassUseStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassUseStatusValue, false);
        }
        String nickname = fastPassStandardEntitlementV2.getNickname();
        if (nickname != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, nickname, false);
        }
        String qrCode = fastPassStandardEntitlementV2.getQrCode();
        if (qrCode != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, qrCode, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, fastPassStandardEntitlementV2.getCanCancel(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassStandardEntitlementV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassStandardEntitlementV2.class);
        while (it.hasNext()) {
            FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 = (FastPassStandardEntitlementV2) it.next();
            if (!map.containsKey(fastPassStandardEntitlementV2)) {
                if ((fastPassStandardEntitlementV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassStandardEntitlementV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassStandardEntitlementV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassStandardEntitlementV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassStandardEntitlementV2, Long.valueOf(jCreateRow));
                String ticketNo = fastPassStandardEntitlementV2.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                }
                String ticketName = fastPassStandardEntitlementV2.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketName, false);
                }
                String ticketAgeTypeValue = fastPassStandardEntitlementV2.getTicketAgeTypeValue();
                if (ticketAgeTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketAgeTypeValue, false);
                }
                String ageDivName = fastPassStandardEntitlementV2.getAgeDivName();
                if (ageDivName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ageDivName, false);
                }
                String entitlementId = fastPassStandardEntitlementV2.getEntitlementId();
                if (entitlementId != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, entitlementId, false);
                }
                String fastPassUseStatusValue = fastPassStandardEntitlementV2.getFastPassUseStatusValue();
                if (fastPassUseStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassUseStatusValue, false);
                }
                String nickname = fastPassStandardEntitlementV2.getNickname();
                if (nickname != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, nickname, false);
                }
                String qrCode = fastPassStandardEntitlementV2.getQrCode();
                if (qrCode != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, qrCode, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, fastPassStandardEntitlementV2.getCanCancel(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, FastPassStandardEntitlementV2 fastPassStandardEntitlementV2, Map<Z, Long> map) {
        if ((fastPassStandardEntitlementV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassStandardEntitlementV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassStandardEntitlementV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassStandardEntitlementV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassStandardEntitlementV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassStandardEntitlementV2, Long.valueOf(jCreateRow));
        String ticketNo = fastPassStandardEntitlementV2.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String ticketName = fastPassStandardEntitlementV2.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String ticketAgeTypeValue = fastPassStandardEntitlementV2.getTicketAgeTypeValue();
        if (ticketAgeTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketAgeTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String ageDivName = fastPassStandardEntitlementV2.getAgeDivName();
        if (ageDivName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ageDivName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String entitlementId = fastPassStandardEntitlementV2.getEntitlementId();
        if (entitlementId != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, entitlementId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String fastPassUseStatusValue = fastPassStandardEntitlementV2.getFastPassUseStatusValue();
        if (fastPassUseStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassUseStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String nickname = fastPassStandardEntitlementV2.getNickname();
        if (nickname != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, nickname, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String qrCode = fastPassStandardEntitlementV2.getQrCode();
        if (qrCode != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, qrCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, fastPassStandardEntitlementV2.getCanCancel(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassStandardEntitlementV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassStandardEntitlementV2.class);
        while (it.hasNext()) {
            FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 = (FastPassStandardEntitlementV2) it.next();
            if (!map.containsKey(fastPassStandardEntitlementV2)) {
                if ((fastPassStandardEntitlementV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassStandardEntitlementV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassStandardEntitlementV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassStandardEntitlementV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassStandardEntitlementV2, Long.valueOf(jCreateRow));
                String ticketNo = fastPassStandardEntitlementV2.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String ticketName = fastPassStandardEntitlementV2.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String ticketAgeTypeValue = fastPassStandardEntitlementV2.getTicketAgeTypeValue();
                if (ticketAgeTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketAgeTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String ageDivName = fastPassStandardEntitlementV2.getAgeDivName();
                if (ageDivName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ageDivName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String entitlementId = fastPassStandardEntitlementV2.getEntitlementId();
                if (entitlementId != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, entitlementId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String fastPassUseStatusValue = fastPassStandardEntitlementV2.getFastPassUseStatusValue();
                if (fastPassUseStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassUseStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String nickname = fastPassStandardEntitlementV2.getNickname();
                if (nickname != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, nickname, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                String qrCode = fastPassStandardEntitlementV2.getQrCode();
                if (qrCode != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, qrCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, fastPassStandardEntitlementV2.getCanCancel(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FastPassStandardEntitlementV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardentitlementv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardentitlementv2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    public void H(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.k.f().a(this.j.e, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.j.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    public void I1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.f);
                return;
            } else {
                this.k.f().a(this.j.f, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.k.e().i();
        return this.k.f().O(this.j.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.k != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.j = (a) dVar.c();
        J<FastPassStandardEntitlementV2> j = new J<>(this);
        this.k = j;
        j.m(dVar.e());
        this.k.n(dVar.f());
        this.k.j(dVar.b());
        this.k.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    public void L1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.h);
                return;
            } else {
                this.k.f().a(this.j.h, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    /* JADX INFO: renamed from: M1 */
    public String getAgeDivName() {
        this.k.e().i();
        return this.k.f().O(this.j.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    public void O1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.g);
                return;
            } else {
                this.k.f().a(this.j.g, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    public void S1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.k);
                return;
            } else {
                this.k.f().a(this.j.k, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    public void V1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'entitlementId' to null.");
            }
            this.k.f().a(this.j.i, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'entitlementId' to null.");
            }
            qVarF.b().O(this.j.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    public void Y1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.l);
                return;
            } else {
                this.k.f().a(this.j.l, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    /* JADX INFO: renamed from: e2 */
    public String getNickname() {
        this.k.e().i();
        return this.k.f().O(this.j.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    /* JADX INFO: renamed from: e3 */
    public String getFastPassUseStatusValue() {
        this.k.e().i();
        return this.k.f().O(this.j.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    public void f3(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'fastPassUseStatusValue' to null.");
            }
            this.k.f().a(this.j.j, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'fastPassUseStatusValue' to null.");
            }
            qVarF.b().O(this.j.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    /* JADX INFO: renamed from: g2 */
    public String getQrCode() {
        this.k.e().i();
        return this.k.f().O(this.j.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    /* JADX INFO: renamed from: l2 */
    public String getTicketAgeTypeValue() {
        this.k.e().i();
        return this.k.f().O(this.j.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    /* JADX INFO: renamed from: m2 */
    public String getEntitlementId() {
        this.k.e().i();
        return this.k.f().O(this.j.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    public void n8(boolean z) {
        if (!this.k.g()) {
            this.k.e().i();
            this.k.f().x(this.j.m, z);
        } else if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            qVarF.b().I(this.j.m, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    /* JADX INFO: renamed from: qk */
    public boolean getCanCancel() {
        this.k.e().i();
        return this.k.f().D(this.j.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2, io.realm.InterfaceC1528i2
    /* JADX INFO: renamed from: v1 */
    public String getTicketName() {
        this.k.e().i();
        return this.k.f().O(this.j.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.k;
    }
}
