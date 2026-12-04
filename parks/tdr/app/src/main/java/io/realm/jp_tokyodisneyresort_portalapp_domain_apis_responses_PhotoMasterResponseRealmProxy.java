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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy extends PhotoMasterResponse implements io.realm.internal.o, R0 {
    private static final OsObjectSchemaInfo k = hn();
    private a e;
    private J<PhotoMasterResponse> f;
    private W<PhotoProduct> g;
    private W<PhotoDeliveryTimeBand> h;
    private W<PhotoPaymentConvenienceStore> i;
    private W<PhotoCareerCharSet> j;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoMasterResponse");
            this.e = a("products", "products", osObjectSchemaInfoB);
            this.f = a("deliveryTimeBands", "deliveryTimeBands", osObjectSchemaInfoB);
            this.g = a("paymentConvenienceStores", "paymentConvenienceStores", osObjectSchemaInfoB);
            this.h = a("photoCareerCharSets", "photoCareerCharSets", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy() {
        this.f.k();
    }

    public static PhotoMasterResponse dn(M m, a aVar, PhotoMasterResponse photoMasterResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoMasterResponse);
        if (oVar != null) {
            return (PhotoMasterResponse) oVar;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photomasterresponserealmproxyNn = nn(m, new OsObjectBuilder(m.n1(PhotoMasterResponse.class), set).o1());
        map.put(photoMasterResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photomasterresponserealmproxyNn);
        W<PhotoProduct> products = photoMasterResponse.getProducts();
        if (products != null) {
            W<PhotoProduct> products2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_photomasterresponserealmproxyNn.getProducts();
            products2.clear();
            for (int i = 0; i < products.size(); i++) {
                PhotoProduct photoProduct = products.get(i);
                PhotoProduct photoProduct2 = (PhotoProduct) map.get(photoProduct);
                if (photoProduct2 != null) {
                    products2.add(photoProduct2);
                } else {
                    products2.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.a) m.Y().h(PhotoProduct.class), photoProduct, z, map, set));
                }
            }
        }
        W<PhotoDeliveryTimeBand> deliveryTimeBands = photoMasterResponse.getDeliveryTimeBands();
        if (deliveryTimeBands != null) {
            W<PhotoDeliveryTimeBand> deliveryTimeBands2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_photomasterresponserealmproxyNn.getDeliveryTimeBands();
            deliveryTimeBands2.clear();
            for (int i2 = 0; i2 < deliveryTimeBands.size(); i2++) {
                PhotoDeliveryTimeBand photoDeliveryTimeBand = deliveryTimeBands.get(i2);
                PhotoDeliveryTimeBand photoDeliveryTimeBand2 = (PhotoDeliveryTimeBand) map.get(photoDeliveryTimeBand);
                if (photoDeliveryTimeBand2 != null) {
                    deliveryTimeBands2.add(photoDeliveryTimeBand2);
                } else {
                    deliveryTimeBands2.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.a) m.Y().h(PhotoDeliveryTimeBand.class), photoDeliveryTimeBand, z, map, set));
                }
            }
        }
        W<PhotoPaymentConvenienceStore> paymentConvenienceStores = photoMasterResponse.getPaymentConvenienceStores();
        if (paymentConvenienceStores != null) {
            W<PhotoPaymentConvenienceStore> paymentConvenienceStores2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_photomasterresponserealmproxyNn.getPaymentConvenienceStores();
            paymentConvenienceStores2.clear();
            for (int i3 = 0; i3 < paymentConvenienceStores.size(); i3++) {
                PhotoPaymentConvenienceStore photoPaymentConvenienceStore = paymentConvenienceStores.get(i3);
                PhotoPaymentConvenienceStore photoPaymentConvenienceStore2 = (PhotoPaymentConvenienceStore) map.get(photoPaymentConvenienceStore);
                if (photoPaymentConvenienceStore2 != null) {
                    paymentConvenienceStores2.add(photoPaymentConvenienceStore2);
                } else {
                    paymentConvenienceStores2.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.a) m.Y().h(PhotoPaymentConvenienceStore.class), photoPaymentConvenienceStore, z, map, set));
                }
            }
        }
        W<PhotoCareerCharSet> photoCareerCharSets = photoMasterResponse.getPhotoCareerCharSets();
        if (photoCareerCharSets != null) {
            W<PhotoCareerCharSet> photoCareerCharSets2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_photomasterresponserealmproxyNn.getPhotoCareerCharSets();
            photoCareerCharSets2.clear();
            for (int i4 = 0; i4 < photoCareerCharSets.size(); i4++) {
                PhotoCareerCharSet photoCareerCharSet = photoCareerCharSets.get(i4);
                PhotoCareerCharSet photoCareerCharSet2 = (PhotoCareerCharSet) map.get(photoCareerCharSet);
                if (photoCareerCharSet2 != null) {
                    photoCareerCharSets2.add(photoCareerCharSet2);
                } else {
                    photoCareerCharSets2.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.a) m.Y().h(PhotoCareerCharSet.class), photoCareerCharSet, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photomasterresponserealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoMasterResponse en(M m, a aVar, PhotoMasterResponse photoMasterResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoMasterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoMasterResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoMasterResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoMasterResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoMasterResponse);
        return z2 != null ? (PhotoMasterResponse) z2 : dn(m, aVar, photoMasterResponse, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoMasterResponse gn(PhotoMasterResponse photoMasterResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoMasterResponse photoMasterResponse2;
        if (i > i2 || photoMasterResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoMasterResponse);
        if (aVar == null) {
            photoMasterResponse2 = new PhotoMasterResponse();
            map.put(photoMasterResponse, new io.realm.internal.o.a<>(i, photoMasterResponse2));
        } else {
            if (i >= aVar.a) {
                return (PhotoMasterResponse) aVar.b;
            }
            PhotoMasterResponse photoMasterResponse3 = (PhotoMasterResponse) aVar.b;
            aVar.a = i;
            photoMasterResponse2 = photoMasterResponse3;
        }
        if (i == i2) {
            photoMasterResponse2.c6(null);
        } else {
            W<PhotoProduct> products = photoMasterResponse.getProducts();
            W<PhotoProduct> w = new W<>();
            photoMasterResponse2.c6(w);
            int i3 = i + 1;
            int size = products.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.gn(products.get(i4), i3, i2, map));
            }
        }
        if (i == i2) {
            photoMasterResponse2.jf(null);
        } else {
            W<PhotoDeliveryTimeBand> deliveryTimeBands = photoMasterResponse.getDeliveryTimeBands();
            W<PhotoDeliveryTimeBand> w2 = new W<>();
            photoMasterResponse2.jf(w2);
            int i9 = i + 1;
            int size2 = deliveryTimeBands.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.fn(deliveryTimeBands.get(i10), i9, i2, map));
            }
        }
        if (i == i2) {
            photoMasterResponse2.s7(null);
        } else {
            W<PhotoPaymentConvenienceStore> paymentConvenienceStores = photoMasterResponse.getPaymentConvenienceStores();
            W<PhotoPaymentConvenienceStore> w3 = new W<>();
            photoMasterResponse2.s7(w3);
            int i11 = i + 1;
            int size3 = paymentConvenienceStores.size();
            for (int i12 = 0; i12 < size3; i12++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.fn(paymentConvenienceStores.get(i12), i11, i2, map));
            }
        }
        if (i == i2) {
            photoMasterResponse2.Z7(null);
            return photoMasterResponse2;
        }
        W<PhotoCareerCharSet> photoCareerCharSets = photoMasterResponse.getPhotoCareerCharSets();
        W<PhotoCareerCharSet> w8 = new W<>();
        photoMasterResponse2.Z7(w8);
        int i13 = i + 1;
        int size4 = photoCareerCharSets.size();
        for (int i14 = 0; i14 < size4; i14++) {
            w8.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.fn(photoCareerCharSets.get(i14), i13, i2, map));
        }
        return photoMasterResponse2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoMasterResponse", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.LIST;
        bVar.a("", "products", realmFieldType, "PhotoProduct");
        bVar.a("", "deliveryTimeBands", realmFieldType, "PhotoDeliveryTimeBand");
        bVar.a("", "paymentConvenienceStores", realmFieldType, "PhotoPaymentConvenienceStore");
        bVar.a("", "photoCareerCharSets", realmFieldType, "PhotoCareerCharSet");
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PhotoMasterResponse photoMasterResponse, Map<Z, Long> map) {
        if ((photoMasterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoMasterResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoMasterResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoMasterResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoMasterResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoMasterResponse, Long.valueOf(jCreateRow));
        W<PhotoProduct> products = photoMasterResponse.getProducts();
        if (products != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (PhotoProduct photoProduct : products) {
                Long lValueOf = map.get(photoProduct);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.jn(m, photoProduct, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        W<PhotoDeliveryTimeBand> deliveryTimeBands = photoMasterResponse.getDeliveryTimeBands();
        if (deliveryTimeBands != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (PhotoDeliveryTimeBand photoDeliveryTimeBand : deliveryTimeBands) {
                Long lValueOf2 = map.get(photoDeliveryTimeBand);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.in(m, photoDeliveryTimeBand, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        W<PhotoPaymentConvenienceStore> paymentConvenienceStores = photoMasterResponse.getPaymentConvenienceStores();
        if (paymentConvenienceStores != null) {
            OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
            for (PhotoPaymentConvenienceStore photoPaymentConvenienceStore : paymentConvenienceStores) {
                Long lValueOf3 = map.get(photoPaymentConvenienceStore);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.in(m, photoPaymentConvenienceStore, map));
                }
                osList3.k(lValueOf3.longValue());
            }
        }
        W<PhotoCareerCharSet> photoCareerCharSets = photoMasterResponse.getPhotoCareerCharSets();
        if (photoCareerCharSets != null) {
            OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
            for (PhotoCareerCharSet photoCareerCharSet : photoCareerCharSets) {
                Long lValueOf4 = map.get(photoCareerCharSet);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.in(m, photoCareerCharSet, map));
                }
                osList4.k(lValueOf4.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoMasterResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoMasterResponse.class);
        while (it.hasNext()) {
            PhotoMasterResponse photoMasterResponse = (PhotoMasterResponse) it.next();
            if (!map.containsKey(photoMasterResponse)) {
                if ((photoMasterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoMasterResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoMasterResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoMasterResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoMasterResponse, Long.valueOf(jCreateRow));
                W<PhotoProduct> products = photoMasterResponse.getProducts();
                if (products != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (PhotoProduct photoProduct : products) {
                        Long lValueOf = map.get(photoProduct);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.jn(m, photoProduct, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                W<PhotoDeliveryTimeBand> deliveryTimeBands = photoMasterResponse.getDeliveryTimeBands();
                if (deliveryTimeBands != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (PhotoDeliveryTimeBand photoDeliveryTimeBand : deliveryTimeBands) {
                        Long lValueOf2 = map.get(photoDeliveryTimeBand);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.in(m, photoDeliveryTimeBand, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
                W<PhotoPaymentConvenienceStore> paymentConvenienceStores = photoMasterResponse.getPaymentConvenienceStores();
                if (paymentConvenienceStores != null) {
                    OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
                    for (PhotoPaymentConvenienceStore photoPaymentConvenienceStore : paymentConvenienceStores) {
                        Long lValueOf3 = map.get(photoPaymentConvenienceStore);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.in(m, photoPaymentConvenienceStore, map));
                        }
                        osList3.k(lValueOf3.longValue());
                    }
                }
                W<PhotoCareerCharSet> photoCareerCharSets = photoMasterResponse.getPhotoCareerCharSets();
                if (photoCareerCharSets != null) {
                    OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
                    for (PhotoCareerCharSet photoCareerCharSet : photoCareerCharSets) {
                        Long lValueOf4 = map.get(photoCareerCharSet);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.in(m, photoCareerCharSet, map));
                        }
                        osList4.k(lValueOf4.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, PhotoMasterResponse photoMasterResponse, Map<Z, Long> map) {
        if ((photoMasterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoMasterResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoMasterResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoMasterResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoMasterResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoMasterResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<PhotoProduct> products = photoMasterResponse.getProducts();
        if (products == null || products.size() != osList.Y()) {
            osList.K();
            if (products != null) {
                for (PhotoProduct photoProduct : products) {
                    Long lValueOf = map.get(photoProduct);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.ln(m, photoProduct, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = products.size();
            for (int i = 0; i < size; i++) {
                PhotoProduct photoProduct2 = products.get(i);
                Long lValueOf2 = map.get(photoProduct2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.ln(m, photoProduct2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<PhotoDeliveryTimeBand> deliveryTimeBands = photoMasterResponse.getDeliveryTimeBands();
        if (deliveryTimeBands == null || deliveryTimeBands.size() != osList2.Y()) {
            osList2.K();
            if (deliveryTimeBands != null) {
                for (PhotoDeliveryTimeBand photoDeliveryTimeBand : deliveryTimeBands) {
                    Long lValueOf3 = map.get(photoDeliveryTimeBand);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.kn(m, photoDeliveryTimeBand, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = deliveryTimeBands.size();
            for (int i2 = 0; i2 < size2; i2++) {
                PhotoDeliveryTimeBand photoDeliveryTimeBand2 = deliveryTimeBands.get(i2);
                Long lValueOf4 = map.get(photoDeliveryTimeBand2);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.kn(m, photoDeliveryTimeBand2, map));
                }
                osList2.V(i2, lValueOf4.longValue());
            }
        }
        OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
        W<PhotoPaymentConvenienceStore> paymentConvenienceStores = photoMasterResponse.getPaymentConvenienceStores();
        if (paymentConvenienceStores == null || paymentConvenienceStores.size() != osList3.Y()) {
            osList3.K();
            if (paymentConvenienceStores != null) {
                for (PhotoPaymentConvenienceStore photoPaymentConvenienceStore : paymentConvenienceStores) {
                    Long lValueOf5 = map.get(photoPaymentConvenienceStore);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.kn(m, photoPaymentConvenienceStore, map));
                    }
                    osList3.k(lValueOf5.longValue());
                }
            }
        } else {
            int size3 = paymentConvenienceStores.size();
            for (int i3 = 0; i3 < size3; i3++) {
                PhotoPaymentConvenienceStore photoPaymentConvenienceStore2 = paymentConvenienceStores.get(i3);
                Long lValueOf6 = map.get(photoPaymentConvenienceStore2);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.kn(m, photoPaymentConvenienceStore2, map));
                }
                osList3.V(i3, lValueOf6.longValue());
            }
        }
        OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
        W<PhotoCareerCharSet> photoCareerCharSets = photoMasterResponse.getPhotoCareerCharSets();
        if (photoCareerCharSets == null || photoCareerCharSets.size() != osList4.Y()) {
            osList4.K();
            if (photoCareerCharSets != null) {
                for (PhotoCareerCharSet photoCareerCharSet : photoCareerCharSets) {
                    Long lValueOf7 = map.get(photoCareerCharSet);
                    if (lValueOf7 == null) {
                        lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.kn(m, photoCareerCharSet, map));
                    }
                    osList4.k(lValueOf7.longValue());
                }
            }
        } else {
            int size4 = photoCareerCharSets.size();
            for (int i4 = 0; i4 < size4; i4++) {
                PhotoCareerCharSet photoCareerCharSet2 = photoCareerCharSets.get(i4);
                Long lValueOf8 = map.get(photoCareerCharSet2);
                if (lValueOf8 == null) {
                    lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.kn(m, photoCareerCharSet2, map));
                }
                osList4.V(i4, lValueOf8.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoMasterResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoMasterResponse.class);
        while (it.hasNext()) {
            PhotoMasterResponse photoMasterResponse = (PhotoMasterResponse) it.next();
            if (!map.containsKey(photoMasterResponse)) {
                if ((photoMasterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoMasterResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoMasterResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoMasterResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoMasterResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<PhotoProduct> products = photoMasterResponse.getProducts();
                if (products == null || products.size() != osList.Y()) {
                    osList.K();
                    if (products != null) {
                        for (PhotoProduct photoProduct : products) {
                            Long lValueOf = map.get(photoProduct);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.ln(m, photoProduct, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = products.size();
                    for (int i = 0; i < size; i++) {
                        PhotoProduct photoProduct2 = products.get(i);
                        Long lValueOf2 = map.get(photoProduct2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoProductRealmProxy.ln(m, photoProduct2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<PhotoDeliveryTimeBand> deliveryTimeBands = photoMasterResponse.getDeliveryTimeBands();
                if (deliveryTimeBands == null || deliveryTimeBands.size() != osList2.Y()) {
                    osList2.K();
                    if (deliveryTimeBands != null) {
                        for (PhotoDeliveryTimeBand photoDeliveryTimeBand : deliveryTimeBands) {
                            Long lValueOf3 = map.get(photoDeliveryTimeBand);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.kn(m, photoDeliveryTimeBand, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = deliveryTimeBands.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        PhotoDeliveryTimeBand photoDeliveryTimeBand2 = deliveryTimeBands.get(i2);
                        Long lValueOf4 = map.get(photoDeliveryTimeBand2);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy.kn(m, photoDeliveryTimeBand2, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                    }
                }
                OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
                W<PhotoPaymentConvenienceStore> paymentConvenienceStores = photoMasterResponse.getPaymentConvenienceStores();
                if (paymentConvenienceStores == null || paymentConvenienceStores.size() != osList3.Y()) {
                    osList3.K();
                    if (paymentConvenienceStores != null) {
                        for (PhotoPaymentConvenienceStore photoPaymentConvenienceStore : paymentConvenienceStores) {
                            Long lValueOf5 = map.get(photoPaymentConvenienceStore);
                            if (lValueOf5 == null) {
                                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.kn(m, photoPaymentConvenienceStore, map));
                            }
                            osList3.k(lValueOf5.longValue());
                        }
                    }
                } else {
                    int size3 = paymentConvenienceStores.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        PhotoPaymentConvenienceStore photoPaymentConvenienceStore2 = paymentConvenienceStores.get(i3);
                        Long lValueOf6 = map.get(photoPaymentConvenienceStore2);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy.kn(m, photoPaymentConvenienceStore2, map));
                        }
                        osList3.V(i3, lValueOf6.longValue());
                    }
                }
                OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
                W<PhotoCareerCharSet> photoCareerCharSets = photoMasterResponse.getPhotoCareerCharSets();
                if (photoCareerCharSets == null || photoCareerCharSets.size() != osList4.Y()) {
                    osList4.K();
                    if (photoCareerCharSets != null) {
                        for (PhotoCareerCharSet photoCareerCharSet : photoCareerCharSets) {
                            Long lValueOf7 = map.get(photoCareerCharSet);
                            if (lValueOf7 == null) {
                                lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.kn(m, photoCareerCharSet, map));
                            }
                            osList4.k(lValueOf7.longValue());
                        }
                    }
                } else {
                    int size4 = photoCareerCharSets.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        PhotoCareerCharSet photoCareerCharSet2 = photoCareerCharSets.get(i4);
                        Long lValueOf8 = map.get(photoCareerCharSet2);
                        if (lValueOf8 == null) {
                            lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy.kn(m, photoCareerCharSet2, map));
                        }
                        osList4.V(i4, lValueOf8.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoMasterResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photomasterresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photomasterresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<PhotoMasterResponse> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse, io.realm.R0
    /* JADX INFO: renamed from: L8 */
    public W<PhotoPaymentConvenienceStore> getPaymentConvenienceStores() {
        this.f.e().i();
        W<PhotoPaymentConvenienceStore> w = this.i;
        if (w != null) {
            return w;
        }
        W<PhotoPaymentConvenienceStore> w2 = new W<>(PhotoPaymentConvenienceStore.class, this.f.f().G(this.e.g), this.f.e());
        this.i = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse, io.realm.R0
    /* JADX INFO: renamed from: Wj */
    public W<PhotoDeliveryTimeBand> getDeliveryTimeBands() {
        this.f.e().i();
        W<PhotoDeliveryTimeBand> w = this.h;
        if (w != null) {
            return w;
        }
        W<PhotoDeliveryTimeBand> w2 = new W<>(PhotoDeliveryTimeBand.class, this.f.f().G(this.e.f), this.f.e());
        this.h = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse, io.realm.R0
    public void Z7(W<PhotoCareerCharSet> w) {
        int i = 0;
        if (this.f.g()) {
            if (!this.f.c() || this.f.d().contains("photoCareerCharSets")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.f.e();
                W<PhotoCareerCharSet> w2 = new W<>();
                for (PhotoCareerCharSet photoCareerCharSet : w) {
                    if (photoCareerCharSet == null || AbstractC1490c0.Wm(photoCareerCharSet)) {
                        w2.add(photoCareerCharSet);
                    } else {
                        w2.add((PhotoCareerCharSet) m.Z0(photoCareerCharSet, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.f.e().i();
        OsList osListG = this.f.f().G(this.e.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (PhotoCareerCharSet) w.get(i);
                this.f.b(z);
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
            Z z2 = (PhotoCareerCharSet) w.get(i);
            this.f.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse, io.realm.R0
    /* JADX INFO: renamed from: Zd */
    public W<PhotoCareerCharSet> getPhotoCareerCharSets() {
        this.f.e().i();
        W<PhotoCareerCharSet> w = this.j;
        if (w != null) {
            return w;
        }
        W<PhotoCareerCharSet> w2 = new W<>(PhotoCareerCharSet.class, this.f.f().G(this.e.h), this.f.e());
        this.j = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse, io.realm.R0
    public void c6(W<PhotoProduct> w) {
        int i = 0;
        if (this.f.g()) {
            if (!this.f.c() || this.f.d().contains("products")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.f.e();
                W<PhotoProduct> w2 = new W<>();
                for (PhotoProduct photoProduct : w) {
                    if (photoProduct == null || AbstractC1490c0.Wm(photoProduct)) {
                        w2.add(photoProduct);
                    } else {
                        w2.add((PhotoProduct) m.Z0(photoProduct, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.f.e().i();
        OsList osListG = this.f.f().G(this.e.e);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (PhotoProduct) w.get(i);
                this.f.b(z);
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
            Z z2 = (PhotoProduct) w.get(i);
            this.f.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse, io.realm.R0
    public void jf(W<PhotoDeliveryTimeBand> w) {
        int i = 0;
        if (this.f.g()) {
            if (!this.f.c() || this.f.d().contains("deliveryTimeBands")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.f.e();
                W<PhotoDeliveryTimeBand> w2 = new W<>();
                for (PhotoDeliveryTimeBand photoDeliveryTimeBand : w) {
                    if (photoDeliveryTimeBand == null || AbstractC1490c0.Wm(photoDeliveryTimeBand)) {
                        w2.add(photoDeliveryTimeBand);
                    } else {
                        w2.add((PhotoDeliveryTimeBand) m.Z0(photoDeliveryTimeBand, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.f.e().i();
        OsList osListG = this.f.f().G(this.e.f);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (PhotoDeliveryTimeBand) w.get(i);
                this.f.b(z);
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
            Z z2 = (PhotoDeliveryTimeBand) w.get(i);
            this.f.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse, io.realm.R0
    public void s7(W<PhotoPaymentConvenienceStore> w) {
        int i = 0;
        if (this.f.g()) {
            if (!this.f.c() || this.f.d().contains("paymentConvenienceStores")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.f.e();
                W<PhotoPaymentConvenienceStore> w2 = new W<>();
                for (PhotoPaymentConvenienceStore photoPaymentConvenienceStore : w) {
                    if (photoPaymentConvenienceStore == null || AbstractC1490c0.Wm(photoPaymentConvenienceStore)) {
                        w2.add(photoPaymentConvenienceStore);
                    } else {
                        w2.add((PhotoPaymentConvenienceStore) m.Z0(photoPaymentConvenienceStore, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.f.e().i();
        OsList osListG = this.f.f().G(this.e.g);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (PhotoPaymentConvenienceStore) w.get(i);
                this.f.b(z);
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
            Z z2 = (PhotoPaymentConvenienceStore) w.get(i);
            this.f.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse, io.realm.R0
    /* JADX INFO: renamed from: u6 */
    public W<PhotoProduct> getProducts() {
        this.f.e().i();
        W<PhotoProduct> w = this.g;
        if (w != null) {
            return w;
        }
        W<PhotoProduct> w2 = new W<>(PhotoProduct.class, this.f.f().G(this.e.e), this.f.e());
        this.g = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
