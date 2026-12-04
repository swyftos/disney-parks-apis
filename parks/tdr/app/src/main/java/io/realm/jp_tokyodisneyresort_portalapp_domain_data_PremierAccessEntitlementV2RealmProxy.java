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
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy extends PremierAccessEntitlementV2 implements io.realm.internal.o, InterfaceC1566l3 {
    private static final OsObjectSchemaInfo m = hn();
    private a k;
    private J<PremierAccessEntitlementV2> l;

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

        a(OsSchemaInfo osSchemaInfo) {
            super(10);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PremierAccessEntitlementV2");
            this.e = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.f = a("ticketName", "ticketName", osObjectSchemaInfoB);
            this.g = a("ticketAgeTypeValue", "ticketAgeTypeValue", osObjectSchemaInfoB);
            this.h = a("ageDivName", "ageDivName", osObjectSchemaInfoB);
            this.i = a("entitlementId", "entitlementId", osObjectSchemaInfoB);
            this.j = a("fastPassUseStatusValue", "fastPassUseStatusValue", osObjectSchemaInfoB);
            this.k = a("nickname", "nickname", osObjectSchemaInfoB);
            this.l = a("qrCode", "qrCode", osObjectSchemaInfoB);
            this.m = a("canRedeem", "canRedeem", osObjectSchemaInfoB);
            this.n = a("seatNumber", "seatNumber", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy() {
        this.l.k();
    }

    public static PremierAccessEntitlementV2 dn(M m2, a aVar, PremierAccessEntitlementV2 premierAccessEntitlementV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(premierAccessEntitlementV2);
        if (oVar != null) {
            return (PremierAccessEntitlementV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m2.n1(PremierAccessEntitlementV2.class), set);
        osObjectBuilder.n1(aVar.e, premierAccessEntitlementV2.getTicketNo());
        osObjectBuilder.n1(aVar.f, premierAccessEntitlementV2.getTicketName());
        osObjectBuilder.n1(aVar.g, premierAccessEntitlementV2.getTicketAgeTypeValue());
        osObjectBuilder.n1(aVar.h, premierAccessEntitlementV2.getAgeDivName());
        osObjectBuilder.n1(aVar.i, premierAccessEntitlementV2.getEntitlementId());
        osObjectBuilder.n1(aVar.j, premierAccessEntitlementV2.getFastPassUseStatusValue());
        osObjectBuilder.n1(aVar.k, premierAccessEntitlementV2.getNickname());
        osObjectBuilder.n1(aVar.l, premierAccessEntitlementV2.getQrCode());
        osObjectBuilder.b1(aVar.m, Boolean.valueOf(premierAccessEntitlementV2.getCanRedeem()));
        osObjectBuilder.n1(aVar.n, premierAccessEntitlementV2.getSeatNumber());
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccessentitlementv2realmproxyNn = nn(m2, osObjectBuilder.o1());
        map.put(premierAccessEntitlementV2, jp_tokyodisneyresort_portalapp_domain_data_premieraccessentitlementv2realmproxyNn);
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccessentitlementv2realmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessEntitlementV2 en(M m2, a aVar, PremierAccessEntitlementV2 premierAccessEntitlementV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((premierAccessEntitlementV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessEntitlementV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessEntitlementV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m2.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m2.getPath())) {
                    return premierAccessEntitlementV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(premierAccessEntitlementV2);
        return z2 != null ? (PremierAccessEntitlementV2) z2 : dn(m2, aVar, premierAccessEntitlementV2, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessEntitlementV2 gn(PremierAccessEntitlementV2 premierAccessEntitlementV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PremierAccessEntitlementV2 premierAccessEntitlementV3;
        if (i > i2 || premierAccessEntitlementV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(premierAccessEntitlementV2);
        if (aVar == null) {
            premierAccessEntitlementV3 = new PremierAccessEntitlementV2();
            map.put(premierAccessEntitlementV2, new io.realm.internal.o.a<>(i, premierAccessEntitlementV3));
        } else {
            if (i >= aVar.a) {
                return (PremierAccessEntitlementV2) aVar.b;
            }
            PremierAccessEntitlementV2 premierAccessEntitlementV4 = (PremierAccessEntitlementV2) aVar.b;
            aVar.a = i;
            premierAccessEntitlementV3 = premierAccessEntitlementV4;
        }
        premierAccessEntitlementV3.H(premierAccessEntitlementV2.getTicketNo());
        premierAccessEntitlementV3.I1(premierAccessEntitlementV2.getTicketName());
        premierAccessEntitlementV3.O1(premierAccessEntitlementV2.getTicketAgeTypeValue());
        premierAccessEntitlementV3.L1(premierAccessEntitlementV2.getAgeDivName());
        premierAccessEntitlementV3.V1(premierAccessEntitlementV2.getEntitlementId());
        premierAccessEntitlementV3.f3(premierAccessEntitlementV2.getFastPassUseStatusValue());
        premierAccessEntitlementV3.S1(premierAccessEntitlementV2.getNickname());
        premierAccessEntitlementV3.Y1(premierAccessEntitlementV2.getQrCode());
        premierAccessEntitlementV3.o4(premierAccessEntitlementV2.getCanRedeem());
        premierAccessEntitlementV3.Q9(premierAccessEntitlementV2.getSeatNumber());
        return premierAccessEntitlementV3;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PremierAccessEntitlementV2", false, 10, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "ticketNo", realmFieldType, false, false, true);
        bVar.b("", "ticketName", realmFieldType, false, false, false);
        bVar.b("", "ticketAgeTypeValue", realmFieldType, false, false, false);
        bVar.b("", "ageDivName", realmFieldType, false, false, false);
        bVar.b("", "entitlementId", realmFieldType, false, false, true);
        bVar.b("", "fastPassUseStatusValue", realmFieldType, false, false, true);
        bVar.b("", "nickname", realmFieldType, false, false, false);
        bVar.b("", "qrCode", realmFieldType, false, false, false);
        bVar.b("", "canRedeem", RealmFieldType.BOOLEAN, false, false, true);
        bVar.b("", "seatNumber", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m2, PremierAccessEntitlementV2 premierAccessEntitlementV2, Map<Z, Long> map) {
        if ((premierAccessEntitlementV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessEntitlementV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessEntitlementV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m2.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m2.n1(PremierAccessEntitlementV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m2.Y().h(PremierAccessEntitlementV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessEntitlementV2, Long.valueOf(jCreateRow));
        String ticketNo = premierAccessEntitlementV2.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        }
        String ticketName = premierAccessEntitlementV2.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketName, false);
        }
        String ticketAgeTypeValue = premierAccessEntitlementV2.getTicketAgeTypeValue();
        if (ticketAgeTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketAgeTypeValue, false);
        }
        String ageDivName = premierAccessEntitlementV2.getAgeDivName();
        if (ageDivName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ageDivName, false);
        }
        String entitlementId = premierAccessEntitlementV2.getEntitlementId();
        if (entitlementId != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, entitlementId, false);
        }
        String fastPassUseStatusValue = premierAccessEntitlementV2.getFastPassUseStatusValue();
        if (fastPassUseStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassUseStatusValue, false);
        }
        String nickname = premierAccessEntitlementV2.getNickname();
        if (nickname != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, nickname, false);
        }
        String qrCode = premierAccessEntitlementV2.getQrCode();
        if (qrCode != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, qrCode, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, premierAccessEntitlementV2.getCanRedeem(), false);
        String seatNumber = premierAccessEntitlementV2.getSeatNumber();
        if (seatNumber != null) {
            Table.nativeSetString(nativePtr, aVar.n, jCreateRow, seatNumber, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m2, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m2.n1(PremierAccessEntitlementV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m2.Y().h(PremierAccessEntitlementV2.class);
        while (it.hasNext()) {
            PremierAccessEntitlementV2 premierAccessEntitlementV2 = (PremierAccessEntitlementV2) it.next();
            if (!map.containsKey(premierAccessEntitlementV2)) {
                if ((premierAccessEntitlementV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessEntitlementV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessEntitlementV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m2.getPath())) {
                        map.put(premierAccessEntitlementV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessEntitlementV2, Long.valueOf(jCreateRow));
                String ticketNo = premierAccessEntitlementV2.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                }
                String ticketName = premierAccessEntitlementV2.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketName, false);
                }
                String ticketAgeTypeValue = premierAccessEntitlementV2.getTicketAgeTypeValue();
                if (ticketAgeTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketAgeTypeValue, false);
                }
                String ageDivName = premierAccessEntitlementV2.getAgeDivName();
                if (ageDivName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ageDivName, false);
                }
                String entitlementId = premierAccessEntitlementV2.getEntitlementId();
                if (entitlementId != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, entitlementId, false);
                }
                String fastPassUseStatusValue = premierAccessEntitlementV2.getFastPassUseStatusValue();
                if (fastPassUseStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassUseStatusValue, false);
                }
                String nickname = premierAccessEntitlementV2.getNickname();
                if (nickname != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, nickname, false);
                }
                String qrCode = premierAccessEntitlementV2.getQrCode();
                if (qrCode != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, qrCode, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, premierAccessEntitlementV2.getCanRedeem(), false);
                String seatNumber = premierAccessEntitlementV2.getSeatNumber();
                if (seatNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.n, jCreateRow, seatNumber, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m2, PremierAccessEntitlementV2 premierAccessEntitlementV2, Map<Z, Long> map) {
        if ((premierAccessEntitlementV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessEntitlementV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessEntitlementV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m2.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m2.n1(PremierAccessEntitlementV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m2.Y().h(PremierAccessEntitlementV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessEntitlementV2, Long.valueOf(jCreateRow));
        String ticketNo = premierAccessEntitlementV2.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String ticketName = premierAccessEntitlementV2.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String ticketAgeTypeValue = premierAccessEntitlementV2.getTicketAgeTypeValue();
        if (ticketAgeTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketAgeTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String ageDivName = premierAccessEntitlementV2.getAgeDivName();
        if (ageDivName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ageDivName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String entitlementId = premierAccessEntitlementV2.getEntitlementId();
        if (entitlementId != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, entitlementId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String fastPassUseStatusValue = premierAccessEntitlementV2.getFastPassUseStatusValue();
        if (fastPassUseStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassUseStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String nickname = premierAccessEntitlementV2.getNickname();
        if (nickname != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, nickname, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String qrCode = premierAccessEntitlementV2.getQrCode();
        if (qrCode != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, qrCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, premierAccessEntitlementV2.getCanRedeem(), false);
        String seatNumber = premierAccessEntitlementV2.getSeatNumber();
        if (seatNumber != null) {
            Table.nativeSetString(nativePtr, aVar.n, jCreateRow, seatNumber, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.n, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m2, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m2.n1(PremierAccessEntitlementV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m2.Y().h(PremierAccessEntitlementV2.class);
        while (it.hasNext()) {
            PremierAccessEntitlementV2 premierAccessEntitlementV2 = (PremierAccessEntitlementV2) it.next();
            if (!map.containsKey(premierAccessEntitlementV2)) {
                if ((premierAccessEntitlementV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessEntitlementV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessEntitlementV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m2.getPath())) {
                        map.put(premierAccessEntitlementV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessEntitlementV2, Long.valueOf(jCreateRow));
                String ticketNo = premierAccessEntitlementV2.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String ticketName = premierAccessEntitlementV2.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String ticketAgeTypeValue = premierAccessEntitlementV2.getTicketAgeTypeValue();
                if (ticketAgeTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketAgeTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String ageDivName = premierAccessEntitlementV2.getAgeDivName();
                if (ageDivName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ageDivName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String entitlementId = premierAccessEntitlementV2.getEntitlementId();
                if (entitlementId != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, entitlementId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String fastPassUseStatusValue = premierAccessEntitlementV2.getFastPassUseStatusValue();
                if (fastPassUseStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassUseStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String nickname = premierAccessEntitlementV2.getNickname();
                if (nickname != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, nickname, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                String qrCode = premierAccessEntitlementV2.getQrCode();
                if (qrCode != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, qrCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, premierAccessEntitlementV2.getCanRedeem(), false);
                String seatNumber = premierAccessEntitlementV2.getSeatNumber();
                if (seatNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.n, jCreateRow, seatNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.n, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PremierAccessEntitlementV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccessentitlementv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccessentitlementv2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    public void H(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.l.f().a(this.k.e, str);
            return;
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.k.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    public void I1(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.f);
                return;
            } else {
                this.l.f().a(this.k.f, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.l.e().i();
        return this.l.f().O(this.k.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.l != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.k = (a) dVar.c();
        J<PremierAccessEntitlementV2> j = new J<>(this);
        this.l = j;
        j.m(dVar.e());
        this.l.n(dVar.f());
        this.l.j(dVar.b());
        this.l.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    public void L1(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.h);
                return;
            } else {
                this.l.f().a(this.k.h, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    /* JADX INFO: renamed from: M1 */
    public String getAgeDivName() {
        this.l.e().i();
        return this.l.f().O(this.k.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    public void O1(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.g);
                return;
            } else {
                this.l.f().a(this.k.g, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    /* JADX INFO: renamed from: Q8 */
    public String getSeatNumber() {
        this.l.e().i();
        return this.l.f().O(this.k.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    public void Q9(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.n);
                return;
            } else {
                this.l.f().a(this.k.n, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.n, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.n, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    public void S1(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.k);
                return;
            } else {
                this.l.f().a(this.k.k, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    public void V1(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'entitlementId' to null.");
            }
            this.l.f().a(this.k.i, str);
            return;
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'entitlementId' to null.");
            }
            qVarF.b().O(this.k.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    /* JADX INFO: renamed from: W5 */
    public boolean getCanRedeem() {
        this.l.e().i();
        return this.l.f().D(this.k.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    public void Y1(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.l);
                return;
            } else {
                this.l.f().a(this.k.l, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    /* JADX INFO: renamed from: e2 */
    public String getNickname() {
        this.l.e().i();
        return this.l.f().O(this.k.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    /* JADX INFO: renamed from: e3 */
    public String getFastPassUseStatusValue() {
        this.l.e().i();
        return this.l.f().O(this.k.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    public void f3(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'fastPassUseStatusValue' to null.");
            }
            this.l.f().a(this.k.j, str);
            return;
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'fastPassUseStatusValue' to null.");
            }
            qVarF.b().O(this.k.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    /* JADX INFO: renamed from: g2 */
    public String getQrCode() {
        this.l.e().i();
        return this.l.f().O(this.k.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    /* JADX INFO: renamed from: l2 */
    public String getTicketAgeTypeValue() {
        this.l.e().i();
        return this.l.f().O(this.k.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    /* JADX INFO: renamed from: m2 */
    public String getEntitlementId() {
        this.l.e().i();
        return this.l.f().O(this.k.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    public void o4(boolean z) {
        if (!this.l.g()) {
            this.l.e().i();
            this.l.f().x(this.k.m, z);
        } else if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            qVarF.b().I(this.k.m, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2, io.realm.InterfaceC1566l3
    /* JADX INFO: renamed from: v1 */
    public String getTicketName() {
        this.l.e().i();
        return this.l.f().O(this.k.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.l;
    }
}
