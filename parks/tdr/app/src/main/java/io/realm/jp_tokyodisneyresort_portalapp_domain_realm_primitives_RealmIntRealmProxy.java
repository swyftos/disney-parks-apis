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
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmInt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy extends RealmInt implements io.realm.internal.o, M4 {
    private static final OsObjectSchemaInfo d = en();
    private a b;
    private J<RealmInt> c;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("value", "value", osSchemaInfo.b("RealmInt"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy() {
        this.c.k();
    }

    public static RealmInt an(M m, a aVar, RealmInt realmInt, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(realmInt);
        if (oVar != null) {
            return (RealmInt) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RealmInt.class), set);
        osObjectBuilder.h1(aVar.e, Integer.valueOf(realmInt.getValue()));
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmintrealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(realmInt, jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmintrealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmintrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmInt bn(M m, a aVar, RealmInt realmInt, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((realmInt instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmInt)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmInt;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return realmInt;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(realmInt);
        return z2 != null ? (RealmInt) z2 : an(m, aVar, realmInt, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmInt dn(RealmInt realmInt, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RealmInt realmInt2;
        if (i > i2 || realmInt == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(realmInt);
        if (aVar == null) {
            realmInt2 = new RealmInt();
            map.put(realmInt, new io.realm.internal.o.a<>(i, realmInt2));
        } else {
            if (i >= aVar.a) {
                return (RealmInt) aVar.b;
            }
            RealmInt realmInt3 = (RealmInt) aVar.b;
            aVar.a = i;
            realmInt2 = realmInt3;
        }
        realmInt2.Cc(realmInt.getValue());
        return realmInt2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RealmInt", false, 1, 0);
        bVar.b("", "value", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, RealmInt realmInt, Map<Z, Long> map) {
        if ((realmInt instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmInt)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmInt;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RealmInt.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmInt.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmInt, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, realmInt.getValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RealmInt.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmInt.class);
        while (it.hasNext()) {
            RealmInt realmInt = (RealmInt) it.next();
            if (!map.containsKey(realmInt)) {
                if ((realmInt instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmInt)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmInt;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(realmInt, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmInt, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, realmInt.getValue(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, RealmInt realmInt, Map<Z, Long> map) {
        if ((realmInt instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmInt)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmInt;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RealmInt.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmInt.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmInt, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, realmInt.getValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RealmInt.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmInt.class);
        while (it.hasNext()) {
            RealmInt realmInt = (RealmInt) it.next();
            if (!map.containsKey(realmInt)) {
                if ((realmInt instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmInt)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmInt;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(realmInt, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmInt, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, realmInt.getValue(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RealmInt.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmintrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmintrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmInt, io.realm.M4
    public void Cc(int i) {
        if (!this.c.g()) {
            this.c.e().i();
            this.c.f().j(this.b.e, i);
        } else if (this.c.c()) {
            io.realm.internal.q qVarF = this.c.f();
            qVarF.b().M(this.b.e, qVarF.T(), i, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<RealmInt> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmInt, io.realm.M4
    /* JADX INFO: renamed from: s2 */
    public int getValue() {
        this.c.e().i();
        return (int) this.c.f().E(this.b.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
