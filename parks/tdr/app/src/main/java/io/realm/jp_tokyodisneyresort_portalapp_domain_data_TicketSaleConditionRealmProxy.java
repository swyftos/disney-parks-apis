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
import jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy extends TicketSaleCondition implements io.realm.internal.o, s4 {
    private static final OsObjectSchemaInfo e = fn();
    private a c;
    private J<TicketSaleCondition> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("TicketSaleCondition");
            this.e = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
            this.f = a("message", "message", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy() {
        this.d.k();
    }

    public static TicketSaleCondition bn(M m, a aVar, TicketSaleCondition ticketSaleCondition, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(ticketSaleCondition);
        if (oVar != null) {
            return (TicketSaleCondition) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(TicketSaleCondition.class), set);
        osObjectBuilder.n1(aVar.e, ticketSaleCondition.getParkTypeValue());
        osObjectBuilder.n1(aVar.f, ticketSaleCondition.getMessage());
        jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketsaleconditionrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(ticketSaleCondition, jp_tokyodisneyresort_portalapp_domain_data_ticketsaleconditionrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_ticketsaleconditionrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketSaleCondition cn(M m, a aVar, TicketSaleCondition ticketSaleCondition, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((ticketSaleCondition instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketSaleCondition)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketSaleCondition;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return ticketSaleCondition;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(ticketSaleCondition);
        return z2 != null ? (TicketSaleCondition) z2 : bn(m, aVar, ticketSaleCondition, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketSaleCondition en(TicketSaleCondition ticketSaleCondition, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        TicketSaleCondition ticketSaleCondition2;
        if (i > i2 || ticketSaleCondition == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(ticketSaleCondition);
        if (aVar == null) {
            ticketSaleCondition2 = new TicketSaleCondition();
            map.put(ticketSaleCondition, new io.realm.internal.o.a<>(i, ticketSaleCondition2));
        } else {
            if (i >= aVar.a) {
                return (TicketSaleCondition) aVar.b;
            }
            TicketSaleCondition ticketSaleCondition3 = (TicketSaleCondition) aVar.b;
            aVar.a = i;
            ticketSaleCondition2 = ticketSaleCondition3;
        }
        ticketSaleCondition2.l(ticketSaleCondition.getParkTypeValue());
        ticketSaleCondition2.j2(ticketSaleCondition.getMessage());
        return ticketSaleCondition2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "TicketSaleCondition", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "parkTypeValue", realmFieldType, false, false, false);
        bVar.b("", "message", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, TicketSaleCondition ticketSaleCondition, Map<Z, Long> map) {
        if ((ticketSaleCondition instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketSaleCondition)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketSaleCondition;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketSaleCondition.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketSaleCondition.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketSaleCondition, Long.valueOf(jCreateRow));
        String parkTypeValue = ticketSaleCondition.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
        }
        String message = ticketSaleCondition.getMessage();
        if (message != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, message, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketSaleCondition.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketSaleCondition.class);
        while (it.hasNext()) {
            TicketSaleCondition ticketSaleCondition = (TicketSaleCondition) it.next();
            if (!map.containsKey(ticketSaleCondition)) {
                if ((ticketSaleCondition instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketSaleCondition)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketSaleCondition;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketSaleCondition, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketSaleCondition, Long.valueOf(jCreateRow));
                String parkTypeValue = ticketSaleCondition.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
                }
                String message = ticketSaleCondition.getMessage();
                if (message != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, message, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, TicketSaleCondition ticketSaleCondition, Map<Z, Long> map) {
        if ((ticketSaleCondition instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketSaleCondition)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketSaleCondition;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketSaleCondition.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketSaleCondition.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketSaleCondition, Long.valueOf(jCreateRow));
        String parkTypeValue = ticketSaleCondition.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String message = ticketSaleCondition.getMessage();
        if (message != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, message, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketSaleCondition.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketSaleCondition.class);
        while (it.hasNext()) {
            TicketSaleCondition ticketSaleCondition = (TicketSaleCondition) it.next();
            if (!map.containsKey(ticketSaleCondition)) {
                if ((ticketSaleCondition instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketSaleCondition)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketSaleCondition;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketSaleCondition, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketSaleCondition, Long.valueOf(jCreateRow));
                String parkTypeValue = ticketSaleCondition.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String message = ticketSaleCondition.getMessage();
                if (message != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, message, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(TicketSaleCondition.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketsaleconditionrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_ticketsaleconditionrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<TicketSaleCondition> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition, io.realm.s4
    /* JADX INFO: renamed from: X1 */
    public String getMessage() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition, io.realm.s4
    public void j2(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition, io.realm.s4
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition, io.realm.s4
    public void l(String str) {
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

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
