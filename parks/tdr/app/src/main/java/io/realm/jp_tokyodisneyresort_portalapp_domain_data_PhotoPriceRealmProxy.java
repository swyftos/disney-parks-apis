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
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy extends PhotoPrice implements io.realm.internal.o, InterfaceC1517g3 {
    private static final OsObjectSchemaInfo g = hn();
    private a e;
    private J<PhotoPrice> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoPrice");
            this.e = a("priceTaxIncluded", "priceTaxIncluded", osObjectSchemaInfoB);
            this.f = a("quantityMin", "quantityMin", osObjectSchemaInfoB);
            this.g = a("quantityMax", "quantityMax", osObjectSchemaInfoB);
            this.h = a("productId", "productId", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy() {
        this.f.k();
    }

    public static PhotoPrice dn(M m, a aVar, PhotoPrice photoPrice, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoPrice);
        if (oVar != null) {
            return (PhotoPrice) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoPrice.class), set);
        osObjectBuilder.h1(aVar.e, Integer.valueOf(photoPrice.getPriceTaxIncluded()));
        osObjectBuilder.h1(aVar.f, Integer.valueOf(photoPrice.getQuantityMin()));
        osObjectBuilder.h1(aVar.g, Integer.valueOf(photoPrice.getQuantityMax()));
        osObjectBuilder.n1(aVar.h, photoPrice.getProductId());
        jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photopricerealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(photoPrice, jp_tokyodisneyresort_portalapp_domain_data_photopricerealmproxyNn);
        return jp_tokyodisneyresort_portalapp_domain_data_photopricerealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoPrice en(M m, a aVar, PhotoPrice photoPrice, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPrice)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoPrice;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoPrice;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoPrice);
        return z2 != null ? (PhotoPrice) z2 : dn(m, aVar, photoPrice, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoPrice gn(PhotoPrice photoPrice, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoPrice photoPrice2;
        if (i > i2 || photoPrice == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoPrice);
        if (aVar == null) {
            photoPrice2 = new PhotoPrice();
            map.put(photoPrice, new io.realm.internal.o.a<>(i, photoPrice2));
        } else {
            if (i >= aVar.a) {
                return (PhotoPrice) aVar.b;
            }
            PhotoPrice photoPrice3 = (PhotoPrice) aVar.b;
            aVar.a = i;
            photoPrice2 = photoPrice3;
        }
        photoPrice2.Sh(photoPrice.getPriceTaxIncluded());
        photoPrice2.Jd(photoPrice.getQuantityMin());
        photoPrice2.je(photoPrice.getQuantityMax());
        photoPrice2.nj(photoPrice.getProductId());
        return photoPrice2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoPrice", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "priceTaxIncluded", realmFieldType, false, false, true);
        bVar.b("", "quantityMin", realmFieldType, false, false, true);
        bVar.b("", "quantityMax", realmFieldType, false, false, true);
        bVar.b("", "productId", RealmFieldType.STRING, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PhotoPrice photoPrice, Map<Z, Long> map) {
        if ((photoPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPrice)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoPrice;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoPrice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoPrice.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoPrice, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, photoPrice.getPriceTaxIncluded(), false);
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, photoPrice.getQuantityMin(), false);
        Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, photoPrice.getQuantityMax(), false);
        String productId = photoPrice.getProductId();
        if (productId != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, productId, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoPrice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoPrice.class);
        while (it.hasNext()) {
            PhotoPrice photoPrice = (PhotoPrice) it.next();
            if (!map.containsKey(photoPrice)) {
                if ((photoPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPrice)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoPrice;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoPrice, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoPrice, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, photoPrice.getPriceTaxIncluded(), false);
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, photoPrice.getQuantityMin(), false);
                Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, photoPrice.getQuantityMax(), false);
                String productId = photoPrice.getProductId();
                if (productId != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, productId, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, PhotoPrice photoPrice, Map<Z, Long> map) {
        if ((photoPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPrice)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoPrice;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoPrice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoPrice.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoPrice, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, photoPrice.getPriceTaxIncluded(), false);
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, photoPrice.getQuantityMin(), false);
        Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, photoPrice.getQuantityMax(), false);
        String productId = photoPrice.getProductId();
        if (productId != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, productId, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoPrice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoPrice.class);
        while (it.hasNext()) {
            PhotoPrice photoPrice = (PhotoPrice) it.next();
            if (!map.containsKey(photoPrice)) {
                if ((photoPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPrice)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoPrice;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoPrice, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoPrice, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, photoPrice.getPriceTaxIncluded(), false);
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, photoPrice.getQuantityMin(), false);
                Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, photoPrice.getQuantityMax(), false);
                String productId = photoPrice.getProductId();
                if (productId != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, productId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoPrice.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photopricerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoPriceRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photopricerealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice, io.realm.InterfaceC1517g3
    public void Jd(int i) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().j(this.e.f, i);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().M(this.e.f, qVarF.T(), i, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<PhotoPrice> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice, io.realm.InterfaceC1517g3
    public void Sh(int i) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().j(this.e.e, i);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().M(this.e.e, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice, io.realm.InterfaceC1517g3
    /* JADX INFO: renamed from: c9 */
    public String getProductId() {
        this.f.e().i();
        return this.f.f().O(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice, io.realm.InterfaceC1517g3
    public void je(int i) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().j(this.e.g, i);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().M(this.e.g, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice, io.realm.InterfaceC1517g3
    public void nj(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice, io.realm.InterfaceC1517g3
    /* JADX INFO: renamed from: nk */
    public int getPriceTaxIncluded() {
        this.f.e().i();
        return (int) this.f.f().E(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice, io.realm.InterfaceC1517g3
    /* JADX INFO: renamed from: of */
    public int getQuantityMax() {
        this.f.e().i();
        return (int) this.f.f().E(this.e.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice, io.realm.InterfaceC1517g3
    /* JADX INFO: renamed from: se */
    public int getQuantityMin() {
        this.f.e().i();
        return (int) this.f.f().E(this.e.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
