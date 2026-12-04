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
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassSelectionTime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy extends StandbyPassSelectionTime implements io.realm.internal.o, InterfaceC1555j4 {
    private static final OsObjectSchemaInfo f = en();
    private a d;
    private J<StandbyPassSelectionTime> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("StandbyPassSelectionTime");
            this.e = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.f = a("canIssue", "canIssue", osObjectSchemaInfoB);
            this.g = a("nextSelectionTime", "nextSelectionTime", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy() {
        this.e.k();
    }

    public static StandbyPassSelectionTime an(M m, a aVar, StandbyPassSelectionTime standbyPassSelectionTime, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(standbyPassSelectionTime);
        if (oVar != null) {
            return (StandbyPassSelectionTime) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(StandbyPassSelectionTime.class), set);
        osObjectBuilder.n1(aVar.e, standbyPassSelectionTime.getTicketNo());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(standbyPassSelectionTime.getCanIssue()));
        osObjectBuilder.d1(aVar.g, standbyPassSelectionTime.getNextSelectionTime());
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypassselectiontimerealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(standbyPassSelectionTime, jp_tokyodisneyresort_portalapp_domain_data_standbypassselectiontimerealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_data_standbypassselectiontimerealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassSelectionTime bn(M m, a aVar, StandbyPassSelectionTime standbyPassSelectionTime, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((standbyPassSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassSelectionTime)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassSelectionTime;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return standbyPassSelectionTime;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(standbyPassSelectionTime);
        return z2 != null ? (StandbyPassSelectionTime) z2 : an(m, aVar, standbyPassSelectionTime, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassSelectionTime dn(StandbyPassSelectionTime standbyPassSelectionTime, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        StandbyPassSelectionTime standbyPassSelectionTime2;
        if (i > i2 || standbyPassSelectionTime == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(standbyPassSelectionTime);
        if (aVar == null) {
            standbyPassSelectionTime2 = new StandbyPassSelectionTime();
            map.put(standbyPassSelectionTime, new io.realm.internal.o.a<>(i, standbyPassSelectionTime2));
        } else {
            if (i >= aVar.a) {
                return (StandbyPassSelectionTime) aVar.b;
            }
            StandbyPassSelectionTime standbyPassSelectionTime3 = (StandbyPassSelectionTime) aVar.b;
            aVar.a = i;
            standbyPassSelectionTime2 = standbyPassSelectionTime3;
        }
        standbyPassSelectionTime2.H(standbyPassSelectionTime.getTicketNo());
        standbyPassSelectionTime2.r5(standbyPassSelectionTime.getCanIssue());
        standbyPassSelectionTime2.P2(standbyPassSelectionTime.getNextSelectionTime());
        return standbyPassSelectionTime2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "StandbyPassSelectionTime", false, 3, 0);
        bVar.b("", "ticketNo", RealmFieldType.STRING, false, false, true);
        bVar.b("", "canIssue", RealmFieldType.BOOLEAN, false, false, true);
        bVar.b("", "nextSelectionTime", RealmFieldType.DATE, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, StandbyPassSelectionTime standbyPassSelectionTime, Map<Z, Long> map) {
        if ((standbyPassSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassSelectionTime)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassSelectionTime;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassSelectionTime.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassSelectionTime, Long.valueOf(jCreateRow));
        String ticketNo = standbyPassSelectionTime.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, standbyPassSelectionTime.getCanIssue(), false);
        Date nextSelectionTime = standbyPassSelectionTime.getNextSelectionTime();
        if (nextSelectionTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, nextSelectionTime.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassSelectionTime.class);
        while (it.hasNext()) {
            StandbyPassSelectionTime standbyPassSelectionTime = (StandbyPassSelectionTime) it.next();
            if (!map.containsKey(standbyPassSelectionTime)) {
                if ((standbyPassSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassSelectionTime)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassSelectionTime;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassSelectionTime, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassSelectionTime, Long.valueOf(jCreateRow));
                String ticketNo = standbyPassSelectionTime.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, standbyPassSelectionTime.getCanIssue(), false);
                Date nextSelectionTime = standbyPassSelectionTime.getNextSelectionTime();
                if (nextSelectionTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, nextSelectionTime.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, StandbyPassSelectionTime standbyPassSelectionTime, Map<Z, Long> map) {
        if ((standbyPassSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassSelectionTime)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassSelectionTime;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassSelectionTime.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassSelectionTime, Long.valueOf(jCreateRow));
        String ticketNo = standbyPassSelectionTime.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, standbyPassSelectionTime.getCanIssue(), false);
        Date nextSelectionTime = standbyPassSelectionTime.getNextSelectionTime();
        if (nextSelectionTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, nextSelectionTime.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassSelectionTime.class);
        while (it.hasNext()) {
            StandbyPassSelectionTime standbyPassSelectionTime = (StandbyPassSelectionTime) it.next();
            if (!map.containsKey(standbyPassSelectionTime)) {
                if ((standbyPassSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassSelectionTime)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassSelectionTime;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassSelectionTime, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassSelectionTime, Long.valueOf(jCreateRow));
                String ticketNo = standbyPassSelectionTime.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, standbyPassSelectionTime.getCanIssue(), false);
                Date nextSelectionTime = standbyPassSelectionTime.getNextSelectionTime();
                if (nextSelectionTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, nextSelectionTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(StandbyPassSelectionTime.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypassselectiontimerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_standbypassselectiontimerealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassSelectionTime, io.realm.InterfaceC1555j4
    public void H(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.e.f().a(this.d.e, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.d.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassSelectionTime, io.realm.InterfaceC1555j4
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<StandbyPassSelectionTime> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassSelectionTime, io.realm.InterfaceC1555j4
    public void P2(Date date) {
        if (!this.e.g()) {
            this.e.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nextSelectionTime' to null.");
            }
            this.e.f().t(this.d.g, date);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nextSelectionTime' to null.");
            }
            qVarF.b().J(this.d.g, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassSelectionTime, io.realm.InterfaceC1555j4
    /* JADX INFO: renamed from: j6 */
    public boolean getCanIssue() {
        this.e.e().i();
        return this.e.f().D(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassSelectionTime, io.realm.InterfaceC1555j4
    public void r5(boolean z) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().x(this.d.f, z);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().I(this.d.f, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassSelectionTime, io.realm.InterfaceC1555j4
    /* JADX INFO: renamed from: x2 */
    public Date getNextSelectionTime() {
        this.e.e().i();
        return this.e.f().H(this.d.g);
    }
}
