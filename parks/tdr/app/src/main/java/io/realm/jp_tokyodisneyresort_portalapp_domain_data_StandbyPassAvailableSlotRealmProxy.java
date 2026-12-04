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
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableSlot;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy extends StandbyPassAvailableSlot implements io.realm.internal.o, InterfaceC1506e4 {
    private static final OsObjectSchemaInfo e = fn();
    private a c;
    private J<StandbyPassAvailableSlot> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("StandbyPassAvailableSlot");
            this.e = a("startAt", "startAt", osObjectSchemaInfoB);
            this.f = a("endAt", "endAt", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy() {
        this.d.k();
    }

    public static StandbyPassAvailableSlot bn(M m, a aVar, StandbyPassAvailableSlot standbyPassAvailableSlot, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(standbyPassAvailableSlot);
        if (oVar != null) {
            return (StandbyPassAvailableSlot) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(StandbyPassAvailableSlot.class), set);
        osObjectBuilder.d1(aVar.e, standbyPassAvailableSlot.getStartAt());
        osObjectBuilder.d1(aVar.f, standbyPassAvailableSlot.getEndAt());
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypassavailableslotrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(standbyPassAvailableSlot, jp_tokyodisneyresort_portalapp_domain_data_standbypassavailableslotrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_standbypassavailableslotrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassAvailableSlot cn(M m, a aVar, StandbyPassAvailableSlot standbyPassAvailableSlot, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((standbyPassAvailableSlot instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassAvailableSlot)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassAvailableSlot;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return standbyPassAvailableSlot;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(standbyPassAvailableSlot);
        return z2 != null ? (StandbyPassAvailableSlot) z2 : bn(m, aVar, standbyPassAvailableSlot, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassAvailableSlot en(StandbyPassAvailableSlot standbyPassAvailableSlot, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        StandbyPassAvailableSlot standbyPassAvailableSlot2;
        if (i > i2 || standbyPassAvailableSlot == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(standbyPassAvailableSlot);
        if (aVar == null) {
            standbyPassAvailableSlot2 = new StandbyPassAvailableSlot();
            map.put(standbyPassAvailableSlot, new io.realm.internal.o.a<>(i, standbyPassAvailableSlot2));
        } else {
            if (i >= aVar.a) {
                return (StandbyPassAvailableSlot) aVar.b;
            }
            StandbyPassAvailableSlot standbyPassAvailableSlot3 = (StandbyPassAvailableSlot) aVar.b;
            aVar.a = i;
            standbyPassAvailableSlot2 = standbyPassAvailableSlot3;
        }
        standbyPassAvailableSlot2.B(standbyPassAvailableSlot.getStartAt());
        standbyPassAvailableSlot2.E(standbyPassAvailableSlot.getEndAt());
        return standbyPassAvailableSlot2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "StandbyPassAvailableSlot", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.DATE;
        bVar.b("", "startAt", realmFieldType, false, false, true);
        bVar.b("", "endAt", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, StandbyPassAvailableSlot standbyPassAvailableSlot, Map<Z, Long> map) {
        if ((standbyPassAvailableSlot instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassAvailableSlot)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassAvailableSlot;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassAvailableSlot.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassAvailableSlot.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassAvailableSlot, Long.valueOf(jCreateRow));
        Date startAt = standbyPassAvailableSlot.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = standbyPassAvailableSlot.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassAvailableSlot.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassAvailableSlot.class);
        while (it.hasNext()) {
            StandbyPassAvailableSlot standbyPassAvailableSlot = (StandbyPassAvailableSlot) it.next();
            if (!map.containsKey(standbyPassAvailableSlot)) {
                if ((standbyPassAvailableSlot instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassAvailableSlot)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassAvailableSlot;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassAvailableSlot, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassAvailableSlot, Long.valueOf(jCreateRow));
                Date startAt = standbyPassAvailableSlot.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = standbyPassAvailableSlot.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, StandbyPassAvailableSlot standbyPassAvailableSlot, Map<Z, Long> map) {
        if ((standbyPassAvailableSlot instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassAvailableSlot)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassAvailableSlot;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassAvailableSlot.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassAvailableSlot.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassAvailableSlot, Long.valueOf(jCreateRow));
        Date startAt = standbyPassAvailableSlot.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date endAt = standbyPassAvailableSlot.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassAvailableSlot.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassAvailableSlot.class);
        while (it.hasNext()) {
            StandbyPassAvailableSlot standbyPassAvailableSlot = (StandbyPassAvailableSlot) it.next();
            if (!map.containsKey(standbyPassAvailableSlot)) {
                if ((standbyPassAvailableSlot instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassAvailableSlot)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassAvailableSlot;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassAvailableSlot, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassAvailableSlot, Long.valueOf(jCreateRow));
                Date startAt = standbyPassAvailableSlot.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date endAt = standbyPassAvailableSlot.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(StandbyPassAvailableSlot.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypassavailableslotrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableSlotRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_standbypassavailableslotrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableSlot, io.realm.InterfaceC1506e4
    public void B(Date date) {
        if (!this.d.g()) {
            this.d.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.d.f().t(this.c.e, date);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.c.e, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableSlot, io.realm.InterfaceC1506e4
    public void E(Date date) {
        if (!this.d.g()) {
            this.d.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            this.d.f().t(this.c.f, date);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            qVarF.b().J(this.c.f, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableSlot, io.realm.InterfaceC1506e4
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.d.e().i();
        return this.d.f().H(this.c.f);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<StandbyPassAvailableSlot> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableSlot, io.realm.InterfaceC1506e4
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.d.e().i();
        return this.d.f().H(this.c.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
