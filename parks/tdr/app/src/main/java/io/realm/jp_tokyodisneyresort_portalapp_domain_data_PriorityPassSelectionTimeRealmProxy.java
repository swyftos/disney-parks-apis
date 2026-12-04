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
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy extends PriorityPassSelectionTime implements io.realm.internal.o, InterfaceC1614u3 {
    private static final OsObjectSchemaInfo h = ln();
    private a f;
    private J<PriorityPassSelectionTime> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PriorityPassSelectionTime");
            this.e = a("canIssue", "canIssue", osObjectSchemaInfoB);
            this.f = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.g = a("nextSelectionTime", "nextSelectionTime", osObjectSchemaInfoB);
            this.h = a("hasSelectedTdl", "hasSelectedTdl", osObjectSchemaInfoB);
            this.i = a("hasSelectedTds", "hasSelectedTds", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy() {
        this.g.k();
    }

    public static PriorityPassSelectionTime hn(M m, a aVar, PriorityPassSelectionTime priorityPassSelectionTime, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(priorityPassSelectionTime);
        if (oVar != null) {
            return (PriorityPassSelectionTime) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PriorityPassSelectionTime.class), set);
        osObjectBuilder.b1(aVar.e, Boolean.valueOf(priorityPassSelectionTime.getCanIssue()));
        osObjectBuilder.n1(aVar.f, priorityPassSelectionTime.getTicketNo());
        osObjectBuilder.d1(aVar.g, priorityPassSelectionTime.getNextSelectionTime());
        osObjectBuilder.b1(aVar.h, Boolean.valueOf(priorityPassSelectionTime.getHasSelectedTdl()));
        osObjectBuilder.b1(aVar.i, Boolean.valueOf(priorityPassSelectionTime.getHasSelectedTds()));
        jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_prioritypassselectiontimerealmproxyRn = rn(m, osObjectBuilder.o1());
        map.put(priorityPassSelectionTime, jp_tokyodisneyresort_portalapp_domain_data_prioritypassselectiontimerealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_prioritypassselectiontimerealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassSelectionTime in(M m, a aVar, PriorityPassSelectionTime priorityPassSelectionTime, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((priorityPassSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassSelectionTime)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassSelectionTime;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return priorityPassSelectionTime;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(priorityPassSelectionTime);
        return z2 != null ? (PriorityPassSelectionTime) z2 : hn(m, aVar, priorityPassSelectionTime, z, map, set);
    }

    public static a jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassSelectionTime kn(PriorityPassSelectionTime priorityPassSelectionTime, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PriorityPassSelectionTime priorityPassSelectionTime2;
        if (i > i2 || priorityPassSelectionTime == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(priorityPassSelectionTime);
        if (aVar == null) {
            priorityPassSelectionTime2 = new PriorityPassSelectionTime();
            map.put(priorityPassSelectionTime, new io.realm.internal.o.a<>(i, priorityPassSelectionTime2));
        } else {
            if (i >= aVar.a) {
                return (PriorityPassSelectionTime) aVar.b;
            }
            PriorityPassSelectionTime priorityPassSelectionTime3 = (PriorityPassSelectionTime) aVar.b;
            aVar.a = i;
            priorityPassSelectionTime2 = priorityPassSelectionTime3;
        }
        priorityPassSelectionTime2.r5(priorityPassSelectionTime.getCanIssue());
        priorityPassSelectionTime2.H(priorityPassSelectionTime.getTicketNo());
        priorityPassSelectionTime2.P2(priorityPassSelectionTime.getNextSelectionTime());
        priorityPassSelectionTime2.U8(priorityPassSelectionTime.getHasSelectedTdl());
        priorityPassSelectionTime2.wj(priorityPassSelectionTime.getHasSelectedTds());
        return priorityPassSelectionTime2;
    }

    private static OsObjectSchemaInfo ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PriorityPassSelectionTime", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.BOOLEAN;
        bVar.b("", "canIssue", realmFieldType, false, false, true);
        bVar.b("", "ticketNo", RealmFieldType.STRING, false, false, true);
        bVar.b("", "nextSelectionTime", RealmFieldType.DATE, false, false, true);
        bVar.b("", "hasSelectedTdl", realmFieldType, false, false, true);
        bVar.b("", "hasSelectedTds", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo mn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, PriorityPassSelectionTime priorityPassSelectionTime, Map<Z, Long> map) {
        if ((priorityPassSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassSelectionTime)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassSelectionTime;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassSelectionTime.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassSelectionTime, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, priorityPassSelectionTime.getCanIssue(), false);
        String ticketNo = priorityPassSelectionTime.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketNo, false);
        }
        Date nextSelectionTime = priorityPassSelectionTime.getNextSelectionTime();
        if (nextSelectionTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, nextSelectionTime.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, priorityPassSelectionTime.getHasSelectedTdl(), false);
        Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, priorityPassSelectionTime.getHasSelectedTds(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassSelectionTime.class);
        while (it.hasNext()) {
            PriorityPassSelectionTime priorityPassSelectionTime = (PriorityPassSelectionTime) it.next();
            if (!map.containsKey(priorityPassSelectionTime)) {
                if ((priorityPassSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassSelectionTime)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassSelectionTime;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassSelectionTime, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassSelectionTime, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, priorityPassSelectionTime.getCanIssue(), false);
                String ticketNo = priorityPassSelectionTime.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketNo, false);
                }
                Date nextSelectionTime = priorityPassSelectionTime.getNextSelectionTime();
                if (nextSelectionTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, nextSelectionTime.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, priorityPassSelectionTime.getHasSelectedTdl(), false);
                Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, priorityPassSelectionTime.getHasSelectedTds(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, PriorityPassSelectionTime priorityPassSelectionTime, Map<Z, Long> map) {
        if ((priorityPassSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassSelectionTime)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassSelectionTime;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassSelectionTime.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassSelectionTime, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, priorityPassSelectionTime.getCanIssue(), false);
        String ticketNo = priorityPassSelectionTime.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Date nextSelectionTime = priorityPassSelectionTime.getNextSelectionTime();
        if (nextSelectionTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, nextSelectionTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, priorityPassSelectionTime.getHasSelectedTdl(), false);
        Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, priorityPassSelectionTime.getHasSelectedTds(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassSelectionTime.class);
        while (it.hasNext()) {
            PriorityPassSelectionTime priorityPassSelectionTime = (PriorityPassSelectionTime) it.next();
            if (!map.containsKey(priorityPassSelectionTime)) {
                if ((priorityPassSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassSelectionTime)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassSelectionTime;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassSelectionTime, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassSelectionTime, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, priorityPassSelectionTime.getCanIssue(), false);
                String ticketNo = priorityPassSelectionTime.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Date nextSelectionTime = priorityPassSelectionTime.getNextSelectionTime();
                if (nextSelectionTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, nextSelectionTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, priorityPassSelectionTime.getHasSelectedTdl(), false);
                Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, priorityPassSelectionTime.getHasSelectedTds(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy rn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PriorityPassSelectionTime.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_prioritypassselectiontimerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_prioritypassselectiontimerealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime, io.realm.InterfaceC1614u3
    /* JADX INFO: renamed from: Fi */
    public boolean getHasSelectedTds() {
        this.g.e().i();
        return this.g.f().D(this.f.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime, io.realm.InterfaceC1614u3
    public void H(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.g.f().a(this.f.f, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.f.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime, io.realm.InterfaceC1614u3
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<PriorityPassSelectionTime> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime, io.realm.InterfaceC1614u3
    public void P2(Date date) {
        if (!this.g.g()) {
            this.g.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nextSelectionTime' to null.");
            }
            this.g.f().t(this.f.g, date);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nextSelectionTime' to null.");
            }
            qVarF.b().J(this.f.g, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime, io.realm.InterfaceC1614u3
    /* JADX INFO: renamed from: R8 */
    public boolean getHasSelectedTdl() {
        this.g.e().i();
        return this.g.f().D(this.f.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime, io.realm.InterfaceC1614u3
    public void U8(boolean z) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().x(this.f.h, z);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().I(this.f.h, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime, io.realm.InterfaceC1614u3
    /* JADX INFO: renamed from: j6 */
    public boolean getCanIssue() {
        this.g.e().i();
        return this.g.f().D(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime, io.realm.InterfaceC1614u3
    public void r5(boolean z) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().x(this.f.e, z);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().I(this.f.e, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime, io.realm.InterfaceC1614u3
    public void wj(boolean z) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().x(this.f.i, z);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().I(this.f.i, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime, io.realm.InterfaceC1614u3
    /* JADX INFO: renamed from: x2 */
    public Date getNextSelectionTime() {
        this.g.e().i();
        return this.g.f().H(this.f.g);
    }
}
