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
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy extends RealmString implements io.realm.internal.o, O4 {
    private static final OsObjectSchemaInfo d = en();
    private a b;
    private J<RealmString> c;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("value", "value", osSchemaInfo.b("RealmString"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy() {
        this.c.k();
    }

    public static RealmString an(M m, a aVar, RealmString realmString, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(realmString);
        if (oVar != null) {
            return (RealmString) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RealmString.class), set);
        osObjectBuilder.n1(aVar.e, realmString.getValue());
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmstringrealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(realmString, jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmstringrealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmstringrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmString bn(M m, a aVar, RealmString realmString, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((realmString instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmString)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmString;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return realmString;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(realmString);
        return z2 != null ? (RealmString) z2 : an(m, aVar, realmString, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmString dn(RealmString realmString, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RealmString realmString2;
        if (i > i2 || realmString == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(realmString);
        if (aVar == null) {
            realmString2 = new RealmString();
            map.put(realmString, new io.realm.internal.o.a<>(i, realmString2));
        } else {
            if (i >= aVar.a) {
                return (RealmString) aVar.b;
            }
            RealmString realmString3 = (RealmString) aVar.b;
            aVar.a = i;
            realmString2 = realmString3;
        }
        realmString2.gh(realmString.getValue());
        return realmString2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RealmString", false, 1, 0);
        bVar.b("", "value", RealmFieldType.STRING, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, RealmString realmString, Map<Z, Long> map) {
        if ((realmString instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmString)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmString;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RealmString.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmString.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmString, Long.valueOf(jCreateRow));
        String value = realmString.getValue();
        if (value != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, value, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RealmString.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmString.class);
        while (it.hasNext()) {
            RealmString realmString = (RealmString) it.next();
            if (!map.containsKey(realmString)) {
                if ((realmString instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmString)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmString;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(realmString, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmString, Long.valueOf(jCreateRow));
                String value = realmString.getValue();
                if (value != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, value, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, RealmString realmString, Map<Z, Long> map) {
        if ((realmString instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmString)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmString;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RealmString.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmString.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmString, Long.valueOf(jCreateRow));
        String value = realmString.getValue();
        if (value != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, value, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RealmString.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RealmString.class);
        while (it.hasNext()) {
            RealmString realmString = (RealmString) it.next();
            if (!map.containsKey(realmString)) {
                if ((realmString instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(realmString)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmString;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(realmString, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmString, Long.valueOf(jCreateRow));
                String value = realmString.getValue();
                if (value != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, value, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RealmString.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmstringrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmstringrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<RealmString> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString, io.realm.O4
    public void gh(String str) {
        if (!this.c.g()) {
            this.c.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'value' to null.");
            }
            this.c.f().a(this.b.e, str);
            return;
        }
        if (this.c.c()) {
            io.realm.internal.q qVarF = this.c.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'value' to null.");
            }
            qVarF.b().O(this.b.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString, io.realm.O4
    /* JADX INFO: renamed from: s2 */
    public String getValue() {
        this.c.e().i();
        return this.c.f().O(this.b.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
