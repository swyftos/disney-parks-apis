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
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy extends Restriction implements io.realm.internal.o, J3 {
    private static final OsObjectSchemaInfo h = gn();
    private a f;
    private J<Restriction> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Restriction");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("restrictionTypeValue", "restrictionTypeValue", osObjectSchemaInfoB);
            this.g = a("name", "name", osObjectSchemaInfoB);
            this.h = a("message", "message", osObjectSchemaInfoB);
            this.i = a("weight", "weight", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy() {
        this.g.k();
    }

    public static Restriction cn(M m, a aVar, Restriction restriction, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(restriction);
        if (oVar != null) {
            return (Restriction) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Restriction.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(restriction.getId()));
        osObjectBuilder.n1(aVar.f, restriction.getRestrictionTypeValue());
        osObjectBuilder.n1(aVar.g, restriction.getName());
        osObjectBuilder.n1(aVar.h, restriction.getMessage());
        osObjectBuilder.i1(aVar.i, Long.valueOf(restriction.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restrictionrealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(restriction, jp_tokyodisneyresort_portalapp_domain_data_restrictionrealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_restrictionrealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Restriction dn(M m, a aVar, Restriction restriction, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((restriction instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restriction)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restriction;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return restriction;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(restriction);
        if (oVar2 != null) {
            return (Restriction) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restrictionrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(Restriction.class);
            long jG = tableN1.g(aVar.e, restriction.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_restrictionrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy();
                    map.put(restriction, jp_tokyodisneyresort_portalapp_domain_data_restrictionrealmproxy);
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
        return z2 ? nn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_restrictionrealmproxy, restriction, map, set) : cn(m, aVar, restriction, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Restriction fn(Restriction restriction, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Restriction restriction2;
        if (i > i2 || restriction == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(restriction);
        if (aVar == null) {
            restriction2 = new Restriction();
            map.put(restriction, new io.realm.internal.o.a<>(i, restriction2));
        } else {
            if (i >= aVar.a) {
                return (Restriction) aVar.b;
            }
            Restriction restriction3 = (Restriction) aVar.b;
            aVar.a = i;
            restriction2 = restriction3;
        }
        restriction2.d(restriction.getId());
        restriction2.yh(restriction.getRestrictionTypeValue());
        restriction2.b(restriction.getName());
        restriction2.j2(restriction.getMessage());
        restriction2.h(restriction.getWeight());
        return restriction2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Restriction", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "restrictionTypeValue", realmFieldType2, false, false, true);
        bVar.b("", "name", realmFieldType2, false, false, true);
        bVar.b("", "message", realmFieldType2, false, false, true);
        bVar.b("", "weight", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, Restriction restriction, Map<Z, Long> map) {
        if ((restriction instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restriction)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restriction;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Restriction.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Restriction.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(restriction.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restriction.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(restriction.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(restriction, Long.valueOf(jNativeFindFirstInt));
        String restrictionTypeValue = restriction.getRestrictionTypeValue();
        if (restrictionTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, restrictionTypeValue, false);
        }
        String name = restriction.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, name, false);
        }
        String message = restriction.getMessage();
        if (message != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, message, false);
        }
        Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, restriction.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Restriction.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Restriction.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Restriction restriction = (Restriction) it.next();
            if (!map.containsKey(restriction)) {
                if ((restriction instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restriction)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restriction;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restriction, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(restriction.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restriction.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(restriction.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(restriction, Long.valueOf(jNativeFindFirstInt));
                String restrictionTypeValue = restriction.getRestrictionTypeValue();
                if (restrictionTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, restrictionTypeValue, false);
                }
                String name = restriction.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, name, false);
                }
                String message = restriction.getMessage();
                if (message != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, message, false);
                }
                Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, restriction.getWeight(), false);
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, Restriction restriction, Map<Z, Long> map) {
        if ((restriction instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restriction)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restriction;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Restriction.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Restriction.class);
        long j = aVar.e;
        restriction.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restriction.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(restriction.getId()));
        }
        map.put(restriction, Long.valueOf(jNativeFindFirstInt));
        String restrictionTypeValue = restriction.getRestrictionTypeValue();
        if (restrictionTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, restrictionTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String name = restriction.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String message = restriction.getMessage();
        if (message != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, message, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, restriction.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Restriction.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Restriction.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Restriction restriction = (Restriction) it.next();
            if (!map.containsKey(restriction)) {
                if ((restriction instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restriction)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restriction;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restriction, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                restriction.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restriction.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(restriction.getId()));
                }
                map.put(restriction, Long.valueOf(jNativeFindFirstInt));
                String restrictionTypeValue = restriction.getRestrictionTypeValue();
                if (restrictionTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, restrictionTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String name = restriction.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String message = restriction.getMessage();
                if (message != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, message, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, restriction.getWeight(), false);
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Restriction.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restrictionrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_restrictionrealmproxy;
    }

    static Restriction nn(M m, a aVar, Restriction restriction, Restriction restriction2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Restriction.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(restriction2.getId()));
        osObjectBuilder.n1(aVar.f, restriction2.getRestrictionTypeValue());
        osObjectBuilder.n1(aVar.g, restriction2.getName());
        osObjectBuilder.n1(aVar.h, restriction2.getMessage());
        osObjectBuilder.i1(aVar.i, Long.valueOf(restriction2.getWeight()));
        osObjectBuilder.p1();
        return restriction;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<Restriction> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restriction, io.realm.J3
    /* JADX INFO: renamed from: X1 */
    public String getMessage() {
        this.g.e().i();
        return this.g.f().O(this.f.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restriction, io.realm.J3
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.g.e().i();
        return this.g.f().E(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restriction, io.realm.J3
    public void b(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.g.f().a(this.f.g, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.f.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restriction, io.realm.J3
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.g.e().i();
        return this.g.f().O(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restriction, io.realm.J3
    public void d(long j) {
        if (this.g.g()) {
            return;
        }
        this.g.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restriction, io.realm.J3
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.g.e().i();
        return this.g.f().E(this.f.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restriction, io.realm.J3
    public void h(long j) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().j(this.f.i, j);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().M(this.f.i, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restriction, io.realm.J3
    public void j2(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'message' to null.");
            }
            this.g.f().a(this.f.h, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'message' to null.");
            }
            qVarF.b().O(this.f.h, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restriction, io.realm.J3
    /* JADX INFO: renamed from: vg */
    public String getRestrictionTypeValue() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restriction, io.realm.J3
    public void yh(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'restrictionTypeValue' to null.");
            }
            this.g.f().a(this.f.f, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'restrictionTypeValue' to null.");
            }
            qVarF.b().O(this.f.f, qVarF.T(), str, true);
        }
    }
}
