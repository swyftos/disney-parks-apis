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
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmDouble;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy extends RealmDouble implements io.realm.internal.o, L4 {
    private static final OsObjectSchemaInfo d = en();
    private a b;
    private J<RealmDouble> c;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("value", "value", osSchemaInfo.b("RealmDouble"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy() {
        this.c.k();
    }

    public static RealmDouble an(M m, a aVar, RealmDouble realmDouble, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(realmDouble);
        if (oVar != null) {
            return (RealmDouble) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RealmDouble.class), set);
        osObjectBuilder.f1(aVar.e, Double.valueOf(realmDouble.getValue()));
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmdoublerealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(realmDouble, jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmdoublerealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmdoublerealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmDouble bn(M m, a aVar, RealmDouble realmDouble, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((realmDouble instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmDouble)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmDouble;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return realmDouble;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(realmDouble);
        return z2 != null ? (RealmDouble) z2 : an(m, aVar, realmDouble, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmDouble dn(RealmDouble realmDouble, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RealmDouble realmDouble2;
        if (i > i2 || realmDouble == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(realmDouble);
        if (aVar == null) {
            realmDouble2 = new RealmDouble();
            map.put(realmDouble, new io.realm.internal.o.a<>(i, realmDouble2));
        } else {
            if (i >= aVar.a) {
                return (RealmDouble) aVar.b;
            }
            RealmDouble realmDouble3 = (RealmDouble) aVar.b;
            aVar.a = i;
            realmDouble2 = realmDouble3;
        }
        realmDouble2.Nc(realmDouble.getValue());
        return realmDouble2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RealmDouble", false, 1, 0);
        bVar.b("", "value", RealmFieldType.DOUBLE, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, RealmDouble realmDouble, Map<Z, Long> map) {
        if ((realmDouble instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmDouble)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmDouble;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RealmDouble.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmDouble.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmDouble, Long.valueOf(jCreateRow));
        Table.nativeSetDouble(nativePtr, aVar.e, jCreateRow, realmDouble.getValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RealmDouble.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmDouble.class);
        while (it.hasNext()) {
            RealmDouble realmDouble = (RealmDouble) it.next();
            if (!map.containsKey(realmDouble)) {
                if ((realmDouble instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmDouble)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmDouble;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(realmDouble, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmDouble, Long.valueOf(jCreateRow));
                Table.nativeSetDouble(nativePtr, aVar.e, jCreateRow, realmDouble.getValue(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, RealmDouble realmDouble, Map<Z, Long> map) {
        if ((realmDouble instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmDouble)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmDouble;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RealmDouble.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmDouble.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmDouble, Long.valueOf(jCreateRow));
        Table.nativeSetDouble(nativePtr, aVar.e, jCreateRow, realmDouble.getValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RealmDouble.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmDouble.class);
        while (it.hasNext()) {
            RealmDouble realmDouble = (RealmDouble) it.next();
            if (!map.containsKey(realmDouble)) {
                if ((realmDouble instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmDouble)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmDouble;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(realmDouble, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmDouble, Long.valueOf(jCreateRow));
                Table.nativeSetDouble(nativePtr, aVar.e, jCreateRow, realmDouble.getValue(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RealmDouble.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmdoublerealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmdoublerealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<RealmDouble> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmDouble, io.realm.L4
    public void Nc(double d2) {
        if (!this.c.g()) {
            this.c.e().i();
            this.c.f().R(this.b.e, d2);
        } else if (this.c.c()) {
            io.realm.internal.q qVarF = this.c.f();
            qVarF.b().K(this.b.e, qVarF.T(), d2, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmDouble, io.realm.L4
    /* JADX INFO: renamed from: s2 */
    public double getValue() {
        this.c.e().i();
        return this.c.f().p(this.b.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
