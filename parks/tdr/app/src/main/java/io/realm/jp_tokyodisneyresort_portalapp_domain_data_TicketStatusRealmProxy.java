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
import jp.tokyodisneyresort.portalapp.domain.data.TicketStatus;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy extends TicketStatus implements io.realm.internal.o, t4 {
    private static final OsObjectSchemaInfo e = fn();
    private a c;
    private J<TicketStatus> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("TicketStatus");
            this.e = a("encryptTicketNo", "encryptTicketNo", osObjectSchemaInfoB);
            this.f = a("ticketStatus", "ticketStatus", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy() {
        this.d.k();
    }

    public static TicketStatus bn(M m, a aVar, TicketStatus ticketStatus, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(ticketStatus);
        if (oVar != null) {
            return (TicketStatus) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(TicketStatus.class), set);
        osObjectBuilder.n1(aVar.e, ticketStatus.getEncryptTicketNo());
        osObjectBuilder.n1(aVar.f, ticketStatus.getTicketStatus());
        jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketstatusrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(ticketStatus, jp_tokyodisneyresort_portalapp_domain_data_ticketstatusrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_ticketstatusrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketStatus cn(M m, a aVar, TicketStatus ticketStatus, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((ticketStatus instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketStatus)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketStatus;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return ticketStatus;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(ticketStatus);
        return z2 != null ? (TicketStatus) z2 : bn(m, aVar, ticketStatus, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketStatus en(TicketStatus ticketStatus, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        TicketStatus ticketStatus2;
        if (i > i2 || ticketStatus == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(ticketStatus);
        if (aVar == null) {
            ticketStatus2 = new TicketStatus();
            map.put(ticketStatus, new io.realm.internal.o.a<>(i, ticketStatus2));
        } else {
            if (i >= aVar.a) {
                return (TicketStatus) aVar.b;
            }
            TicketStatus ticketStatus3 = (TicketStatus) aVar.b;
            aVar.a = i;
            ticketStatus2 = ticketStatus3;
        }
        ticketStatus2.c1(ticketStatus.getEncryptTicketNo());
        ticketStatus2.P4(ticketStatus.getTicketStatus());
        return ticketStatus2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "TicketStatus", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "encryptTicketNo", realmFieldType, false, false, true);
        bVar.b("", "ticketStatus", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, TicketStatus ticketStatus, Map<Z, Long> map) {
        if ((ticketStatus instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketStatus)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketStatus;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketStatus.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketStatus.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketStatus, Long.valueOf(jCreateRow));
        String encryptTicketNo = ticketStatus.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
        }
        String ticketStatus2 = ticketStatus.getTicketStatus();
        if (ticketStatus2 != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketStatus2, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketStatus.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketStatus.class);
        while (it.hasNext()) {
            TicketStatus ticketStatus = (TicketStatus) it.next();
            if (!map.containsKey(ticketStatus)) {
                if ((ticketStatus instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketStatus)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketStatus;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketStatus, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketStatus, Long.valueOf(jCreateRow));
                String encryptTicketNo = ticketStatus.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
                }
                String ticketStatus2 = ticketStatus.getTicketStatus();
                if (ticketStatus2 != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketStatus2, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, TicketStatus ticketStatus, Map<Z, Long> map) {
        if ((ticketStatus instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketStatus)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketStatus;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketStatus.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketStatus.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketStatus, Long.valueOf(jCreateRow));
        String encryptTicketNo = ticketStatus.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String ticketStatus2 = ticketStatus.getTicketStatus();
        if (ticketStatus2 != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketStatus2, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketStatus.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketStatus.class);
        while (it.hasNext()) {
            TicketStatus ticketStatus = (TicketStatus) it.next();
            if (!map.containsKey(ticketStatus)) {
                if ((ticketStatus instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketStatus)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketStatus;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketStatus, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketStatus, Long.valueOf(jCreateRow));
                String encryptTicketNo = ticketStatus.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String ticketStatus2 = ticketStatus.getTicketStatus();
                if (ticketStatus2 != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketStatus2, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(TicketStatus.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketstatusrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_ticketstatusrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<TicketStatus> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketStatus, io.realm.t4
    /* JADX INFO: renamed from: L5 */
    public String getTicketStatus() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketStatus, io.realm.t4
    public void P4(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketStatus, io.realm.t4
    public void c1(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketStatus, io.realm.t4
    /* JADX INFO: renamed from: l1 */
    public String getEncryptTicketNo() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
