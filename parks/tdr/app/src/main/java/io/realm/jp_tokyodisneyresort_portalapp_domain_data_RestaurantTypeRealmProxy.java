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
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy extends RestaurantType implements io.realm.internal.o, I3 {
    private static final OsObjectSchemaInfo g = gn();
    private a e;
    private J<RestaurantType> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("RestaurantType");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("restaurantTypeValueValue", "restaurantTypeValueValue", osObjectSchemaInfoB);
            this.h = a("text", "text", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy() {
        this.f.k();
    }

    public static RestaurantType cn(M m, a aVar, RestaurantType restaurantType, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(restaurantType);
        if (oVar != null) {
            return (RestaurantType) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RestaurantType.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(restaurantType.getId()));
        osObjectBuilder.n1(aVar.f, restaurantType.getName());
        osObjectBuilder.n1(aVar.g, restaurantType.getRestaurantTypeValueValue());
        osObjectBuilder.n1(aVar.h, restaurantType.getText());
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restauranttyperealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(restaurantType, jp_tokyodisneyresort_portalapp_domain_data_restauranttyperealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_restauranttyperealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RestaurantType dn(M m, a aVar, RestaurantType restaurantType, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((restaurantType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantType;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return restaurantType;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(restaurantType);
        if (oVar2 != null) {
            return (RestaurantType) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restauranttyperealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(RestaurantType.class);
            long jG = tableN1.g(aVar.e, restaurantType.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_restauranttyperealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy();
                    map.put(restaurantType, jp_tokyodisneyresort_portalapp_domain_data_restauranttyperealmproxy);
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
        return z2 ? nn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_restauranttyperealmproxy, restaurantType, map, set) : cn(m, aVar, restaurantType, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RestaurantType fn(RestaurantType restaurantType, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RestaurantType restaurantType2;
        if (i > i2 || restaurantType == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(restaurantType);
        if (aVar == null) {
            restaurantType2 = new RestaurantType();
            map.put(restaurantType, new io.realm.internal.o.a<>(i, restaurantType2));
        } else {
            if (i >= aVar.a) {
                return (RestaurantType) aVar.b;
            }
            RestaurantType restaurantType3 = (RestaurantType) aVar.b;
            aVar.a = i;
            restaurantType2 = restaurantType3;
        }
        restaurantType2.d(restaurantType.getId());
        restaurantType2.b(restaurantType.getName());
        restaurantType2.Vg(restaurantType.getRestaurantTypeValueValue());
        restaurantType2.i5(restaurantType.getText());
        return restaurantType2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RestaurantType", false, 4, 0);
        bVar.b("", "id", RealmFieldType.INTEGER, true, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType, false, false, false);
        bVar.b("", "restaurantTypeValueValue", realmFieldType, false, false, false);
        bVar.b("", "text", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, RestaurantType restaurantType, Map<Z, Long> map) {
        if ((restaurantType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantType;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RestaurantType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantType.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(restaurantType.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurantType.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(restaurantType.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(restaurantType, Long.valueOf(jNativeFindFirstInt));
        String name = restaurantType.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String restaurantTypeValueValue = restaurantType.getRestaurantTypeValueValue();
        if (restaurantTypeValueValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, restaurantTypeValueValue, false);
        }
        String text = restaurantType.getText();
        if (text != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, text, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RestaurantType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantType.class);
        long j = aVar.e;
        while (it.hasNext()) {
            RestaurantType restaurantType = (RestaurantType) it.next();
            if (!map.containsKey(restaurantType)) {
                if ((restaurantType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantType)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurantType;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurantType, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(restaurantType.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurantType.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(restaurantType.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(restaurantType, Long.valueOf(jNativeFindFirstInt));
                String name = restaurantType.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String restaurantTypeValueValue = restaurantType.getRestaurantTypeValueValue();
                if (restaurantTypeValueValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, restaurantTypeValueValue, false);
                }
                String text = restaurantType.getText();
                if (text != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, text, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, RestaurantType restaurantType, Map<Z, Long> map) {
        if ((restaurantType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantType;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RestaurantType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantType.class);
        long j = aVar.e;
        restaurantType.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurantType.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(restaurantType.getId()));
        }
        map.put(restaurantType, Long.valueOf(jNativeFindFirstInt));
        String name = restaurantType.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String restaurantTypeValueValue = restaurantType.getRestaurantTypeValueValue();
        if (restaurantTypeValueValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, restaurantTypeValueValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String text = restaurantType.getText();
        if (text != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, text, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RestaurantType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantType.class);
        long j = aVar.e;
        while (it.hasNext()) {
            RestaurantType restaurantType = (RestaurantType) it.next();
            if (!map.containsKey(restaurantType)) {
                if ((restaurantType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantType)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurantType;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurantType, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                restaurantType.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurantType.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(restaurantType.getId()));
                }
                map.put(restaurantType, Long.valueOf(jNativeFindFirstInt));
                String name = restaurantType.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String restaurantTypeValueValue = restaurantType.getRestaurantTypeValueValue();
                if (restaurantTypeValueValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, restaurantTypeValueValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String text = restaurantType.getText();
                if (text != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, text, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RestaurantType.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restauranttyperealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_restauranttyperealmproxy;
    }

    static RestaurantType nn(M m, a aVar, RestaurantType restaurantType, RestaurantType restaurantType2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RestaurantType.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(restaurantType2.getId()));
        osObjectBuilder.n1(aVar.f, restaurantType2.getName());
        osObjectBuilder.n1(aVar.g, restaurantType2.getRestaurantTypeValueValue());
        osObjectBuilder.n1(aVar.h, restaurantType2.getText());
        osObjectBuilder.p1();
        return restaurantType;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<RestaurantType> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantType, io.realm.I3
    public void Vg(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.g);
                return;
            } else {
                this.f.f().a(this.e.g, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantType, io.realm.I3
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.f.e().i();
        return this.f.f().E(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantType, io.realm.I3
    public void b(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.f);
                return;
            } else {
                this.f.f().a(this.e.f, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantType, io.realm.I3
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantType, io.realm.I3
    public void d(long j) {
        if (this.f.g()) {
            return;
        }
        this.f.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantType, io.realm.I3
    public void i5(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.h);
                return;
            } else {
                this.f.f().a(this.e.h, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantType, io.realm.I3
    /* JADX INFO: renamed from: ig */
    public String getRestaurantTypeValueValue() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantType, io.realm.I3
    /* JADX INFO: renamed from: x4 */
    public String getText() {
        this.f.e().i();
        return this.f.f().O(this.e.h);
    }
}
