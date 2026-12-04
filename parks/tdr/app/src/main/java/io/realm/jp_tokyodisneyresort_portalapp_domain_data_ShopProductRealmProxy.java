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
import jp.tokyodisneyresort.portalapp.domain.data.ShopProduct;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy extends ShopProduct implements io.realm.internal.o, S3 {
    private static final OsObjectSchemaInfo f = dn();
    private a d;
    private J<ShopProduct> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ShopProduct");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("weight", "weight", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy() {
        this.e.k();
    }

    public static ShopProduct Zm(M m, a aVar, ShopProduct shopProduct, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(shopProduct);
        if (oVar != null) {
            return (ShopProduct) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ShopProduct.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(shopProduct.getId()));
        osObjectBuilder.n1(aVar.f, shopProduct.getName());
        osObjectBuilder.i1(aVar.g, Long.valueOf(shopProduct.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy jp_tokyodisneyresort_portalapp_domain_data_shopproductrealmproxyJn = jn(m, osObjectBuilder.o1());
        map.put(shopProduct, jp_tokyodisneyresort_portalapp_domain_data_shopproductrealmproxyJn);
        return jp_tokyodisneyresort_portalapp_domain_data_shopproductrealmproxyJn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ShopProduct an(M m, a aVar, ShopProduct shopProduct, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((shopProduct instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopProduct)) {
            io.realm.internal.o oVar = (io.realm.internal.o) shopProduct;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return shopProduct;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(shopProduct);
        if (oVar2 != null) {
            return (ShopProduct) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy jp_tokyodisneyresort_portalapp_domain_data_shopproductrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(ShopProduct.class);
            long jG = tableN1.g(aVar.e, shopProduct.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_shopproductrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy();
                    map.put(shopProduct, jp_tokyodisneyresort_portalapp_domain_data_shopproductrealmproxy);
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
        return z2 ? kn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_shopproductrealmproxy, shopProduct, map, set) : Zm(m, aVar, shopProduct, z, map, set);
    }

    public static a bn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ShopProduct cn(ShopProduct shopProduct, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ShopProduct shopProduct2;
        if (i > i2 || shopProduct == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(shopProduct);
        if (aVar == null) {
            shopProduct2 = new ShopProduct();
            map.put(shopProduct, new io.realm.internal.o.a<>(i, shopProduct2));
        } else {
            if (i >= aVar.a) {
                return (ShopProduct) aVar.b;
            }
            ShopProduct shopProduct3 = (ShopProduct) aVar.b;
            aVar.a = i;
            shopProduct2 = shopProduct3;
        }
        shopProduct2.d(shopProduct.getId());
        shopProduct2.b(shopProduct.getName());
        shopProduct2.h(shopProduct.getWeight());
        return shopProduct2;
    }

    private static OsObjectSchemaInfo dn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ShopProduct", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        bVar.b("", "name", RealmFieldType.STRING, false, false, true);
        bVar.b("", "weight", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo en() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long fn(M m, ShopProduct shopProduct, Map<Z, Long> map) {
        if ((shopProduct instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopProduct)) {
            io.realm.internal.o oVar = (io.realm.internal.o) shopProduct;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ShopProduct.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShopProduct.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(shopProduct.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, shopProduct.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(shopProduct.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(shopProduct, Long.valueOf(jNativeFindFirstInt));
        String name = shopProduct.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, shopProduct.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void gn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ShopProduct.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShopProduct.class);
        long j = aVar.e;
        while (it.hasNext()) {
            ShopProduct shopProduct = (ShopProduct) it.next();
            if (!map.containsKey(shopProduct)) {
                if ((shopProduct instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopProduct)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) shopProduct;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(shopProduct, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(shopProduct.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, shopProduct.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(shopProduct.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(shopProduct, Long.valueOf(jNativeFindFirstInt));
                String name = shopProduct.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, shopProduct.getWeight(), false);
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, ShopProduct shopProduct, Map<Z, Long> map) {
        if ((shopProduct instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopProduct)) {
            io.realm.internal.o oVar = (io.realm.internal.o) shopProduct;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ShopProduct.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShopProduct.class);
        long j = aVar.e;
        shopProduct.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, shopProduct.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(shopProduct.getId()));
        }
        map.put(shopProduct, Long.valueOf(jNativeFindFirstInt));
        String name = shopProduct.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, shopProduct.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ShopProduct.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShopProduct.class);
        long j = aVar.e;
        while (it.hasNext()) {
            ShopProduct shopProduct = (ShopProduct) it.next();
            if (!map.containsKey(shopProduct)) {
                if ((shopProduct instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopProduct)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) shopProduct;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(shopProduct, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                shopProduct.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, shopProduct.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(shopProduct.getId()));
                }
                map.put(shopProduct, Long.valueOf(jNativeFindFirstInt));
                String name = shopProduct.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, shopProduct.getWeight(), false);
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy jn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ShopProduct.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy jp_tokyodisneyresort_portalapp_domain_data_shopproductrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_shopproductrealmproxy;
    }

    static ShopProduct kn(M m, a aVar, ShopProduct shopProduct, ShopProduct shopProduct2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ShopProduct.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(shopProduct2.getId()));
        osObjectBuilder.n1(aVar.f, shopProduct2.getName());
        osObjectBuilder.i1(aVar.g, Long.valueOf(shopProduct2.getWeight()));
        osObjectBuilder.p1();
        return shopProduct;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<ShopProduct> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopProduct, io.realm.S3
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.e.e().i();
        return this.e.f().E(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopProduct, io.realm.S3
    public void b(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.e.f().a(this.d.f, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.d.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopProduct, io.realm.S3
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopProduct, io.realm.S3
    public void d(long j) {
        if (this.e.g()) {
            return;
        }
        this.e.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopProduct, io.realm.S3
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.e.e().i();
        return this.e.f().E(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopProduct, io.realm.S3
    public void h(long j) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().j(this.d.g, j);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().M(this.d.g, qVarF.T(), j, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
