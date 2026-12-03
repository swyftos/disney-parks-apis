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
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy extends PremierAccessSelectionTime implements io.realm.internal.o, InterfaceC1590p3 {
    private static final OsObjectSchemaInfo g = jn();
    private a e;
    private J<PremierAccessSelectionTime> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PremierAccessSelectionTime");
            this.e = a("facilityCategoryValue", "facilityCategoryValue", osObjectSchemaInfoB);
            this.f = a("purchasable", "purchasable", osObjectSchemaInfoB);
            this.g = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.h = a("nextSelectionTime", "nextSelectionTime", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy() {
        this.f.k();
    }

    public static PremierAccessSelectionTime fn(M m, a aVar, PremierAccessSelectionTime premierAccessSelectionTime, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(premierAccessSelectionTime);
        if (oVar != null) {
            return (PremierAccessSelectionTime) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PremierAccessSelectionTime.class), set);
        osObjectBuilder.n1(aVar.e, premierAccessSelectionTime.getFacilityCategoryValue());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(premierAccessSelectionTime.getPurchasable()));
        osObjectBuilder.n1(aVar.g, premierAccessSelectionTime.getTicketNo());
        osObjectBuilder.d1(aVar.h, premierAccessSelectionTime.getNextSelectionTime());
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccessselectiontimerealmproxyPn = pn(m, osObjectBuilder.o1());
        map.put(premierAccessSelectionTime, jp_tokyodisneyresort_portalapp_domain_data_premieraccessselectiontimerealmproxyPn);
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccessselectiontimerealmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessSelectionTime gn(M m, a aVar, PremierAccessSelectionTime premierAccessSelectionTime, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((premierAccessSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessSelectionTime)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessSelectionTime;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return premierAccessSelectionTime;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(premierAccessSelectionTime);
        return z2 != null ? (PremierAccessSelectionTime) z2 : fn(m, aVar, premierAccessSelectionTime, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessSelectionTime in(PremierAccessSelectionTime premierAccessSelectionTime, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PremierAccessSelectionTime premierAccessSelectionTime2;
        if (i > i2 || premierAccessSelectionTime == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(premierAccessSelectionTime);
        if (aVar == null) {
            premierAccessSelectionTime2 = new PremierAccessSelectionTime();
            map.put(premierAccessSelectionTime, new io.realm.internal.o.a<>(i, premierAccessSelectionTime2));
        } else {
            if (i >= aVar.a) {
                return (PremierAccessSelectionTime) aVar.b;
            }
            PremierAccessSelectionTime premierAccessSelectionTime3 = (PremierAccessSelectionTime) aVar.b;
            aVar.a = i;
            premierAccessSelectionTime2 = premierAccessSelectionTime3;
        }
        premierAccessSelectionTime2.V0(premierAccessSelectionTime.getFacilityCategoryValue());
        premierAccessSelectionTime2.tl(premierAccessSelectionTime.getPurchasable());
        premierAccessSelectionTime2.H(premierAccessSelectionTime.getTicketNo());
        premierAccessSelectionTime2.P2(premierAccessSelectionTime.getNextSelectionTime());
        return premierAccessSelectionTime2;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PremierAccessSelectionTime", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "facilityCategoryValue", realmFieldType, false, false, true);
        bVar.b("", "purchasable", RealmFieldType.BOOLEAN, false, false, true);
        bVar.b("", "ticketNo", realmFieldType, false, false, true);
        bVar.b("", "nextSelectionTime", RealmFieldType.DATE, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo kn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, PremierAccessSelectionTime premierAccessSelectionTime, Map<Z, Long> map) {
        if ((premierAccessSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessSelectionTime)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessSelectionTime;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessSelectionTime.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessSelectionTime, Long.valueOf(jCreateRow));
        String facilityCategoryValue = premierAccessSelectionTime.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, premierAccessSelectionTime.getPurchasable(), false);
        String ticketNo = premierAccessSelectionTime.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketNo, false);
        }
        Date nextSelectionTime = premierAccessSelectionTime.getNextSelectionTime();
        if (nextSelectionTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, nextSelectionTime.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PremierAccessSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessSelectionTime.class);
        while (it.hasNext()) {
            PremierAccessSelectionTime premierAccessSelectionTime = (PremierAccessSelectionTime) it.next();
            if (!map.containsKey(premierAccessSelectionTime)) {
                if ((premierAccessSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessSelectionTime)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessSelectionTime;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessSelectionTime, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessSelectionTime, Long.valueOf(jCreateRow));
                String facilityCategoryValue = premierAccessSelectionTime.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, premierAccessSelectionTime.getPurchasable(), false);
                String ticketNo = premierAccessSelectionTime.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketNo, false);
                }
                Date nextSelectionTime = premierAccessSelectionTime.getNextSelectionTime();
                if (nextSelectionTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, nextSelectionTime.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, PremierAccessSelectionTime premierAccessSelectionTime, Map<Z, Long> map) {
        if ((premierAccessSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessSelectionTime)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessSelectionTime;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessSelectionTime.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessSelectionTime, Long.valueOf(jCreateRow));
        String facilityCategoryValue = premierAccessSelectionTime.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, premierAccessSelectionTime.getPurchasable(), false);
        String ticketNo = premierAccessSelectionTime.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Date nextSelectionTime = premierAccessSelectionTime.getNextSelectionTime();
        if (nextSelectionTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, nextSelectionTime.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PremierAccessSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessSelectionTime.class);
        while (it.hasNext()) {
            PremierAccessSelectionTime premierAccessSelectionTime = (PremierAccessSelectionTime) it.next();
            if (!map.containsKey(premierAccessSelectionTime)) {
                if ((premierAccessSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessSelectionTime)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessSelectionTime;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessSelectionTime, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessSelectionTime, Long.valueOf(jCreateRow));
                String facilityCategoryValue = premierAccessSelectionTime.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, premierAccessSelectionTime.getPurchasable(), false);
                String ticketNo = premierAccessSelectionTime.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Date nextSelectionTime = premierAccessSelectionTime.getNextSelectionTime();
                if (nextSelectionTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, nextSelectionTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PremierAccessSelectionTime.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccessselectiontimerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccessselectiontimerealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime, io.realm.InterfaceC1590p3
    public void H(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.f.f().a(this.e.g, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.e.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime, io.realm.InterfaceC1590p3
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<PremierAccessSelectionTime> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime, io.realm.InterfaceC1590p3
    public void P2(Date date) {
        if (!this.f.g()) {
            this.f.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nextSelectionTime' to null.");
            }
            this.f.f().t(this.e.h, date);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nextSelectionTime' to null.");
            }
            qVarF.b().J(this.e.h, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime, io.realm.InterfaceC1590p3
    /* JADX INFO: renamed from: U0 */
    public String getFacilityCategoryValue() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime, io.realm.InterfaceC1590p3
    public void V0(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCategoryValue' to null.");
            }
            this.f.f().a(this.e.e, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCategoryValue' to null.");
            }
            qVarF.b().O(this.e.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime, io.realm.InterfaceC1590p3
    /* JADX INFO: renamed from: il */
    public boolean getPurchasable() {
        this.f.e().i();
        return this.f.f().D(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime, io.realm.InterfaceC1590p3
    public void tl(boolean z) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().x(this.e.f, z);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().I(this.e.f, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime, io.realm.InterfaceC1590p3
    /* JADX INFO: renamed from: x2 */
    public Date getNextSelectionTime() {
        this.f.e().i();
        return this.f.f().H(this.e.h);
    }
}
