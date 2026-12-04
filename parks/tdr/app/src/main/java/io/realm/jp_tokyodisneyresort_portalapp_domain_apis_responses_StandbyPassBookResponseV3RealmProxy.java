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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassBookResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy extends StandbyPassBookResponseV3 implements io.realm.internal.o, InterfaceC1570m1 {
    private static final OsObjectSchemaInfo d = en();
    private a b;
    private J<StandbyPassBookResponseV3> c;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("standard", "standard", osSchemaInfo.b("StandbyPassBookResponseV3"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy() {
        this.c.k();
    }

    public static StandbyPassBookResponseV3 an(M m, a aVar, StandbyPassBookResponseV3 standbyPassBookResponseV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(standbyPassBookResponseV3);
        if (oVar != null) {
            return (StandbyPassBookResponseV3) oVar;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassbookresponsev3realmproxyKn = kn(m, new OsObjectBuilder(m.n1(StandbyPassBookResponseV3.class), set).o1());
        map.put(standbyPassBookResponseV3, jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassbookresponsev3realmproxyKn);
        FastPassStandardV2 standard = standbyPassBookResponseV3.getStandard();
        if (standard == null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassbookresponsev3realmproxyKn.p3(null);
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassbookresponsev3realmproxyKn;
        }
        FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) map.get(standard);
        if (fastPassStandardV2 != null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassbookresponsev3realmproxyKn.p3(fastPassStandardV2);
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassbookresponsev3realmproxyKn;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassbookresponsev3realmproxyKn.p3(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.a) m.Y().h(FastPassStandardV2.class), standard, z, map, set));
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassbookresponsev3realmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassBookResponseV3 bn(M m, a aVar, StandbyPassBookResponseV3 standbyPassBookResponseV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((standbyPassBookResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassBookResponseV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassBookResponseV3;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return standbyPassBookResponseV3;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(standbyPassBookResponseV3);
        return z2 != null ? (StandbyPassBookResponseV3) z2 : an(m, aVar, standbyPassBookResponseV3, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassBookResponseV3 dn(StandbyPassBookResponseV3 standbyPassBookResponseV3, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        StandbyPassBookResponseV3 standbyPassBookResponseV4;
        if (i > i2 || standbyPassBookResponseV3 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(standbyPassBookResponseV3);
        if (aVar == null) {
            standbyPassBookResponseV4 = new StandbyPassBookResponseV3();
            map.put(standbyPassBookResponseV3, new io.realm.internal.o.a<>(i, standbyPassBookResponseV4));
        } else {
            if (i >= aVar.a) {
                return (StandbyPassBookResponseV3) aVar.b;
            }
            StandbyPassBookResponseV3 standbyPassBookResponseV5 = (StandbyPassBookResponseV3) aVar.b;
            aVar.a = i;
            standbyPassBookResponseV4 = standbyPassBookResponseV5;
        }
        standbyPassBookResponseV4.p3(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.jn(standbyPassBookResponseV3.getStandard(), i + 1, i2, map));
        return standbyPassBookResponseV4;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "StandbyPassBookResponseV3", false, 1, 0);
        bVar.a("", "standard", RealmFieldType.OBJECT, "FastPassStandardV2");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, StandbyPassBookResponseV3 standbyPassBookResponseV3, Map<Z, Long> map) {
        if ((standbyPassBookResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassBookResponseV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassBookResponseV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassBookResponseV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassBookResponseV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassBookResponseV3, Long.valueOf(jCreateRow));
        FastPassStandardV2 standard = standbyPassBookResponseV3.getStandard();
        if (standard != null) {
            Long lValueOf = map.get(standard);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.mn(m, standard, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassBookResponseV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassBookResponseV3.class);
        while (it.hasNext()) {
            StandbyPassBookResponseV3 standbyPassBookResponseV3 = (StandbyPassBookResponseV3) it.next();
            if (!map.containsKey(standbyPassBookResponseV3)) {
                if ((standbyPassBookResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassBookResponseV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassBookResponseV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassBookResponseV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassBookResponseV3, Long.valueOf(jCreateRow));
                FastPassStandardV2 standard = standbyPassBookResponseV3.getStandard();
                if (standard != null) {
                    Long lValueOf = map.get(standard);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.mn(m, standard, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, StandbyPassBookResponseV3 standbyPassBookResponseV3, Map<Z, Long> map) {
        if ((standbyPassBookResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassBookResponseV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassBookResponseV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassBookResponseV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassBookResponseV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassBookResponseV3, Long.valueOf(jCreateRow));
        FastPassStandardV2 standard = standbyPassBookResponseV3.getStandard();
        if (standard == null) {
            Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
            return jCreateRow;
        }
        Long lValueOf = map.get(standard);
        if (lValueOf == null) {
            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.on(m, standard, map));
        }
        Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassBookResponseV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassBookResponseV3.class);
        while (it.hasNext()) {
            StandbyPassBookResponseV3 standbyPassBookResponseV3 = (StandbyPassBookResponseV3) it.next();
            if (!map.containsKey(standbyPassBookResponseV3)) {
                if ((standbyPassBookResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassBookResponseV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassBookResponseV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassBookResponseV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassBookResponseV3, Long.valueOf(jCreateRow));
                FastPassStandardV2 standard = standbyPassBookResponseV3.getStandard();
                if (standard != null) {
                    Long lValueOf = map.get(standard);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.on(m, standard, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(StandbyPassBookResponseV3.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassbookresponsev3realmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassBookResponseV3RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassbookresponsev3realmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<StandbyPassBookResponseV3> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassBookResponseV3, io.realm.InterfaceC1570m1
    /* JADX INFO: renamed from: U3 */
    public FastPassStandardV2 getStandard() {
        this.c.e().i();
        if (this.c.f().N(this.b.e)) {
            return null;
        }
        return (FastPassStandardV2) this.c.e().Q(FastPassStandardV2.class, this.c.f().q(this.b.e), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassBookResponseV3, io.realm.InterfaceC1570m1
    public void p3(FastPassStandardV2 fastPassStandardV2) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.c.e();
        if (!this.c.g()) {
            this.c.e().i();
            if (fastPassStandardV2 == 0) {
                this.c.f().J(this.b.e);
                return;
            } else {
                this.c.b(fastPassStandardV2);
                this.c.f().i(this.b.e, ((io.realm.internal.o) fastPassStandardV2).wd().f().T());
                return;
            }
        }
        if (this.c.c()) {
            if (this.c.d().contains("standard")) {
                abstractC1490c0 = fastPassStandardV2;
                return;
            }
            if (fastPassStandardV2 != 0) {
                boolean zWm = AbstractC1490c0.Wm(fastPassStandardV2);
                abstractC1490c0 = fastPassStandardV2;
                if (!zWm) {
                    abstractC1490c0 = (FastPassStandardV2) m.Z0(fastPassStandardV2, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.c.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.b.e);
            } else {
                this.c.b(abstractC1490c0);
                qVarF.b().L(this.b.e, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
