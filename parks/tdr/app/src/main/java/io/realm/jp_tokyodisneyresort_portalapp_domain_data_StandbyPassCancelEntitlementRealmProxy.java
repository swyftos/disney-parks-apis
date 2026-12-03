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
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCancelEntitlement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy extends StandbyPassCancelEntitlement implements io.realm.internal.o, InterfaceC1512f4 {
    private static final OsObjectSchemaInfo e = dn();
    private a c;
    private J<StandbyPassCancelEntitlement> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("StandbyPassCancelEntitlement");
            this.e = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.f = a("entitlementId", "entitlementId", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy() {
        this.d.k();
    }

    public static StandbyPassCancelEntitlement Zm(M m, a aVar, StandbyPassCancelEntitlement standbyPassCancelEntitlement, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(standbyPassCancelEntitlement);
        if (oVar != null) {
            return (StandbyPassCancelEntitlement) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(StandbyPassCancelEntitlement.class), set);
        osObjectBuilder.n1(aVar.e, standbyPassCancelEntitlement.getTicketNo());
        osObjectBuilder.n1(aVar.f, standbyPassCancelEntitlement.getEntitlementId());
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypasscancelentitlementrealmproxyJn = jn(m, osObjectBuilder.o1());
        map.put(standbyPassCancelEntitlement, jp_tokyodisneyresort_portalapp_domain_data_standbypasscancelentitlementrealmproxyJn);
        return jp_tokyodisneyresort_portalapp_domain_data_standbypasscancelentitlementrealmproxyJn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassCancelEntitlement an(M m, a aVar, StandbyPassCancelEntitlement standbyPassCancelEntitlement, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((standbyPassCancelEntitlement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassCancelEntitlement)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassCancelEntitlement;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return standbyPassCancelEntitlement;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(standbyPassCancelEntitlement);
        return z2 != null ? (StandbyPassCancelEntitlement) z2 : Zm(m, aVar, standbyPassCancelEntitlement, z, map, set);
    }

    public static a bn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassCancelEntitlement cn(StandbyPassCancelEntitlement standbyPassCancelEntitlement, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        StandbyPassCancelEntitlement standbyPassCancelEntitlement2;
        if (i > i2 || standbyPassCancelEntitlement == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(standbyPassCancelEntitlement);
        if (aVar == null) {
            standbyPassCancelEntitlement2 = new StandbyPassCancelEntitlement();
            map.put(standbyPassCancelEntitlement, new io.realm.internal.o.a<>(i, standbyPassCancelEntitlement2));
        } else {
            if (i >= aVar.a) {
                return (StandbyPassCancelEntitlement) aVar.b;
            }
            StandbyPassCancelEntitlement standbyPassCancelEntitlement3 = (StandbyPassCancelEntitlement) aVar.b;
            aVar.a = i;
            standbyPassCancelEntitlement2 = standbyPassCancelEntitlement3;
        }
        standbyPassCancelEntitlement2.H(standbyPassCancelEntitlement.getTicketNo());
        standbyPassCancelEntitlement2.V1(standbyPassCancelEntitlement.getEntitlementId());
        return standbyPassCancelEntitlement2;
    }

    private static OsObjectSchemaInfo dn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "StandbyPassCancelEntitlement", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "ticketNo", realmFieldType, false, false, true);
        bVar.b("", "entitlementId", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo en() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long fn(M m, StandbyPassCancelEntitlement standbyPassCancelEntitlement, Map<Z, Long> map) {
        if ((standbyPassCancelEntitlement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassCancelEntitlement)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassCancelEntitlement;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassCancelEntitlement.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassCancelEntitlement.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassCancelEntitlement, Long.valueOf(jCreateRow));
        String ticketNo = standbyPassCancelEntitlement.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        }
        String entitlementId = standbyPassCancelEntitlement.getEntitlementId();
        if (entitlementId != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, entitlementId, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void gn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassCancelEntitlement.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassCancelEntitlement.class);
        while (it.hasNext()) {
            StandbyPassCancelEntitlement standbyPassCancelEntitlement = (StandbyPassCancelEntitlement) it.next();
            if (!map.containsKey(standbyPassCancelEntitlement)) {
                if ((standbyPassCancelEntitlement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassCancelEntitlement)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassCancelEntitlement;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassCancelEntitlement, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassCancelEntitlement, Long.valueOf(jCreateRow));
                String ticketNo = standbyPassCancelEntitlement.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                }
                String entitlementId = standbyPassCancelEntitlement.getEntitlementId();
                if (entitlementId != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, entitlementId, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, StandbyPassCancelEntitlement standbyPassCancelEntitlement, Map<Z, Long> map) {
        if ((standbyPassCancelEntitlement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassCancelEntitlement)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassCancelEntitlement;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassCancelEntitlement.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassCancelEntitlement.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassCancelEntitlement, Long.valueOf(jCreateRow));
        String ticketNo = standbyPassCancelEntitlement.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String entitlementId = standbyPassCancelEntitlement.getEntitlementId();
        if (entitlementId != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, entitlementId, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassCancelEntitlement.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassCancelEntitlement.class);
        while (it.hasNext()) {
            StandbyPassCancelEntitlement standbyPassCancelEntitlement = (StandbyPassCancelEntitlement) it.next();
            if (!map.containsKey(standbyPassCancelEntitlement)) {
                if ((standbyPassCancelEntitlement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassCancelEntitlement)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassCancelEntitlement;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassCancelEntitlement, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassCancelEntitlement, Long.valueOf(jCreateRow));
                String ticketNo = standbyPassCancelEntitlement.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String entitlementId = standbyPassCancelEntitlement.getEntitlementId();
                if (entitlementId != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, entitlementId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy jn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(StandbyPassCancelEntitlement.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypasscancelentitlementrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCancelEntitlementRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_standbypasscancelentitlementrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCancelEntitlement, io.realm.InterfaceC1512f4
    public void H(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCancelEntitlement, io.realm.InterfaceC1512f4
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<StandbyPassCancelEntitlement> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCancelEntitlement, io.realm.InterfaceC1512f4
    public void V1(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'entitlementId' to null.");
            }
            this.d.f().a(this.c.f, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'entitlementId' to null.");
            }
            qVarF.b().O(this.c.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCancelEntitlement, io.realm.InterfaceC1512f4
    /* JADX INFO: renamed from: m2 */
    public String getEntitlementId() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
