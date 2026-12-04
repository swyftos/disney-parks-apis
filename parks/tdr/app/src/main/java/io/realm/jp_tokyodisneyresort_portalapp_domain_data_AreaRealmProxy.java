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
import jp.tokyodisneyresort.portalapp.domain.data.Area;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy extends Area implements io.realm.internal.o, InterfaceC1607t1 {
    private static final OsObjectSchemaInfo h = fn();
    private a f;
    private J<Area> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Area");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("weight", "weight", osObjectSchemaInfoB);
            this.h = a("sponsor", "sponsor", osObjectSchemaInfoB);
            this.i = a("isOutsidePark", "isOutsidePark", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy() {
        this.g.k();
    }

    public static Area bn(M m, a aVar, Area area, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(area);
        if (oVar != null) {
            return (Area) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Area.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(area.getId()));
        osObjectBuilder.n1(aVar.f, area.getName());
        osObjectBuilder.h1(aVar.g, Integer.valueOf(area.getWeight()));
        osObjectBuilder.n1(aVar.h, area.getSponsor());
        osObjectBuilder.b1(aVar.i, area.getIsOutsidePark());
        jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy jp_tokyodisneyresort_portalapp_domain_data_arearealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(area, jp_tokyodisneyresort_portalapp_domain_data_arearealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_arearealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Area cn(M m, a aVar, Area area, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((area instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(area)) {
            io.realm.internal.o oVar = (io.realm.internal.o) area;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return area;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(area);
        if (oVar2 != null) {
            return (Area) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy jp_tokyodisneyresort_portalapp_domain_data_arearealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(Area.class);
            long jG = tableN1.g(aVar.e, area.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_arearealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy();
                    map.put(area, jp_tokyodisneyresort_portalapp_domain_data_arearealmproxy);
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
        return z2 ? mn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_arearealmproxy, area, map, set) : bn(m, aVar, area, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Area en(Area area, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Area area2;
        if (i > i2 || area == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(area);
        if (aVar == null) {
            area2 = new Area();
            map.put(area, new io.realm.internal.o.a<>(i, area2));
        } else {
            if (i >= aVar.a) {
                return (Area) aVar.b;
            }
            Area area3 = (Area) aVar.b;
            aVar.a = i;
            area2 = area3;
        }
        area2.d(area.getId());
        area2.b(area.getName());
        area2.s1(area.getWeight());
        area2.X(area.getSponsor());
        area2.zf(area.getIsOutsidePark());
        return area2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Area", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType2, false, false, true);
        bVar.b("", "weight", realmFieldType, false, false, true);
        bVar.b("", "sponsor", realmFieldType2, false, false, false);
        bVar.b("", "isOutsidePark", RealmFieldType.BOOLEAN, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, Area area, Map<Z, Long> map) {
        if ((area instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(area)) {
            io.realm.internal.o oVar = (io.realm.internal.o) area;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Area.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Area.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(area.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, area.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(area.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(area, Long.valueOf(jNativeFindFirstInt));
        String name = area.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, area.getWeight(), false);
        String sponsor = area.getSponsor();
        if (sponsor != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, sponsor, false);
        }
        Boolean isOutsidePark = area.getIsOutsidePark();
        if (isOutsidePark != null) {
            Table.nativeSetBoolean(nativePtr, aVar.i, jNativeFindFirstInt, isOutsidePark.booleanValue(), false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Area.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Area.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Area area = (Area) it.next();
            if (!map.containsKey(area)) {
                if ((area instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(area)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) area;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(area, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(area.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, area.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(area.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(area, Long.valueOf(jNativeFindFirstInt));
                String name = area.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, area.getWeight(), false);
                String sponsor = area.getSponsor();
                if (sponsor != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, sponsor, false);
                }
                Boolean isOutsidePark = area.getIsOutsidePark();
                if (isOutsidePark != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.i, jNativeFindFirstInt, isOutsidePark.booleanValue(), false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, Area area, Map<Z, Long> map) {
        if ((area instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(area)) {
            io.realm.internal.o oVar = (io.realm.internal.o) area;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Area.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Area.class);
        long j = aVar.e;
        area.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, area.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(area.getId()));
        }
        map.put(area, Long.valueOf(jNativeFindFirstInt));
        String name = area.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, area.getWeight(), false);
        String sponsor = area.getSponsor();
        if (sponsor != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, sponsor, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        Boolean isOutsidePark = area.getIsOutsidePark();
        if (isOutsidePark != null) {
            Table.nativeSetBoolean(nativePtr, aVar.i, jNativeFindFirstInt, isOutsidePark.booleanValue(), false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Area.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Area.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Area area = (Area) it.next();
            if (!map.containsKey(area)) {
                if ((area instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(area)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) area;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(area, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                area.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, area.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(area.getId()));
                }
                map.put(area, Long.valueOf(jNativeFindFirstInt));
                String name = area.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, area.getWeight(), false);
                String sponsor = area.getSponsor();
                if (sponsor != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, sponsor, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                Boolean isOutsidePark = area.getIsOutsidePark();
                if (isOutsidePark != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.i, jNativeFindFirstInt, isOutsidePark.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Area.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy jp_tokyodisneyresort_portalapp_domain_data_arearealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_arearealmproxy;
    }

    static Area mn(M m, a aVar, Area area, Area area2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Area.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(area2.getId()));
        osObjectBuilder.n1(aVar.f, area2.getName());
        osObjectBuilder.h1(aVar.g, Integer.valueOf(area2.getWeight()));
        osObjectBuilder.n1(aVar.h, area2.getSponsor());
        osObjectBuilder.b1(aVar.i, area2.getIsOutsidePark());
        osObjectBuilder.p1();
        return area;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Area, io.realm.InterfaceC1607t1
    /* JADX INFO: renamed from: Ff */
    public Boolean getIsOutsidePark() {
        this.g.e().i();
        if (this.g.f().k(this.f.i)) {
            return null;
        }
        return Boolean.valueOf(this.g.f().D(this.f.i));
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<Area> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Area, io.realm.InterfaceC1607t1
    /* JADX INFO: renamed from: W */
    public String getSponsor() {
        this.g.e().i();
        return this.g.f().O(this.f.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Area, io.realm.InterfaceC1607t1
    public void X(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.h);
                return;
            } else {
                this.g.f().a(this.f.h, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Area, io.realm.InterfaceC1607t1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.g.e().i();
        return this.g.f().E(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Area, io.realm.InterfaceC1607t1
    public void b(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.g.f().a(this.f.f, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.f.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Area, io.realm.InterfaceC1607t1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Area, io.realm.InterfaceC1607t1
    public void d(long j) {
        if (this.g.g()) {
            return;
        }
        this.g.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Area, io.realm.InterfaceC1607t1
    /* JADX INFO: renamed from: e */
    public int getWeight() {
        this.g.e().i();
        return (int) this.g.f().E(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Area, io.realm.InterfaceC1607t1
    public void s1(int i) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().j(this.f.g, i);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().M(this.f.g, qVarF.T(), i, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Area, io.realm.InterfaceC1607t1
    public void zf(Boolean bool) {
        if (!this.g.g()) {
            this.g.e().i();
            if (bool == null) {
                this.g.f().n(this.f.i);
                return;
            } else {
                this.g.f().x(this.f.i, bool.booleanValue());
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (bool == null) {
                qVarF.b().N(this.f.i, qVarF.T(), true);
            } else {
                qVarF.b().I(this.f.i, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }
}
