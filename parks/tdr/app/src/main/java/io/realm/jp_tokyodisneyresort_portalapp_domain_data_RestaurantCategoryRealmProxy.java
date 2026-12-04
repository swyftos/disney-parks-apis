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
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy extends RestaurantCategory implements io.realm.internal.o, B3 {
    private static final OsObjectSchemaInfo h = fn();
    private a f;
    private J<RestaurantCategory> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("RestaurantCategory");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("weight", "weight", osObjectSchemaInfoB);
            this.h = a("displayFlavor", "displayFlavor", osObjectSchemaInfoB);
            this.i = a("isSnack", "isSnack", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy() {
        this.g.k();
    }

    public static RestaurantCategory bn(M m, a aVar, RestaurantCategory restaurantCategory, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(restaurantCategory);
        if (oVar != null) {
            return (RestaurantCategory) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RestaurantCategory.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(restaurantCategory.getId()));
        osObjectBuilder.n1(aVar.f, restaurantCategory.getName());
        osObjectBuilder.i1(aVar.g, Long.valueOf(restaurantCategory.getWeight()));
        osObjectBuilder.b1(aVar.h, Boolean.valueOf(restaurantCategory.getDisplayFlavor()));
        osObjectBuilder.b1(aVar.i, Boolean.valueOf(restaurantCategory.getIsSnack()));
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantcategoryrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(restaurantCategory, jp_tokyodisneyresort_portalapp_domain_data_restaurantcategoryrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_restaurantcategoryrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RestaurantCategory cn(M m, a aVar, RestaurantCategory restaurantCategory, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((restaurantCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantCategory;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return restaurantCategory;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(restaurantCategory);
        if (oVar2 != null) {
            return (RestaurantCategory) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantcategoryrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(RestaurantCategory.class);
            long jG = tableN1.g(aVar.e, restaurantCategory.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_restaurantcategoryrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy();
                    map.put(restaurantCategory, jp_tokyodisneyresort_portalapp_domain_data_restaurantcategoryrealmproxy);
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
        return z2 ? mn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_restaurantcategoryrealmproxy, restaurantCategory, map, set) : bn(m, aVar, restaurantCategory, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RestaurantCategory en(RestaurantCategory restaurantCategory, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RestaurantCategory restaurantCategory2;
        if (i > i2 || restaurantCategory == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(restaurantCategory);
        if (aVar == null) {
            restaurantCategory2 = new RestaurantCategory();
            map.put(restaurantCategory, new io.realm.internal.o.a<>(i, restaurantCategory2));
        } else {
            if (i >= aVar.a) {
                return (RestaurantCategory) aVar.b;
            }
            RestaurantCategory restaurantCategory3 = (RestaurantCategory) aVar.b;
            aVar.a = i;
            restaurantCategory2 = restaurantCategory3;
        }
        restaurantCategory2.d(restaurantCategory.getId());
        restaurantCategory2.b(restaurantCategory.getName());
        restaurantCategory2.h(restaurantCategory.getWeight());
        restaurantCategory2.E9(restaurantCategory.getDisplayFlavor());
        restaurantCategory2.sm(restaurantCategory.getIsSnack());
        return restaurantCategory2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RestaurantCategory", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        bVar.b("", "name", RealmFieldType.STRING, false, false, true);
        bVar.b("", "weight", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.BOOLEAN;
        bVar.b("", "displayFlavor", realmFieldType2, false, false, true);
        bVar.b("", "isSnack", realmFieldType2, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, RestaurantCategory restaurantCategory, Map<Z, Long> map) {
        if ((restaurantCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantCategory;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RestaurantCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantCategory.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(restaurantCategory.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurantCategory.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(restaurantCategory.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(restaurantCategory, Long.valueOf(jNativeFindFirstInt));
        String name = restaurantCategory.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, restaurantCategory.getWeight(), false);
        Table.nativeSetBoolean(nativePtr, aVar.h, jNativeFindFirstInt, restaurantCategory.getDisplayFlavor(), false);
        Table.nativeSetBoolean(nativePtr, aVar.i, jNativeFindFirstInt, restaurantCategory.getIsSnack(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RestaurantCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantCategory.class);
        long j = aVar.e;
        while (it.hasNext()) {
            RestaurantCategory restaurantCategory = (RestaurantCategory) it.next();
            if (!map.containsKey(restaurantCategory)) {
                if ((restaurantCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantCategory)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurantCategory;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurantCategory, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(restaurantCategory.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurantCategory.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(restaurantCategory.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(restaurantCategory, Long.valueOf(jNativeFindFirstInt));
                String name = restaurantCategory.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, restaurantCategory.getWeight(), false);
                Table.nativeSetBoolean(nativePtr, aVar.h, jNativeFindFirstInt, restaurantCategory.getDisplayFlavor(), false);
                Table.nativeSetBoolean(nativePtr, aVar.i, jNativeFindFirstInt, restaurantCategory.getIsSnack(), false);
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, RestaurantCategory restaurantCategory, Map<Z, Long> map) {
        if ((restaurantCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantCategory;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RestaurantCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantCategory.class);
        long j = aVar.e;
        restaurantCategory.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurantCategory.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(restaurantCategory.getId()));
        }
        map.put(restaurantCategory, Long.valueOf(jNativeFindFirstInt));
        String name = restaurantCategory.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, restaurantCategory.getWeight(), false);
        Table.nativeSetBoolean(nativePtr, aVar.h, jNativeFindFirstInt, restaurantCategory.getDisplayFlavor(), false);
        Table.nativeSetBoolean(nativePtr, aVar.i, jNativeFindFirstInt, restaurantCategory.getIsSnack(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RestaurantCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantCategory.class);
        long j = aVar.e;
        while (it.hasNext()) {
            RestaurantCategory restaurantCategory = (RestaurantCategory) it.next();
            if (!map.containsKey(restaurantCategory)) {
                if ((restaurantCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantCategory)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurantCategory;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurantCategory, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                restaurantCategory.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurantCategory.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(restaurantCategory.getId()));
                }
                map.put(restaurantCategory, Long.valueOf(jNativeFindFirstInt));
                String name = restaurantCategory.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, restaurantCategory.getWeight(), false);
                Table.nativeSetBoolean(nativePtr, aVar.h, jNativeFindFirstInt, restaurantCategory.getDisplayFlavor(), false);
                Table.nativeSetBoolean(nativePtr, aVar.i, jNativeFindFirstInt, restaurantCategory.getIsSnack(), false);
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RestaurantCategory.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantcategoryrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_restaurantcategoryrealmproxy;
    }

    static RestaurantCategory mn(M m, a aVar, RestaurantCategory restaurantCategory, RestaurantCategory restaurantCategory2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RestaurantCategory.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(restaurantCategory2.getId()));
        osObjectBuilder.n1(aVar.f, restaurantCategory2.getName());
        osObjectBuilder.i1(aVar.g, Long.valueOf(restaurantCategory2.getWeight()));
        osObjectBuilder.b1(aVar.h, Boolean.valueOf(restaurantCategory2.getDisplayFlavor()));
        osObjectBuilder.b1(aVar.i, Boolean.valueOf(restaurantCategory2.getIsSnack()));
        osObjectBuilder.p1();
        return restaurantCategory;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory, io.realm.B3
    public void E9(boolean z) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().x(this.f.h, z);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().I(this.f.h, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory, io.realm.B3
    /* JADX INFO: renamed from: I9 */
    public boolean getDisplayFlavor() {
        this.g.e().i();
        return this.g.f().D(this.f.h);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<RestaurantCategory> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory, io.realm.B3
    /* JADX INFO: renamed from: O7 */
    public boolean getIsSnack() {
        this.g.e().i();
        return this.g.f().D(this.f.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory, io.realm.B3
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.g.e().i();
        return this.g.f().E(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory, io.realm.B3
    public void b(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.g.f().a(this.f.f, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.f.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory, io.realm.B3
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory, io.realm.B3
    public void d(long j) {
        if (this.g.g()) {
            return;
        }
        this.g.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory, io.realm.B3
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.g.e().i();
        return this.g.f().E(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory, io.realm.B3
    public void h(long j) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().j(this.f.g, j);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().M(this.f.g, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory, io.realm.B3
    public void sm(boolean z) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().x(this.f.i, z);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().I(this.f.i, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }
}
