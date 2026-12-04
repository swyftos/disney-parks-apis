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
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantOption;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy extends RestaurantOption implements io.realm.internal.o, E3 {
    private static final OsObjectSchemaInfo e = dn();
    private a c;
    private J<RestaurantOption> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("RestaurantOption");
            this.e = a("name", "name", osObjectSchemaInfoB);
            this.f = a("weight", "weight", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy() {
        this.d.k();
    }

    public static RestaurantOption Zm(M m, a aVar, RestaurantOption restaurantOption, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(restaurantOption);
        if (oVar != null) {
            return (RestaurantOption) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RestaurantOption.class), set);
        osObjectBuilder.n1(aVar.e, restaurantOption.getName());
        osObjectBuilder.i1(aVar.f, Long.valueOf(restaurantOption.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantoptionrealmproxyJn = jn(m, osObjectBuilder.o1());
        map.put(restaurantOption, jp_tokyodisneyresort_portalapp_domain_data_restaurantoptionrealmproxyJn);
        return jp_tokyodisneyresort_portalapp_domain_data_restaurantoptionrealmproxyJn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RestaurantOption an(M m, a aVar, RestaurantOption restaurantOption, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((restaurantOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantOption;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return restaurantOption;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(restaurantOption);
        return z2 != null ? (RestaurantOption) z2 : Zm(m, aVar, restaurantOption, z, map, set);
    }

    public static a bn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RestaurantOption cn(RestaurantOption restaurantOption, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RestaurantOption restaurantOption2;
        if (i > i2 || restaurantOption == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(restaurantOption);
        if (aVar == null) {
            restaurantOption2 = new RestaurantOption();
            map.put(restaurantOption, new io.realm.internal.o.a<>(i, restaurantOption2));
        } else {
            if (i >= aVar.a) {
                return (RestaurantOption) aVar.b;
            }
            RestaurantOption restaurantOption3 = (RestaurantOption) aVar.b;
            aVar.a = i;
            restaurantOption2 = restaurantOption3;
        }
        restaurantOption2.b(restaurantOption.getName());
        restaurantOption2.h(restaurantOption.getWeight());
        return restaurantOption2;
    }

    private static OsObjectSchemaInfo dn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RestaurantOption", false, 2, 0);
        bVar.b("", "name", RealmFieldType.STRING, false, false, true);
        bVar.b("", "weight", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo en() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long fn(M m, RestaurantOption restaurantOption, Map<Z, Long> map) {
        if ((restaurantOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantOption;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RestaurantOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantOption.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(restaurantOption, Long.valueOf(jCreateRow));
        String name = restaurantOption.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, restaurantOption.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void gn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RestaurantOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantOption.class);
        while (it.hasNext()) {
            RestaurantOption restaurantOption = (RestaurantOption) it.next();
            if (!map.containsKey(restaurantOption)) {
                if ((restaurantOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantOption)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurantOption;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurantOption, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(restaurantOption, Long.valueOf(jCreateRow));
                String name = restaurantOption.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, restaurantOption.getWeight(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, RestaurantOption restaurantOption, Map<Z, Long> map) {
        if ((restaurantOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantOption;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RestaurantOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantOption.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(restaurantOption, Long.valueOf(jCreateRow));
        String name = restaurantOption.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, restaurantOption.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RestaurantOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantOption.class);
        while (it.hasNext()) {
            RestaurantOption restaurantOption = (RestaurantOption) it.next();
            if (!map.containsKey(restaurantOption)) {
                if ((restaurantOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantOption)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurantOption;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurantOption, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(restaurantOption, Long.valueOf(jCreateRow));
                String name = restaurantOption.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, restaurantOption.getWeight(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy jn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RestaurantOption.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantoptionrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_restaurantoptionrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<RestaurantOption> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantOption, io.realm.E3
    public void b(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantOption, io.realm.E3
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantOption, io.realm.E3
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.d.e().i();
        return this.d.f().E(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantOption, io.realm.E3
    public void h(long j) {
        if (!this.d.g()) {
            this.d.e().i();
            this.d.f().j(this.c.f, j);
        } else if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            qVarF.b().M(this.c.f, qVarF.T(), j, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
