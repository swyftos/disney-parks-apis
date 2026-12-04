package io.realm;

import io.realm.exceptions.RealmException;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOutArea;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy extends ParkOutArea implements io.realm.internal.o, R2 {
    private static final OsObjectSchemaInfo f = en();
    private a d;
    private J<ParkOutArea> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ParkOutArea");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("weight", "weight", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy() {
        this.e.k();
    }

    public static ParkOutArea an(M m, a aVar, ParkOutArea parkOutArea, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(parkOutArea);
        if (oVar != null) {
            return (ParkOutArea) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ParkOutArea.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(parkOutArea.getId()));
        osObjectBuilder.n1(aVar.f, parkOutArea.getName());
        osObjectBuilder.h1(aVar.g, Integer.valueOf(parkOutArea.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy jp_tokyodisneyresort_portalapp_domain_data_parkoutarearealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(parkOutArea, jp_tokyodisneyresort_portalapp_domain_data_parkoutarearealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_data_parkoutarearealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ParkOutArea bn(M m, a aVar, ParkOutArea parkOutArea, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((parkOutArea instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkOutArea)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkOutArea;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return parkOutArea;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(parkOutArea);
        if (oVar2 != null) {
            return (ParkOutArea) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy jp_tokyodisneyresort_portalapp_domain_data_parkoutarearealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(ParkOutArea.class);
            long jG = tableN1.g(aVar.e, parkOutArea.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_parkoutarearealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy();
                    map.put(parkOutArea, jp_tokyodisneyresort_portalapp_domain_data_parkoutarearealmproxy);
                    dVar.a();
                    z2 = z;
                } catch (Throwable th) {
                    dVar.a();
                    throw th;
                }
            }
        } else {
            z2 = z;
        }
        return z2 ? ln(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_parkoutarearealmproxy, parkOutArea, map, set) : an(m, aVar, parkOutArea, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ParkOutArea dn(ParkOutArea parkOutArea, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ParkOutArea parkOutArea2;
        if (i > i2 || parkOutArea == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(parkOutArea);
        if (aVar == null) {
            parkOutArea2 = new ParkOutArea();
            map.put(parkOutArea, new io.realm.internal.o.a<>(i, parkOutArea2));
        } else {
            if (i >= aVar.a) {
                return (ParkOutArea) aVar.b;
            }
            ParkOutArea parkOutArea3 = (ParkOutArea) aVar.b;
            aVar.a = i;
            parkOutArea2 = parkOutArea3;
        }
        parkOutArea2.d(parkOutArea.getId());
        parkOutArea2.b(parkOutArea.getName());
        parkOutArea2.s1(parkOutArea.getWeight());
        return parkOutArea2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ParkOutArea", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        bVar.b("", "name", RealmFieldType.STRING, false, false, true);
        bVar.b("", "weight", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, ParkOutArea parkOutArea, Map<Z, Long> map) {
        if ((parkOutArea instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkOutArea)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkOutArea;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ParkOutArea.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkOutArea.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(parkOutArea.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, parkOutArea.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(parkOutArea.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(parkOutArea, Long.valueOf(jNativeFindFirstInt));
        String name = parkOutArea.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, parkOutArea.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ParkOutArea.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkOutArea.class);
        long j = aVar.e;
        while (it.hasNext()) {
            ParkOutArea parkOutArea = (ParkOutArea) it.next();
            if (!map.containsKey(parkOutArea)) {
                if ((parkOutArea instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkOutArea)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) parkOutArea;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(parkOutArea, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(parkOutArea.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, parkOutArea.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(parkOutArea.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(parkOutArea, Long.valueOf(jNativeFindFirstInt));
                String name = parkOutArea.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, parkOutArea.getWeight(), false);
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, ParkOutArea parkOutArea, Map<Z, Long> map) {
        if ((parkOutArea instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkOutArea)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkOutArea;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ParkOutArea.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkOutArea.class);
        long j = aVar.e;
        parkOutArea.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, parkOutArea.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(parkOutArea.getId()));
        }
        map.put(parkOutArea, Long.valueOf(jNativeFindFirstInt));
        String name = parkOutArea.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, parkOutArea.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ParkOutArea.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkOutArea.class);
        long j = aVar.e;
        while (it.hasNext()) {
            ParkOutArea parkOutArea = (ParkOutArea) it.next();
            if (!map.containsKey(parkOutArea)) {
                if ((parkOutArea instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkOutArea)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) parkOutArea;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(parkOutArea, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                parkOutArea.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, parkOutArea.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(parkOutArea.getId()));
                }
                map.put(parkOutArea, Long.valueOf(jNativeFindFirstInt));
                String name = parkOutArea.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, parkOutArea.getWeight(), false);
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ParkOutArea.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy jp_tokyodisneyresort_portalapp_domain_data_parkoutarearealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_parkoutarearealmproxy;
    }

    static ParkOutArea ln(M m, a aVar, ParkOutArea parkOutArea, ParkOutArea parkOutArea2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ParkOutArea.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(parkOutArea2.getId()));
        osObjectBuilder.n1(aVar.f, parkOutArea2.getName());
        osObjectBuilder.h1(aVar.g, Integer.valueOf(parkOutArea2.getWeight()));
        osObjectBuilder.p1();
        return parkOutArea;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<ParkOutArea> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOutArea, io.realm.R2
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.e.e().i();
        return this.e.f().E(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOutArea, io.realm.R2
    public void b(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.e.f().a(this.d.f, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.d.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOutArea, io.realm.R2
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOutArea, io.realm.R2
    public void d(long j) {
        if (this.e.g()) {
            return;
        }
        this.e.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOutArea, io.realm.R2
    /* JADX INFO: renamed from: e */
    public int getWeight() {
        this.e.e().i();
        return (int) this.e.f().E(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOutArea, io.realm.R2
    public void s1(int i) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().j(this.d.g, i);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().M(this.d.g, qVarF.T(), i, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
