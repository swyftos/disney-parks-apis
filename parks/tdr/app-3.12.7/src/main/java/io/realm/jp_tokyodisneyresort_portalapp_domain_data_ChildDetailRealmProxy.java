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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy extends ChildDetail implements io.realm.internal.o, G1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35502f = Ln();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f35503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private J<ChildDetail> f35504e;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35505e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35506f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35507g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ChildDetail");
            this.f35505e = a("order", "order", osObjectSchemaInfoB);
            this.f35506f = a("name", "name", osObjectSchemaInfoB);
            this.f35507g = a("age", "age", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35505e = aVar.f35505e;
            aVar2.f35506f = aVar.f35506f;
            aVar2.f35507g = aVar.f35507g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy() {
        this.f35504e.k();
    }

    public static ChildDetail Hn(M m10, a aVar, ChildDetail childDetail, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(childDetail);
        if (oVar != null) {
            return (ChildDetail) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(ChildDetail.class), set);
        osObjectBuilder.h1(aVar.f35505e, Integer.valueOf(childDetail.getOrder()));
        osObjectBuilder.n1(aVar.f35506f, childDetail.getName());
        osObjectBuilder.n1(aVar.f35507g, childDetail.getAge());
        jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy jp_tokyodisneyresort_portalapp_domain_data_childdetailrealmproxyRn = Rn(m10, osObjectBuilder.o1());
        map.put(childDetail, jp_tokyodisneyresort_portalapp_domain_data_childdetailrealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_childdetailrealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ChildDetail In(M m10, a aVar, ChildDetail childDetail, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((childDetail instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(childDetail)) {
            io.realm.internal.o oVar = (io.realm.internal.o) childDetail;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return childDetail;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(childDetail);
        return z11 != null ? (ChildDetail) z11 : Hn(m10, aVar, childDetail, z10, map, set);
    }

    public static a Jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ChildDetail Kn(ChildDetail childDetail, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        ChildDetail childDetail2;
        if (i10 > i11 || childDetail == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(childDetail);
        if (aVar == null) {
            childDetail2 = new ChildDetail();
            map.put(childDetail, new io.realm.internal.o.a<>(i10, childDetail2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (ChildDetail) aVar.f34853b;
            }
            ChildDetail childDetail3 = (ChildDetail) aVar.f34853b;
            aVar.f34852a = i10;
            childDetail2 = childDetail3;
        }
        childDetail2.l7(childDetail.getOrder());
        childDetail2.b(childDetail.getName());
        childDetail2.Sf(childDetail.getAge());
        return childDetail2;
    }

    private static OsObjectSchemaInfo Ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ChildDetail", false, 3, 0);
        bVar.b("", "order", RealmFieldType.INTEGER, false, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType, false, false, false);
        bVar.b("", "age", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Mn() {
        return f35502f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Nn(M m10, ChildDetail childDetail, Map<Z, Long> map) {
        if ((childDetail instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(childDetail)) {
            io.realm.internal.o oVar = (io.realm.internal.o) childDetail;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(ChildDetail.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ChildDetail.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(childDetail, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.f35505e, jCreateRow, childDetail.getOrder(), false);
        String name = childDetail.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f35506f, jCreateRow, name, false);
        }
        String age = childDetail.getAge();
        if (age != null) {
            Table.nativeSetString(nativePtr, aVar.f35507g, jCreateRow, age, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void On(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(ChildDetail.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ChildDetail.class);
        while (it.hasNext()) {
            ChildDetail childDetail = (ChildDetail) it.next();
            if (!map.containsKey(childDetail)) {
                if ((childDetail instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(childDetail)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) childDetail;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(childDetail, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(childDetail, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.f35505e, jCreateRow, childDetail.getOrder(), false);
                String name = childDetail.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f35506f, jCreateRow, name, false);
                }
                String age = childDetail.getAge();
                if (age != null) {
                    Table.nativeSetString(nativePtr, aVar.f35507g, jCreateRow, age, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, ChildDetail childDetail, Map<Z, Long> map) {
        if ((childDetail instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(childDetail)) {
            io.realm.internal.o oVar = (io.realm.internal.o) childDetail;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(ChildDetail.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ChildDetail.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(childDetail, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.f35505e, jCreateRow, childDetail.getOrder(), false);
        String name = childDetail.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f35506f, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35506f, jCreateRow, false);
        }
        String age = childDetail.getAge();
        if (age != null) {
            Table.nativeSetString(nativePtr, aVar.f35507g, jCreateRow, age, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35507g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(ChildDetail.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ChildDetail.class);
        while (it.hasNext()) {
            ChildDetail childDetail = (ChildDetail) it.next();
            if (!map.containsKey(childDetail)) {
                if ((childDetail instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(childDetail)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) childDetail;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(childDetail, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(childDetail, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.f35505e, jCreateRow, childDetail.getOrder(), false);
                String name = childDetail.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f35506f, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35506f, jCreateRow, false);
                }
                String age = childDetail.getAge();
                if (age != null) {
                    Table.nativeSetString(nativePtr, aVar.f35507g, jCreateRow, age, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35507g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy Rn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(ChildDetail.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy jp_tokyodisneyresort_portalapp_domain_data_childdetailrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ChildDetailRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_childdetailrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ChildDetail, io.realm.G1
    /* JADX INFO: renamed from: Eb */
    public String getAge() {
        this.f35504e.e().i();
        return this.f35504e.f().O(this.f35503d.f35507g);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35504e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ChildDetail, io.realm.G1
    public void Sf(String str) {
        if (!this.f35504e.g()) {
            this.f35504e.e().i();
            if (str == null) {
                this.f35504e.f().n(this.f35503d.f35507g);
                return;
            } else {
                this.f35504e.f().a(this.f35503d.f35507g, str);
                return;
            }
        }
        if (this.f35504e.c()) {
            io.realm.internal.q qVarF = this.f35504e.f();
            if (str == null) {
                qVarF.b().N(this.f35503d.f35507g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35503d.f35507g, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ChildDetail, io.realm.G1
    public void b(String str) {
        if (!this.f35504e.g()) {
            this.f35504e.e().i();
            if (str == null) {
                this.f35504e.f().n(this.f35503d.f35506f);
                return;
            } else {
                this.f35504e.f().a(this.f35503d.f35506f, str);
                return;
            }
        }
        if (this.f35504e.c()) {
            io.realm.internal.q qVarF = this.f35504e.f();
            if (str == null) {
                qVarF.b().N(this.f35503d.f35506f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35503d.f35506f, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ChildDetail, io.realm.G1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.f35504e.e().i();
        return this.f35504e.f().O(this.f35503d.f35506f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ChildDetail, io.realm.G1
    /* JADX INFO: renamed from: ga */
    public int getOrder() {
        this.f35504e.e().i();
        return (int) this.f35504e.f().F(this.f35503d.f35505e);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35504e != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35503d = (a) dVar.c();
        J<ChildDetail> j10 = new J<>(this);
        this.f35504e = j10;
        j10.m(dVar.e());
        this.f35504e.n(dVar.f());
        this.f35504e.j(dVar.b());
        this.f35504e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ChildDetail, io.realm.G1
    public void l7(int i10) {
        if (!this.f35504e.g()) {
            this.f35504e.e().i();
            this.f35504e.f().j(this.f35503d.f35505e, i10);
        } else if (this.f35504e.c()) {
            io.realm.internal.q qVarF = this.f35504e.f();
            qVarF.b().M(this.f35503d.f35505e, qVarF.S(), i10, true);
        }
    }
}
