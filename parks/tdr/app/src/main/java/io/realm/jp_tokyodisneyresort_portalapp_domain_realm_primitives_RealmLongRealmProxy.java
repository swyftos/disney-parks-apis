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
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmLong;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy extends RealmLong implements io.realm.internal.o, N4 {
    private static final OsObjectSchemaInfo d = en();
    private a b;
    private J<RealmLong> c;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("value", "value", osSchemaInfo.b("RealmLong"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy() {
        this.c.k();
    }

    public static RealmLong an(M m, a aVar, RealmLong realmLong, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(realmLong);
        if (oVar != null) {
            return (RealmLong) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RealmLong.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(realmLong.getValue()));
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmlongrealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(realmLong, jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmlongrealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmlongrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmLong bn(M m, a aVar, RealmLong realmLong, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((realmLong instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmLong)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmLong;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return realmLong;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(realmLong);
        return z2 != null ? (RealmLong) z2 : an(m, aVar, realmLong, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmLong dn(RealmLong realmLong, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RealmLong realmLong2;
        if (i > i2 || realmLong == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(realmLong);
        if (aVar == null) {
            realmLong2 = new RealmLong();
            map.put(realmLong, new io.realm.internal.o.a<>(i, realmLong2));
        } else {
            if (i >= aVar.a) {
                return (RealmLong) aVar.b;
            }
            RealmLong realmLong3 = (RealmLong) aVar.b;
            aVar.a = i;
            realmLong2 = realmLong3;
        }
        realmLong2.uc(realmLong.getValue());
        return realmLong2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RealmLong", false, 1, 0);
        bVar.b("", "value", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, RealmLong realmLong, Map<Z, Long> map) {
        if ((realmLong instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmLong)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmLong;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RealmLong.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmLong.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmLong, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, realmLong.getValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RealmLong.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmLong.class);
        while (it.hasNext()) {
            RealmLong realmLong = (RealmLong) it.next();
            if (!map.containsKey(realmLong)) {
                if ((realmLong instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmLong)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmLong;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(realmLong, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmLong, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, realmLong.getValue(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, RealmLong realmLong, Map<Z, Long> map) {
        if ((realmLong instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmLong)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmLong;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RealmLong.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmLong.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmLong, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, realmLong.getValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RealmLong.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmLong.class);
        while (it.hasNext()) {
            RealmLong realmLong = (RealmLong) it.next();
            if (!map.containsKey(realmLong)) {
                if ((realmLong instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmLong)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmLong;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(realmLong, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmLong, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, realmLong.getValue(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RealmLong.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmlongrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmlongrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<RealmLong> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmLong, io.realm.N4
    /* JADX INFO: renamed from: s2 */
    public long getValue() {
        this.c.e().i();
        return this.c.f().E(this.b.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmLong, io.realm.N4
    public void uc(long j) {
        if (!this.c.g()) {
            this.c.e().i();
            this.c.f().j(this.b.e, j);
        } else if (this.c.c()) {
            io.realm.internal.q qVarF = this.c.f();
            qVarF.b().M(this.b.e, qVarF.T(), j, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
