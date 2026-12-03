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
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassCancelEntitlement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy extends PriorityPassCancelEntitlement implements io.realm.internal.o, InterfaceC1595q3 {
    private static final OsObjectSchemaInfo e = dn();
    private a c;
    private J<PriorityPassCancelEntitlement> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PriorityPassCancelEntitlement");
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

    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy() {
        this.d.k();
    }

    public static PriorityPassCancelEntitlement Zm(M m, a aVar, PriorityPassCancelEntitlement priorityPassCancelEntitlement, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(priorityPassCancelEntitlement);
        if (oVar != null) {
            return (PriorityPassCancelEntitlement) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PriorityPassCancelEntitlement.class), set);
        osObjectBuilder.n1(aVar.e, priorityPassCancelEntitlement.getTicketNo());
        osObjectBuilder.n1(aVar.f, priorityPassCancelEntitlement.getEntitlementId());
        jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy jp_tokyodisneyresort_portalapp_domain_data_prioritypasscancelentitlementrealmproxyJn = jn(m, osObjectBuilder.o1());
        map.put(priorityPassCancelEntitlement, jp_tokyodisneyresort_portalapp_domain_data_prioritypasscancelentitlementrealmproxyJn);
        return jp_tokyodisneyresort_portalapp_domain_data_prioritypasscancelentitlementrealmproxyJn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassCancelEntitlement an(M m, a aVar, PriorityPassCancelEntitlement priorityPassCancelEntitlement, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((priorityPassCancelEntitlement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassCancelEntitlement)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassCancelEntitlement;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return priorityPassCancelEntitlement;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(priorityPassCancelEntitlement);
        return z2 != null ? (PriorityPassCancelEntitlement) z2 : Zm(m, aVar, priorityPassCancelEntitlement, z, map, set);
    }

    public static a bn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassCancelEntitlement cn(PriorityPassCancelEntitlement priorityPassCancelEntitlement, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PriorityPassCancelEntitlement priorityPassCancelEntitlement2;
        if (i > i2 || priorityPassCancelEntitlement == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(priorityPassCancelEntitlement);
        if (aVar == null) {
            priorityPassCancelEntitlement2 = new PriorityPassCancelEntitlement();
            map.put(priorityPassCancelEntitlement, new io.realm.internal.o.a<>(i, priorityPassCancelEntitlement2));
        } else {
            if (i >= aVar.a) {
                return (PriorityPassCancelEntitlement) aVar.b;
            }
            PriorityPassCancelEntitlement priorityPassCancelEntitlement3 = (PriorityPassCancelEntitlement) aVar.b;
            aVar.a = i;
            priorityPassCancelEntitlement2 = priorityPassCancelEntitlement3;
        }
        priorityPassCancelEntitlement2.H(priorityPassCancelEntitlement.getTicketNo());
        priorityPassCancelEntitlement2.V1(priorityPassCancelEntitlement.getEntitlementId());
        return priorityPassCancelEntitlement2;
    }

    private static OsObjectSchemaInfo dn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PriorityPassCancelEntitlement", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "ticketNo", realmFieldType, false, false, false);
        bVar.b("", "entitlementId", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo en() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long fn(M m, PriorityPassCancelEntitlement priorityPassCancelEntitlement, Map<Z, Long> map) {
        if ((priorityPassCancelEntitlement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassCancelEntitlement)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassCancelEntitlement;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassCancelEntitlement.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassCancelEntitlement.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassCancelEntitlement, Long.valueOf(jCreateRow));
        String ticketNo = priorityPassCancelEntitlement.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        }
        String entitlementId = priorityPassCancelEntitlement.getEntitlementId();
        if (entitlementId != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, entitlementId, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void gn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassCancelEntitlement.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassCancelEntitlement.class);
        while (it.hasNext()) {
            PriorityPassCancelEntitlement priorityPassCancelEntitlement = (PriorityPassCancelEntitlement) it.next();
            if (!map.containsKey(priorityPassCancelEntitlement)) {
                if ((priorityPassCancelEntitlement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassCancelEntitlement)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassCancelEntitlement;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassCancelEntitlement, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassCancelEntitlement, Long.valueOf(jCreateRow));
                String ticketNo = priorityPassCancelEntitlement.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                }
                String entitlementId = priorityPassCancelEntitlement.getEntitlementId();
                if (entitlementId != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, entitlementId, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, PriorityPassCancelEntitlement priorityPassCancelEntitlement, Map<Z, Long> map) {
        if ((priorityPassCancelEntitlement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassCancelEntitlement)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassCancelEntitlement;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassCancelEntitlement.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassCancelEntitlement.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassCancelEntitlement, Long.valueOf(jCreateRow));
        String ticketNo = priorityPassCancelEntitlement.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String entitlementId = priorityPassCancelEntitlement.getEntitlementId();
        if (entitlementId != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, entitlementId, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassCancelEntitlement.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassCancelEntitlement.class);
        while (it.hasNext()) {
            PriorityPassCancelEntitlement priorityPassCancelEntitlement = (PriorityPassCancelEntitlement) it.next();
            if (!map.containsKey(priorityPassCancelEntitlement)) {
                if ((priorityPassCancelEntitlement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassCancelEntitlement)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassCancelEntitlement;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassCancelEntitlement, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassCancelEntitlement, Long.valueOf(jCreateRow));
                String ticketNo = priorityPassCancelEntitlement.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String entitlementId = priorityPassCancelEntitlement.getEntitlementId();
                if (entitlementId != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, entitlementId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy jn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PriorityPassCancelEntitlement.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy jp_tokyodisneyresort_portalapp_domain_data_prioritypasscancelentitlementrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PriorityPassCancelEntitlementRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_prioritypasscancelentitlementrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassCancelEntitlement, io.realm.InterfaceC1595q3
    public void H(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                this.d.f().n(this.c.e);
                return;
            } else {
                this.d.f().a(this.c.e, str);
                return;
            }
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                qVarF.b().N(this.c.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.c.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassCancelEntitlement, io.realm.InterfaceC1595q3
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
        J<PriorityPassCancelEntitlement> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassCancelEntitlement, io.realm.InterfaceC1595q3
    public void V1(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                this.d.f().n(this.c.f);
                return;
            } else {
                this.d.f().a(this.c.f, str);
                return;
            }
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                qVarF.b().N(this.c.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.c.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassCancelEntitlement, io.realm.InterfaceC1595q3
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
