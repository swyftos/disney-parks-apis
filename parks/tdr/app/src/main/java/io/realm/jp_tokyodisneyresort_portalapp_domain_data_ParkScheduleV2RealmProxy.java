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
import jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy extends ParkScheduleV2 implements io.realm.internal.o, S2 {
    private static final OsObjectSchemaInfo g = hn();
    private a e;
    private J<ParkScheduleV2> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ParkScheduleV2");
            this.e = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
            this.f = a("open", "open", osObjectSchemaInfoB);
            this.g = a("earlyEntryFlg", "earlyEntryFlg", osObjectSchemaInfoB);
            this.h = a("allNightDay", "allNightDay", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy() {
        this.f.k();
    }

    public static ParkScheduleV2 dn(M m, a aVar, ParkScheduleV2 parkScheduleV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(parkScheduleV2);
        if (oVar != null) {
            return (ParkScheduleV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ParkScheduleV2.class), set);
        osObjectBuilder.n1(aVar.e, parkScheduleV2.getParkTypeValue());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(parkScheduleV2.getOpen()));
        osObjectBuilder.b1(aVar.g, Boolean.valueOf(parkScheduleV2.getEarlyEntryFlg()));
        osObjectBuilder.b1(aVar.h, Boolean.valueOf(parkScheduleV2.getAllNightDay()));
        jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_parkschedulev2realmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(parkScheduleV2, jp_tokyodisneyresort_portalapp_domain_data_parkschedulev2realmproxyNn);
        return jp_tokyodisneyresort_portalapp_domain_data_parkschedulev2realmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ParkScheduleV2 en(M m, a aVar, ParkScheduleV2 parkScheduleV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((parkScheduleV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkScheduleV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkScheduleV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return parkScheduleV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(parkScheduleV2);
        return z2 != null ? (ParkScheduleV2) z2 : dn(m, aVar, parkScheduleV2, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ParkScheduleV2 gn(ParkScheduleV2 parkScheduleV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ParkScheduleV2 parkScheduleV3;
        if (i > i2 || parkScheduleV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(parkScheduleV2);
        if (aVar == null) {
            parkScheduleV3 = new ParkScheduleV2();
            map.put(parkScheduleV2, new io.realm.internal.o.a<>(i, parkScheduleV3));
        } else {
            if (i >= aVar.a) {
                return (ParkScheduleV2) aVar.b;
            }
            ParkScheduleV2 parkScheduleV4 = (ParkScheduleV2) aVar.b;
            aVar.a = i;
            parkScheduleV3 = parkScheduleV4;
        }
        parkScheduleV3.l(parkScheduleV2.getParkTypeValue());
        parkScheduleV3.Ik(parkScheduleV2.getOpen());
        parkScheduleV3.Dd(parkScheduleV2.getEarlyEntryFlg());
        parkScheduleV3.Xl(parkScheduleV2.getAllNightDay());
        return parkScheduleV3;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ParkScheduleV2", false, 4, 0);
        bVar.b("", "parkTypeValue", RealmFieldType.STRING, false, false, true);
        RealmFieldType realmFieldType = RealmFieldType.BOOLEAN;
        bVar.b("", "open", realmFieldType, false, false, true);
        bVar.b("", "earlyEntryFlg", realmFieldType, false, false, true);
        bVar.b("", "allNightDay", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, ParkScheduleV2 parkScheduleV2, Map<Z, Long> map) {
        if ((parkScheduleV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkScheduleV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkScheduleV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ParkScheduleV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkScheduleV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(parkScheduleV2, Long.valueOf(jCreateRow));
        String parkTypeValue = parkScheduleV2.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, parkScheduleV2.getOpen(), false);
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, parkScheduleV2.getEarlyEntryFlg(), false);
        Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, parkScheduleV2.getAllNightDay(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ParkScheduleV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkScheduleV2.class);
        while (it.hasNext()) {
            ParkScheduleV2 parkScheduleV2 = (ParkScheduleV2) it.next();
            if (!map.containsKey(parkScheduleV2)) {
                if ((parkScheduleV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkScheduleV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) parkScheduleV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(parkScheduleV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(parkScheduleV2, Long.valueOf(jCreateRow));
                String parkTypeValue = parkScheduleV2.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, parkScheduleV2.getOpen(), false);
                Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, parkScheduleV2.getEarlyEntryFlg(), false);
                Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, parkScheduleV2.getAllNightDay(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, ParkScheduleV2 parkScheduleV2, Map<Z, Long> map) {
        if ((parkScheduleV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkScheduleV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkScheduleV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ParkScheduleV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkScheduleV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(parkScheduleV2, Long.valueOf(jCreateRow));
        String parkTypeValue = parkScheduleV2.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, parkScheduleV2.getOpen(), false);
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, parkScheduleV2.getEarlyEntryFlg(), false);
        Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, parkScheduleV2.getAllNightDay(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ParkScheduleV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkScheduleV2.class);
        while (it.hasNext()) {
            ParkScheduleV2 parkScheduleV2 = (ParkScheduleV2) it.next();
            if (!map.containsKey(parkScheduleV2)) {
                if ((parkScheduleV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkScheduleV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) parkScheduleV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(parkScheduleV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(parkScheduleV2, Long.valueOf(jCreateRow));
                String parkTypeValue = parkScheduleV2.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, parkScheduleV2.getOpen(), false);
                Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, parkScheduleV2.getEarlyEntryFlg(), false);
                Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, parkScheduleV2.getAllNightDay(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ParkScheduleV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_parkschedulev2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_parkschedulev2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2, io.realm.S2
    /* JADX INFO: renamed from: Cg */
    public boolean getOpen() {
        this.f.e().i();
        return this.f.f().D(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2, io.realm.S2
    public void Dd(boolean z) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().x(this.e.g, z);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().I(this.e.g, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2, io.realm.S2
    public void Ik(boolean z) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().x(this.e.f, z);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().I(this.e.f, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<ParkScheduleV2> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2, io.realm.S2
    /* JADX INFO: renamed from: Nm */
    public boolean getAllNightDay() {
        this.f.e().i();
        return this.f.f().D(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2, io.realm.S2
    public void Xl(boolean z) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().x(this.e.h, z);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().I(this.e.h, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2, io.realm.S2
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2, io.realm.S2
    public void l(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.f.f().a(this.e.e, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.e.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2, io.realm.S2
    /* JADX INFO: renamed from: u9 */
    public boolean getEarlyEntryFlg() {
        this.f.e().i();
        return this.f.f().D(this.e.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
