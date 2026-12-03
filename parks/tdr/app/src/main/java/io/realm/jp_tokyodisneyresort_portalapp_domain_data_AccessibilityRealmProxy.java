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
import jp.tokyodisneyresort.portalapp.domain.data.Accessibility;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy extends Accessibility implements io.realm.internal.o, InterfaceC1593q1 {
    private static final OsObjectSchemaInfo g = en();
    private a e;
    private J<Accessibility> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Accessibility");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("accessibilityTypeValue", "accessibilityTypeValue", osObjectSchemaInfoB);
            this.g = a("name", "name", osObjectSchemaInfoB);
            this.h = a("weight", "weight", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy() {
        this.f.k();
    }

    public static Accessibility an(M m, a aVar, Accessibility accessibility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(accessibility);
        if (oVar != null) {
            return (Accessibility) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Accessibility.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(accessibility.getId()));
        osObjectBuilder.n1(aVar.f, accessibility.getAccessibilityTypeValue());
        osObjectBuilder.n1(aVar.g, accessibility.getName());
        osObjectBuilder.i1(aVar.h, Long.valueOf(accessibility.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_accessibilityrealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(accessibility, jp_tokyodisneyresort_portalapp_domain_data_accessibilityrealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_data_accessibilityrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Accessibility bn(M m, a aVar, Accessibility accessibility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((accessibility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(accessibility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) accessibility;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return accessibility;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(accessibility);
        if (oVar2 != null) {
            return (Accessibility) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_accessibilityrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(Accessibility.class);
            long jG = tableN1.g(aVar.e, accessibility.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_accessibilityrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy();
                    map.put(accessibility, jp_tokyodisneyresort_portalapp_domain_data_accessibilityrealmproxy);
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
        return z2 ? ln(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_accessibilityrealmproxy, accessibility, map, set) : an(m, aVar, accessibility, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Accessibility dn(Accessibility accessibility, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Accessibility accessibility2;
        if (i > i2 || accessibility == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(accessibility);
        if (aVar == null) {
            accessibility2 = new Accessibility();
            map.put(accessibility, new io.realm.internal.o.a<>(i, accessibility2));
        } else {
            if (i >= aVar.a) {
                return (Accessibility) aVar.b;
            }
            Accessibility accessibility3 = (Accessibility) aVar.b;
            aVar.a = i;
            accessibility2 = accessibility3;
        }
        accessibility2.d(accessibility.getId());
        accessibility2.lc(accessibility.getAccessibilityTypeValue());
        accessibility2.b(accessibility.getName());
        accessibility2.h(accessibility.getWeight());
        return accessibility2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Accessibility", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "accessibilityTypeValue", realmFieldType2, false, false, true);
        bVar.b("", "name", realmFieldType2, false, false, true);
        bVar.b("", "weight", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, Accessibility accessibility, Map<Z, Long> map) {
        if ((accessibility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(accessibility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) accessibility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Accessibility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Accessibility.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(accessibility.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, accessibility.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(accessibility.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(accessibility, Long.valueOf(jNativeFindFirstInt));
        String accessibilityTypeValue = accessibility.getAccessibilityTypeValue();
        if (accessibilityTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, accessibilityTypeValue, false);
        }
        String name = accessibility.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, accessibility.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Accessibility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Accessibility.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Accessibility accessibility = (Accessibility) it.next();
            if (!map.containsKey(accessibility)) {
                if ((accessibility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(accessibility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) accessibility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(accessibility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(accessibility.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, accessibility.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(accessibility.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(accessibility, Long.valueOf(jNativeFindFirstInt));
                String accessibilityTypeValue = accessibility.getAccessibilityTypeValue();
                if (accessibilityTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, accessibilityTypeValue, false);
                }
                String name = accessibility.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, accessibility.getWeight(), false);
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, Accessibility accessibility, Map<Z, Long> map) {
        if ((accessibility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(accessibility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) accessibility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Accessibility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Accessibility.class);
        long j = aVar.e;
        accessibility.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, accessibility.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(accessibility.getId()));
        }
        map.put(accessibility, Long.valueOf(jNativeFindFirstInt));
        String accessibilityTypeValue = accessibility.getAccessibilityTypeValue();
        if (accessibilityTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, accessibilityTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String name = accessibility.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, accessibility.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Accessibility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Accessibility.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Accessibility accessibility = (Accessibility) it.next();
            if (!map.containsKey(accessibility)) {
                if ((accessibility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(accessibility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) accessibility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(accessibility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                accessibility.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, accessibility.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(accessibility.getId()));
                }
                map.put(accessibility, Long.valueOf(jNativeFindFirstInt));
                String accessibilityTypeValue = accessibility.getAccessibilityTypeValue();
                if (accessibilityTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, accessibilityTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String name = accessibility.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, accessibility.getWeight(), false);
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Accessibility.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_accessibilityrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_accessibilityrealmproxy;
    }

    static Accessibility ln(M m, a aVar, Accessibility accessibility, Accessibility accessibility2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Accessibility.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(accessibility2.getId()));
        osObjectBuilder.n1(aVar.f, accessibility2.getAccessibilityTypeValue());
        osObjectBuilder.n1(aVar.g, accessibility2.getName());
        osObjectBuilder.i1(aVar.h, Long.valueOf(accessibility2.getWeight()));
        osObjectBuilder.p1();
        return accessibility;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<Accessibility> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Accessibility, io.realm.InterfaceC1593q1
    /* JADX INFO: renamed from: Vd */
    public String getAccessibilityTypeValue() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Accessibility, io.realm.InterfaceC1593q1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.f.e().i();
        return this.f.f().E(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Accessibility, io.realm.InterfaceC1593q1
    public void b(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.f.f().a(this.e.g, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.e.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Accessibility, io.realm.InterfaceC1593q1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Accessibility, io.realm.InterfaceC1593q1
    public void d(long j) {
        if (this.f.g()) {
            return;
        }
        this.f.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Accessibility, io.realm.InterfaceC1593q1
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.f.e().i();
        return this.f.f().E(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Accessibility, io.realm.InterfaceC1593q1
    public void h(long j) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().j(this.e.h, j);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().M(this.e.h, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Accessibility, io.realm.InterfaceC1593q1
    public void lc(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'accessibilityTypeValue' to null.");
            }
            this.f.f().a(this.e.f, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'accessibilityTypeValue' to null.");
            }
            qVarF.b().O(this.e.f, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
