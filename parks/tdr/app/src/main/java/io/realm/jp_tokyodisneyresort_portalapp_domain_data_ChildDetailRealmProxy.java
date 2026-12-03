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
import jp.tokyodisneyresort.portalapp.domain.data.ChildDetail;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy extends ChildDetail implements io.realm.internal.o, F1 {
    private static final OsObjectSchemaInfo f = fn();
    private a d;
    private J<ChildDetail> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ChildDetail");
            this.e = a("order", "order", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("age", "age", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy() {
        this.e.k();
    }

    public static ChildDetail bn(M m, a aVar, ChildDetail childDetail, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(childDetail);
        if (oVar != null) {
            return (ChildDetail) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ChildDetail.class), set);
        osObjectBuilder.h1(aVar.e, Integer.valueOf(childDetail.getOrder()));
        osObjectBuilder.n1(aVar.f, childDetail.getName());
        osObjectBuilder.n1(aVar.g, childDetail.getAge());
        jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy jp_tokyodisneyresort_portalapp_domain_data_childdetailrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(childDetail, jp_tokyodisneyresort_portalapp_domain_data_childdetailrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_childdetailrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ChildDetail cn(M m, a aVar, ChildDetail childDetail, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((childDetail instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(childDetail)) {
            io.realm.internal.o oVar = (io.realm.internal.o) childDetail;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return childDetail;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(childDetail);
        return z2 != null ? (ChildDetail) z2 : bn(m, aVar, childDetail, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ChildDetail en(ChildDetail childDetail, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ChildDetail childDetail2;
        if (i > i2 || childDetail == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(childDetail);
        if (aVar == null) {
            childDetail2 = new ChildDetail();
            map.put(childDetail, new io.realm.internal.o.a<>(i, childDetail2));
        } else {
            if (i >= aVar.a) {
                return (ChildDetail) aVar.b;
            }
            ChildDetail childDetail3 = (ChildDetail) aVar.b;
            aVar.a = i;
            childDetail2 = childDetail3;
        }
        childDetail2.k7(childDetail.getOrder());
        childDetail2.b(childDetail.getName());
        childDetail2.Bf(childDetail.getAge());
        return childDetail2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ChildDetail", false, 3, 0);
        bVar.b("", "order", RealmFieldType.INTEGER, false, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType, false, false, false);
        bVar.b("", "age", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, ChildDetail childDetail, Map<Z, Long> map) {
        if ((childDetail instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(childDetail)) {
            io.realm.internal.o oVar = (io.realm.internal.o) childDetail;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ChildDetail.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ChildDetail.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(childDetail, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, childDetail.getOrder(), false);
        String name = childDetail.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        }
        String age = childDetail.getAge();
        if (age != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, age, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ChildDetail.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ChildDetail.class);
        while (it.hasNext()) {
            ChildDetail childDetail = (ChildDetail) it.next();
            if (!map.containsKey(childDetail)) {
                if ((childDetail instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(childDetail)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) childDetail;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(childDetail, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(childDetail, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, childDetail.getOrder(), false);
                String name = childDetail.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                }
                String age = childDetail.getAge();
                if (age != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, age, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, ChildDetail childDetail, Map<Z, Long> map) {
        if ((childDetail instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(childDetail)) {
            io.realm.internal.o oVar = (io.realm.internal.o) childDetail;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ChildDetail.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ChildDetail.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(childDetail, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, childDetail.getOrder(), false);
        String name = childDetail.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String age = childDetail.getAge();
        if (age != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, age, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ChildDetail.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ChildDetail.class);
        while (it.hasNext()) {
            ChildDetail childDetail = (ChildDetail) it.next();
            if (!map.containsKey(childDetail)) {
                if ((childDetail instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(childDetail)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) childDetail;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(childDetail, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(childDetail, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, childDetail.getOrder(), false);
                String name = childDetail.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String age = childDetail.getAge();
                if (age != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, age, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ChildDetail.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy jp_tokyodisneyresort_portalapp_domain_data_childdetailrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_childdetailrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ChildDetail, io.realm.F1
    public void Bf(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.g);
                return;
            } else {
                this.e.f().a(this.d.g, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<ChildDetail> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ChildDetail, io.realm.F1
    /* JADX INFO: renamed from: Z9 */
    public int getOrder() {
        this.e.e().i();
        return (int) this.e.f().E(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ChildDetail, io.realm.F1
    public void b(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.f);
                return;
            } else {
                this.e.f().a(this.d.f, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ChildDetail, io.realm.F1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ChildDetail, io.realm.F1
    public void k7(int i) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().j(this.d.e, i);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().M(this.d.e, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ChildDetail, io.realm.F1
    /* JADX INFO: renamed from: ub */
    public String getAge() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
