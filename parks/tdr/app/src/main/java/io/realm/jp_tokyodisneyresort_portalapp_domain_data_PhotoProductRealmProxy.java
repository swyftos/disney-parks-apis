package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy extends PhotoProduct implements io.realm.internal.o, InterfaceC1523h3 {
    private static final OsObjectSchemaInfo g = hn();
    private a d;
    private J<PhotoProduct> e;
    private W<PhotoPrice> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoProduct");
            this.e = a("photoCategoryEnumValue", "photoCategoryEnumValue", osObjectSchemaInfoB);
            this.f = a("prices", "prices", osObjectSchemaInfoB);
            this.g = a("imageUrl", "imageUrl", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy() {
        this.e.k();
    }

    public static PhotoProduct dn(M m, a aVar, PhotoProduct photoProduct, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(photoProduct);
        if (z3 != null) {
            return (PhotoProduct) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoProduct.class), set);
        osObjectBuilder.n1(aVar.e, photoProduct.getPhotoCategoryEnumValue());
        osObjectBuilder.n1(aVar.g, photoProduct.getImageUrl());
        jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photoproductrealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(photoProduct, jp_tokyodisneyresort_portalapp_domain_data_photoproductrealmproxyNn);
        W<PhotoPrice> prices = photoProduct.getPrices();
        if (prices != null) {
            W<PhotoPrice> prices2 = jp_tokyodisneyresort_portalapp_domain_data_photoproductrealmproxyNn.getPrices();
            prices2.clear();
            int i = 0;
            while (i < prices.size()) {
                PhotoPrice photoPrice = prices.get(i);
                PhotoPrice photoPrice2 = (PhotoPrice) map.get(photoPrice);
                if (photoPrice2 != null) {
                    prices2.add(photoPrice2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    prices2.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.a) m.Y().h(PhotoPrice.class), photoPrice, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_photoproductrealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoProduct en(M m, a aVar, PhotoProduct photoProduct, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoProduct instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoProduct)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoProduct;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoProduct;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoProduct);
        return z2 != null ? (PhotoProduct) z2 : dn(m, aVar, photoProduct, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoProduct gn(PhotoProduct photoProduct, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoProduct photoProduct2;
        if (i > i2 || photoProduct == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoProduct);
        if (aVar == null) {
            photoProduct2 = new PhotoProduct();
            map.put(photoProduct, new io.realm.internal.o.a<>(i, photoProduct2));
        } else {
            if (i >= aVar.a) {
                return (PhotoProduct) aVar.b;
            }
            PhotoProduct photoProduct3 = (PhotoProduct) aVar.b;
            aVar.a = i;
            photoProduct2 = photoProduct3;
        }
        photoProduct2.A5(photoProduct.getPhotoCategoryEnumValue());
        if (i == i2) {
            photoProduct2.M5(null);
        } else {
            W<PhotoPrice> prices = photoProduct.getPrices();
            W<PhotoPrice> w = new W<>();
            photoProduct2.M5(w);
            int i3 = i + 1;
            int size = prices.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.gn(prices.get(i4), i3, i2, map));
            }
        }
        photoProduct2.K0(photoProduct.getImageUrl());
        return photoProduct2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoProduct", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "photoCategoryEnumValue", realmFieldType, false, false, true);
        bVar.a("", "prices", RealmFieldType.LIST, "PhotoPrice");
        bVar.b("", "imageUrl", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PhotoProduct photoProduct, Map<Z, Long> map) {
        if ((photoProduct instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoProduct)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoProduct;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoProduct.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoProduct.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoProduct, Long.valueOf(jCreateRow));
        String photoCategoryEnumValue = photoProduct.getPhotoCategoryEnumValue();
        if (photoCategoryEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoCategoryEnumValue, false);
        }
        W<PhotoPrice> prices = photoProduct.getPrices();
        if (prices != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (PhotoPrice photoPrice : prices) {
                Long lValueOf = map.get(photoPrice);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.jn(m, photoPrice, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        String imageUrl = photoProduct.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, imageUrl, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoProduct.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoProduct.class);
        while (it.hasNext()) {
            PhotoProduct photoProduct = (PhotoProduct) it.next();
            if (!map.containsKey(photoProduct)) {
                if ((photoProduct instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoProduct)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoProduct;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoProduct, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoProduct, Long.valueOf(jCreateRow));
                String photoCategoryEnumValue = photoProduct.getPhotoCategoryEnumValue();
                if (photoCategoryEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoCategoryEnumValue, false);
                }
                W<PhotoPrice> prices = photoProduct.getPrices();
                if (prices != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (PhotoPrice photoPrice : prices) {
                        Long lValueOf = map.get(photoPrice);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.jn(m, photoPrice, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                String imageUrl = photoProduct.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, imageUrl, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, PhotoProduct photoProduct, Map<Z, Long> map) {
        if ((photoProduct instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoProduct)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoProduct;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoProduct.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoProduct.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoProduct, Long.valueOf(jCreateRow));
        String photoCategoryEnumValue = photoProduct.getPhotoCategoryEnumValue();
        if (photoCategoryEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoCategoryEnumValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<PhotoPrice> prices = photoProduct.getPrices();
        if (prices == null || prices.size() != osList.Y()) {
            osList.K();
            if (prices != null) {
                for (PhotoPrice photoPrice : prices) {
                    Long lValueOf = map.get(photoPrice);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.ln(m, photoPrice, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = prices.size();
            for (int i = 0; i < size; i++) {
                PhotoPrice photoPrice2 = prices.get(i);
                Long lValueOf2 = map.get(photoPrice2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.ln(m, photoPrice2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        String imageUrl = photoProduct.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, imageUrl, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        Table tableN1 = m.n1(PhotoProduct.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoProduct.class);
        while (it.hasNext()) {
            PhotoProduct photoProduct = (PhotoProduct) it.next();
            if (!map.containsKey(photoProduct)) {
                if ((photoProduct instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoProduct)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoProduct;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoProduct, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoProduct, Long.valueOf(jCreateRow));
                String photoCategoryEnumValue = photoProduct.getPhotoCategoryEnumValue();
                if (photoCategoryEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoCategoryEnumValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<PhotoPrice> prices = photoProduct.getPrices();
                if (prices == null || prices.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                    osList.K();
                    if (prices != null) {
                        for (PhotoPrice photoPrice : prices) {
                            Long lValueOf = map.get(photoPrice);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.ln(m, photoPrice, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = prices.size();
                    int i = 0;
                    while (i < size) {
                        PhotoPrice photoPrice2 = prices.get(i);
                        Long lValueOf2 = map.get(photoPrice2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy.ln(m, photoPrice2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        prices = prices;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        jCreateRow = jCreateRow;
                    }
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                }
                String imageUrl = photoProduct.getImageUrl();
                if (imageUrl != null) {
                    nativePtr = j;
                    Table.nativeSetString(nativePtr, aVar.g, j2, imageUrl, false);
                } else {
                    nativePtr = j;
                    Table.nativeSetNull(nativePtr, aVar.g, j2, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoProduct.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photoproductrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photoproductrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct, io.realm.InterfaceC1523h3
    /* JADX INFO: renamed from: A0 */
    public String getImageUrl() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct, io.realm.InterfaceC1523h3
    public void A5(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photoCategoryEnumValue' to null.");
            }
            this.e.f().a(this.d.e, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photoCategoryEnumValue' to null.");
            }
            qVarF.b().O(this.d.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct, io.realm.InterfaceC1523h3
    /* JADX INFO: renamed from: D5 */
    public String getPhotoCategoryEnumValue() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct, io.realm.InterfaceC1523h3
    public void K0(String str) {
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
        J<PhotoProduct> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct, io.realm.InterfaceC1523h3
    public void M5(W<PhotoPrice> w) {
        int i = 0;
        if (this.e.g()) {
            if (!this.e.c() || this.e.d().contains("prices")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.e.e();
                W<PhotoPrice> w2 = new W<>();
                for (PhotoPrice photoPrice : w) {
                    if (photoPrice == null || AbstractC1490c0.Wm(photoPrice)) {
                        w2.add(photoPrice);
                    } else {
                        w2.add((PhotoPrice) m.Z0(photoPrice, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.e.e().i();
        OsList osListG = this.e.f().G(this.d.f);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (PhotoPrice) w.get(i);
                this.e.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (PhotoPrice) w.get(i);
            this.e.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct, io.realm.InterfaceC1523h3
    /* JADX INFO: renamed from: k3 */
    public W<PhotoPrice> getPrices() {
        this.e.e().i();
        W<PhotoPrice> w = this.f;
        if (w != null) {
            return w;
        }
        W<PhotoPrice> w2 = new W<>(PhotoPrice.class, this.e.f().G(this.d.f), this.e.e());
        this.f = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
