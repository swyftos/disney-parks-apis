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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy extends FacilityConditionResponseV7 implements io.realm.internal.o, InterfaceC1611u0 {
    private static final OsObjectSchemaInfo o = jn();
    private a g;
    private J<FacilityConditionResponseV7> h;
    private W<AttractionConditionV7> i;
    private W<EntertainmentConditionV7> j;
    private W<GreetingConditionV5> k;
    private W<ShopConditionV5> l;
    private W<RestaurantConditionV5> m;
    private W<SnapPhotoConditionV5> n;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FacilityConditionResponseV7");
            this.e = a("attractions", "attractions", osObjectSchemaInfoB);
            this.f = a("entertainments", "entertainments", osObjectSchemaInfoB);
            this.g = a("greetings", "greetings", osObjectSchemaInfoB);
            this.h = a("shops", "shops", osObjectSchemaInfoB);
            this.i = a("restaurants", "restaurants", osObjectSchemaInfoB);
            this.j = a("snapPhotos", "snapPhotos", osObjectSchemaInfoB);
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
            aVar2.j = aVar.j;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy() {
        this.h.k();
    }

    public static FacilityConditionResponseV7 fn(M m, a aVar, FacilityConditionResponseV7 facilityConditionResponseV7, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(facilityConditionResponseV7);
        if (oVar != null) {
            return (FacilityConditionResponseV7) oVar;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityconditionresponsev7realmproxyPn = pn(m, new OsObjectBuilder(m.n1(FacilityConditionResponseV7.class), set).o1());
        map.put(facilityConditionResponseV7, jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityconditionresponsev7realmproxyPn);
        W<AttractionConditionV7> attractions = facilityConditionResponseV7.getAttractions();
        if (attractions != null) {
            W<AttractionConditionV7> attractions2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityconditionresponsev7realmproxyPn.getAttractions();
            attractions2.clear();
            for (int i = 0; i < attractions.size(); i++) {
                AttractionConditionV7 attractionConditionV7 = attractions.get(i);
                AttractionConditionV7 attractionConditionV8 = (AttractionConditionV7) map.get(attractionConditionV7);
                if (attractionConditionV8 != null) {
                    attractions2.add(attractionConditionV8);
                } else {
                    attractions2.add(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.qn(m, (jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.a) m.Y().h(AttractionConditionV7.class), attractionConditionV7, z, map, set));
                }
            }
        }
        W<EntertainmentConditionV7> entertainments = facilityConditionResponseV7.getEntertainments();
        if (entertainments != null) {
            W<EntertainmentConditionV7> entertainments2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityconditionresponsev7realmproxyPn.getEntertainments();
            entertainments2.clear();
            for (int i2 = 0; i2 < entertainments.size(); i2++) {
                EntertainmentConditionV7 entertainmentConditionV7 = entertainments.get(i2);
                EntertainmentConditionV7 entertainmentConditionV8 = (EntertainmentConditionV7) map.get(entertainmentConditionV7);
                if (entertainmentConditionV8 != null) {
                    entertainments2.add(entertainmentConditionV8);
                } else {
                    entertainments2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.a) m.Y().h(EntertainmentConditionV7.class), entertainmentConditionV7, z, map, set));
                }
            }
        }
        W<GreetingConditionV5> greetings = facilityConditionResponseV7.getGreetings();
        if (greetings != null) {
            W<GreetingConditionV5> greetings2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityconditionresponsev7realmproxyPn.getGreetings();
            greetings2.clear();
            for (int i3 = 0; i3 < greetings.size(); i3++) {
                GreetingConditionV5 greetingConditionV5 = greetings.get(i3);
                GreetingConditionV5 greetingConditionV6 = (GreetingConditionV5) map.get(greetingConditionV5);
                if (greetingConditionV6 != null) {
                    greetings2.add(greetingConditionV6);
                } else {
                    greetings2.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.kn(m, (jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.a) m.Y().h(GreetingConditionV5.class), greetingConditionV5, z, map, set));
                }
            }
        }
        W<ShopConditionV5> shops = facilityConditionResponseV7.getShops();
        if (shops != null) {
            W<ShopConditionV5> shops2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityconditionresponsev7realmproxyPn.getShops();
            shops2.clear();
            for (int i4 = 0; i4 < shops.size(); i4++) {
                ShopConditionV5 shopConditionV5 = shops.get(i4);
                ShopConditionV5 shopConditionV6 = (ShopConditionV5) map.get(shopConditionV5);
                if (shopConditionV6 != null) {
                    shops2.add(shopConditionV6);
                } else {
                    shops2.add(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.ln(m, (jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.a) m.Y().h(ShopConditionV5.class), shopConditionV5, z, map, set));
                }
            }
        }
        W<RestaurantConditionV5> restaurants = facilityConditionResponseV7.getRestaurants();
        if (restaurants != null) {
            W<RestaurantConditionV5> restaurants2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityconditionresponsev7realmproxyPn.getRestaurants();
            restaurants2.clear();
            for (int i9 = 0; i9 < restaurants.size(); i9++) {
                RestaurantConditionV5 restaurantConditionV5 = restaurants.get(i9);
                RestaurantConditionV5 restaurantConditionV6 = (RestaurantConditionV5) map.get(restaurantConditionV5);
                if (restaurantConditionV6 != null) {
                    restaurants2.add(restaurantConditionV6);
                } else {
                    restaurants2.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.ln(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.a) m.Y().h(RestaurantConditionV5.class), restaurantConditionV5, z, map, set));
                }
            }
        }
        W<SnapPhotoConditionV5> snapPhotos = facilityConditionResponseV7.getSnapPhotos();
        if (snapPhotos != null) {
            W<SnapPhotoConditionV5> snapPhotos2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityconditionresponsev7realmproxyPn.getSnapPhotos();
            snapPhotos2.clear();
            for (int i10 = 0; i10 < snapPhotos.size(); i10++) {
                SnapPhotoConditionV5 snapPhotoConditionV5 = snapPhotos.get(i10);
                SnapPhotoConditionV5 snapPhotoConditionV6 = (SnapPhotoConditionV5) map.get(snapPhotoConditionV5);
                if (snapPhotoConditionV6 != null) {
                    snapPhotos2.add(snapPhotoConditionV6);
                } else {
                    snapPhotos2.add(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.a) m.Y().h(SnapPhotoConditionV5.class), snapPhotoConditionV5, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityconditionresponsev7realmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityConditionResponseV7 gn(M m, a aVar, FacilityConditionResponseV7 facilityConditionResponseV7, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((facilityConditionResponseV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityConditionResponseV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityConditionResponseV7;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return facilityConditionResponseV7;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(facilityConditionResponseV7);
        return z2 != null ? (FacilityConditionResponseV7) z2 : fn(m, aVar, facilityConditionResponseV7, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityConditionResponseV7 in(FacilityConditionResponseV7 facilityConditionResponseV7, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FacilityConditionResponseV7 facilityConditionResponseV8;
        if (i > i2 || facilityConditionResponseV7 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(facilityConditionResponseV7);
        if (aVar == null) {
            facilityConditionResponseV8 = new FacilityConditionResponseV7();
            map.put(facilityConditionResponseV7, new io.realm.internal.o.a<>(i, facilityConditionResponseV8));
        } else {
            if (i >= aVar.a) {
                return (FacilityConditionResponseV7) aVar.b;
            }
            FacilityConditionResponseV7 facilityConditionResponseV9 = (FacilityConditionResponseV7) aVar.b;
            aVar.a = i;
            facilityConditionResponseV8 = facilityConditionResponseV9;
        }
        if (i == i2) {
            facilityConditionResponseV8.V3(null);
        } else {
            W<AttractionConditionV7> attractions = facilityConditionResponseV7.getAttractions();
            W<AttractionConditionV7> w = new W<>();
            facilityConditionResponseV8.V3(w);
            int i3 = i + 1;
            int size = attractions.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.sn(attractions.get(i4), i3, i2, map));
            }
        }
        if (i == i2) {
            facilityConditionResponseV8.E2(null);
        } else {
            W<EntertainmentConditionV7> entertainments = facilityConditionResponseV7.getEntertainments();
            W<EntertainmentConditionV7> w2 = new W<>();
            facilityConditionResponseV8.E2(w2);
            int i9 = i + 1;
            int size2 = entertainments.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.in(entertainments.get(i10), i9, i2, map));
            }
        }
        if (i == i2) {
            facilityConditionResponseV8.k2(null);
        } else {
            W<GreetingConditionV5> greetings = facilityConditionResponseV7.getGreetings();
            W<GreetingConditionV5> w3 = new W<>();
            facilityConditionResponseV8.k2(w3);
            int i11 = i + 1;
            int size3 = greetings.size();
            for (int i12 = 0; i12 < size3; i12++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.mn(greetings.get(i12), i11, i2, map));
            }
        }
        if (i == i2) {
            facilityConditionResponseV8.L3(null);
        } else {
            W<ShopConditionV5> shops = facilityConditionResponseV7.getShops();
            W<ShopConditionV5> w8 = new W<>();
            facilityConditionResponseV8.L3(w8);
            int i13 = i + 1;
            int size4 = shops.size();
            for (int i14 = 0; i14 < size4; i14++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.nn(shops.get(i14), i13, i2, map));
            }
        }
        if (i == i2) {
            facilityConditionResponseV8.C2(null);
        } else {
            W<RestaurantConditionV5> restaurants = facilityConditionResponseV7.getRestaurants();
            W<RestaurantConditionV5> w9 = new W<>();
            facilityConditionResponseV8.C2(w9);
            int i15 = i + 1;
            int size5 = restaurants.size();
            for (int i16 = 0; i16 < size5; i16++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.nn(restaurants.get(i16), i15, i2, map));
            }
        }
        if (i == i2) {
            facilityConditionResponseV8.H4(null);
            return facilityConditionResponseV8;
        }
        W<SnapPhotoConditionV5> snapPhotos = facilityConditionResponseV7.getSnapPhotos();
        W<SnapPhotoConditionV5> w10 = new W<>();
        facilityConditionResponseV8.H4(w10);
        int i17 = i + 1;
        int size6 = snapPhotos.size();
        for (int i18 = 0; i18 < size6; i18++) {
            w10.add(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.kn(snapPhotos.get(i18), i17, i2, map));
        }
        return facilityConditionResponseV8;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FacilityConditionResponseV7", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.LIST;
        bVar.a("", "attractions", realmFieldType, "AttractionConditionV7");
        bVar.a("", "entertainments", realmFieldType, "EntertainmentConditionV7");
        bVar.a("", "greetings", realmFieldType, "GreetingConditionV5");
        bVar.a("", "shops", realmFieldType, "ShopConditionV5");
        bVar.a("", "restaurants", realmFieldType, "RestaurantConditionV5");
        bVar.a("", "snapPhotos", realmFieldType, "SnapPhotoConditionV5");
        return bVar.d();
    }

    public static OsObjectSchemaInfo kn() {
        return o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, FacilityConditionResponseV7 facilityConditionResponseV7, Map<Z, Long> map) {
        if ((facilityConditionResponseV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityConditionResponseV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityConditionResponseV7;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilityConditionResponseV7.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityConditionResponseV7.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityConditionResponseV7, Long.valueOf(jCreateRow));
        W<AttractionConditionV7> attractions = facilityConditionResponseV7.getAttractions();
        if (attractions != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (AttractionConditionV7 attractionConditionV7 : attractions) {
                Long lValueOf = map.get(attractionConditionV7);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.vn(m, attractionConditionV7, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        W<EntertainmentConditionV7> entertainments = facilityConditionResponseV7.getEntertainments();
        if (entertainments != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (EntertainmentConditionV7 entertainmentConditionV7 : entertainments) {
                Long lValueOf2 = map.get(entertainmentConditionV7);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.ln(m, entertainmentConditionV7, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        W<GreetingConditionV5> greetings = facilityConditionResponseV7.getGreetings();
        if (greetings != null) {
            OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
            for (GreetingConditionV5 greetingConditionV5 : greetings) {
                Long lValueOf3 = map.get(greetingConditionV5);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.pn(m, greetingConditionV5, map));
                }
                osList3.k(lValueOf3.longValue());
            }
        }
        W<ShopConditionV5> shops = facilityConditionResponseV7.getShops();
        if (shops != null) {
            OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
            for (ShopConditionV5 shopConditionV5 : shops) {
                Long lValueOf4 = map.get(shopConditionV5);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.qn(m, shopConditionV5, map));
                }
                osList4.k(lValueOf4.longValue());
            }
        }
        W<RestaurantConditionV5> restaurants = facilityConditionResponseV7.getRestaurants();
        if (restaurants != null) {
            OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
            for (RestaurantConditionV5 restaurantConditionV5 : restaurants) {
                Long lValueOf5 = map.get(restaurantConditionV5);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.qn(m, restaurantConditionV5, map));
                }
                osList5.k(lValueOf5.longValue());
            }
        }
        W<SnapPhotoConditionV5> snapPhotos = facilityConditionResponseV7.getSnapPhotos();
        if (snapPhotos != null) {
            OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
            for (SnapPhotoConditionV5 snapPhotoConditionV5 : snapPhotos) {
                Long lValueOf6 = map.get(snapPhotoConditionV5);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.nn(m, snapPhotoConditionV5, map));
                }
                osList6.k(lValueOf6.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilityConditionResponseV7.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityConditionResponseV7.class);
        while (it.hasNext()) {
            FacilityConditionResponseV7 facilityConditionResponseV7 = (FacilityConditionResponseV7) it.next();
            if (!map.containsKey(facilityConditionResponseV7)) {
                if ((facilityConditionResponseV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityConditionResponseV7)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityConditionResponseV7;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilityConditionResponseV7, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityConditionResponseV7, Long.valueOf(jCreateRow));
                W<AttractionConditionV7> attractions = facilityConditionResponseV7.getAttractions();
                if (attractions != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (AttractionConditionV7 attractionConditionV7 : attractions) {
                        Long lValueOf = map.get(attractionConditionV7);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.vn(m, attractionConditionV7, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                W<EntertainmentConditionV7> entertainments = facilityConditionResponseV7.getEntertainments();
                if (entertainments != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (EntertainmentConditionV7 entertainmentConditionV7 : entertainments) {
                        Long lValueOf2 = map.get(entertainmentConditionV7);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.ln(m, entertainmentConditionV7, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
                W<GreetingConditionV5> greetings = facilityConditionResponseV7.getGreetings();
                if (greetings != null) {
                    OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
                    for (GreetingConditionV5 greetingConditionV5 : greetings) {
                        Long lValueOf3 = map.get(greetingConditionV5);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.pn(m, greetingConditionV5, map));
                        }
                        osList3.k(lValueOf3.longValue());
                    }
                }
                W<ShopConditionV5> shops = facilityConditionResponseV7.getShops();
                if (shops != null) {
                    OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
                    for (ShopConditionV5 shopConditionV5 : shops) {
                        Long lValueOf4 = map.get(shopConditionV5);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.qn(m, shopConditionV5, map));
                        }
                        osList4.k(lValueOf4.longValue());
                    }
                }
                W<RestaurantConditionV5> restaurants = facilityConditionResponseV7.getRestaurants();
                if (restaurants != null) {
                    OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
                    for (RestaurantConditionV5 restaurantConditionV5 : restaurants) {
                        Long lValueOf5 = map.get(restaurantConditionV5);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.qn(m, restaurantConditionV5, map));
                        }
                        osList5.k(lValueOf5.longValue());
                    }
                }
                W<SnapPhotoConditionV5> snapPhotos = facilityConditionResponseV7.getSnapPhotos();
                if (snapPhotos != null) {
                    OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
                    for (SnapPhotoConditionV5 snapPhotoConditionV5 : snapPhotos) {
                        Long lValueOf6 = map.get(snapPhotoConditionV5);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.nn(m, snapPhotoConditionV5, map));
                        }
                        osList6.k(lValueOf6.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, FacilityConditionResponseV7 facilityConditionResponseV7, Map<Z, Long> map) {
        if ((facilityConditionResponseV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityConditionResponseV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityConditionResponseV7;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilityConditionResponseV7.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityConditionResponseV7.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityConditionResponseV7, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<AttractionConditionV7> attractions = facilityConditionResponseV7.getAttractions();
        if (attractions == null || attractions.size() != osList.Y()) {
            osList.K();
            if (attractions != null) {
                for (AttractionConditionV7 attractionConditionV7 : attractions) {
                    Long lValueOf = map.get(attractionConditionV7);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.xn(m, attractionConditionV7, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = attractions.size();
            for (int i = 0; i < size; i++) {
                AttractionConditionV7 attractionConditionV8 = attractions.get(i);
                Long lValueOf2 = map.get(attractionConditionV8);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.xn(m, attractionConditionV8, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<EntertainmentConditionV7> entertainments = facilityConditionResponseV7.getEntertainments();
        if (entertainments == null || entertainments.size() != osList2.Y()) {
            osList2.K();
            if (entertainments != null) {
                for (EntertainmentConditionV7 entertainmentConditionV7 : entertainments) {
                    Long lValueOf3 = map.get(entertainmentConditionV7);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.nn(m, entertainmentConditionV7, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = entertainments.size();
            for (int i2 = 0; i2 < size2; i2++) {
                EntertainmentConditionV7 entertainmentConditionV8 = entertainments.get(i2);
                Long lValueOf4 = map.get(entertainmentConditionV8);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.nn(m, entertainmentConditionV8, map));
                }
                osList2.V(i2, lValueOf4.longValue());
            }
        }
        OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
        W<GreetingConditionV5> greetings = facilityConditionResponseV7.getGreetings();
        if (greetings == null || greetings.size() != osList3.Y()) {
            osList3.K();
            if (greetings != null) {
                for (GreetingConditionV5 greetingConditionV5 : greetings) {
                    Long lValueOf5 = map.get(greetingConditionV5);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.rn(m, greetingConditionV5, map));
                    }
                    osList3.k(lValueOf5.longValue());
                }
            }
        } else {
            int size3 = greetings.size();
            for (int i3 = 0; i3 < size3; i3++) {
                GreetingConditionV5 greetingConditionV6 = greetings.get(i3);
                Long lValueOf6 = map.get(greetingConditionV6);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.rn(m, greetingConditionV6, map));
                }
                osList3.V(i3, lValueOf6.longValue());
            }
        }
        OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
        W<ShopConditionV5> shops = facilityConditionResponseV7.getShops();
        if (shops == null || shops.size() != osList4.Y()) {
            osList4.K();
            if (shops != null) {
                for (ShopConditionV5 shopConditionV5 : shops) {
                    Long lValueOf7 = map.get(shopConditionV5);
                    if (lValueOf7 == null) {
                        lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.sn(m, shopConditionV5, map));
                    }
                    osList4.k(lValueOf7.longValue());
                }
            }
        } else {
            int size4 = shops.size();
            for (int i4 = 0; i4 < size4; i4++) {
                ShopConditionV5 shopConditionV6 = shops.get(i4);
                Long lValueOf8 = map.get(shopConditionV6);
                if (lValueOf8 == null) {
                    lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.sn(m, shopConditionV6, map));
                }
                osList4.V(i4, lValueOf8.longValue());
            }
        }
        OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
        W<RestaurantConditionV5> restaurants = facilityConditionResponseV7.getRestaurants();
        if (restaurants == null || restaurants.size() != osList5.Y()) {
            osList5.K();
            if (restaurants != null) {
                for (RestaurantConditionV5 restaurantConditionV5 : restaurants) {
                    Long lValueOf9 = map.get(restaurantConditionV5);
                    if (lValueOf9 == null) {
                        lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.sn(m, restaurantConditionV5, map));
                    }
                    osList5.k(lValueOf9.longValue());
                }
            }
        } else {
            int size5 = restaurants.size();
            for (int i9 = 0; i9 < size5; i9++) {
                RestaurantConditionV5 restaurantConditionV6 = restaurants.get(i9);
                Long lValueOf10 = map.get(restaurantConditionV6);
                if (lValueOf10 == null) {
                    lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.sn(m, restaurantConditionV6, map));
                }
                osList5.V(i9, lValueOf10.longValue());
            }
        }
        OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
        W<SnapPhotoConditionV5> snapPhotos = facilityConditionResponseV7.getSnapPhotos();
        if (snapPhotos == null || snapPhotos.size() != osList6.Y()) {
            osList6.K();
            if (snapPhotos != null) {
                for (SnapPhotoConditionV5 snapPhotoConditionV5 : snapPhotos) {
                    Long lValueOf11 = map.get(snapPhotoConditionV5);
                    if (lValueOf11 == null) {
                        lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.pn(m, snapPhotoConditionV5, map));
                    }
                    osList6.k(lValueOf11.longValue());
                }
            }
        } else {
            int size6 = snapPhotos.size();
            for (int i10 = 0; i10 < size6; i10++) {
                SnapPhotoConditionV5 snapPhotoConditionV6 = snapPhotos.get(i10);
                Long lValueOf12 = map.get(snapPhotoConditionV6);
                if (lValueOf12 == null) {
                    lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.pn(m, snapPhotoConditionV6, map));
                }
                osList6.V(i10, lValueOf12.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilityConditionResponseV7.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityConditionResponseV7.class);
        while (it.hasNext()) {
            FacilityConditionResponseV7 facilityConditionResponseV7 = (FacilityConditionResponseV7) it.next();
            if (!map.containsKey(facilityConditionResponseV7)) {
                if ((facilityConditionResponseV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityConditionResponseV7)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityConditionResponseV7;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilityConditionResponseV7, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityConditionResponseV7, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<AttractionConditionV7> attractions = facilityConditionResponseV7.getAttractions();
                if (attractions == null || attractions.size() != osList.Y()) {
                    osList.K();
                    if (attractions != null) {
                        for (AttractionConditionV7 attractionConditionV7 : attractions) {
                            Long lValueOf = map.get(attractionConditionV7);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.xn(m, attractionConditionV7, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = attractions.size();
                    for (int i = 0; i < size; i++) {
                        AttractionConditionV7 attractionConditionV8 = attractions.get(i);
                        Long lValueOf2 = map.get(attractionConditionV8);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.xn(m, attractionConditionV8, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<EntertainmentConditionV7> entertainments = facilityConditionResponseV7.getEntertainments();
                if (entertainments == null || entertainments.size() != osList2.Y()) {
                    osList2.K();
                    if (entertainments != null) {
                        for (EntertainmentConditionV7 entertainmentConditionV7 : entertainments) {
                            Long lValueOf3 = map.get(entertainmentConditionV7);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.nn(m, entertainmentConditionV7, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = entertainments.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        EntertainmentConditionV7 entertainmentConditionV8 = entertainments.get(i2);
                        Long lValueOf4 = map.get(entertainmentConditionV8);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.nn(m, entertainmentConditionV8, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                    }
                }
                OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
                W<GreetingConditionV5> greetings = facilityConditionResponseV7.getGreetings();
                if (greetings == null || greetings.size() != osList3.Y()) {
                    osList3.K();
                    if (greetings != null) {
                        for (GreetingConditionV5 greetingConditionV5 : greetings) {
                            Long lValueOf5 = map.get(greetingConditionV5);
                            if (lValueOf5 == null) {
                                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.rn(m, greetingConditionV5, map));
                            }
                            osList3.k(lValueOf5.longValue());
                        }
                    }
                } else {
                    int size3 = greetings.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        GreetingConditionV5 greetingConditionV6 = greetings.get(i3);
                        Long lValueOf6 = map.get(greetingConditionV6);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.rn(m, greetingConditionV6, map));
                        }
                        osList3.V(i3, lValueOf6.longValue());
                    }
                }
                OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
                W<ShopConditionV5> shops = facilityConditionResponseV7.getShops();
                if (shops == null || shops.size() != osList4.Y()) {
                    osList4.K();
                    if (shops != null) {
                        for (ShopConditionV5 shopConditionV5 : shops) {
                            Long lValueOf7 = map.get(shopConditionV5);
                            if (lValueOf7 == null) {
                                lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.sn(m, shopConditionV5, map));
                            }
                            osList4.k(lValueOf7.longValue());
                        }
                    }
                } else {
                    int size4 = shops.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        ShopConditionV5 shopConditionV6 = shops.get(i4);
                        Long lValueOf8 = map.get(shopConditionV6);
                        if (lValueOf8 == null) {
                            lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.sn(m, shopConditionV6, map));
                        }
                        osList4.V(i4, lValueOf8.longValue());
                    }
                }
                OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
                W<RestaurantConditionV5> restaurants = facilityConditionResponseV7.getRestaurants();
                if (restaurants == null || restaurants.size() != osList5.Y()) {
                    osList5.K();
                    if (restaurants != null) {
                        for (RestaurantConditionV5 restaurantConditionV5 : restaurants) {
                            Long lValueOf9 = map.get(restaurantConditionV5);
                            if (lValueOf9 == null) {
                                lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.sn(m, restaurantConditionV5, map));
                            }
                            osList5.k(lValueOf9.longValue());
                        }
                    }
                } else {
                    int size5 = restaurants.size();
                    for (int i9 = 0; i9 < size5; i9++) {
                        RestaurantConditionV5 restaurantConditionV6 = restaurants.get(i9);
                        Long lValueOf10 = map.get(restaurantConditionV6);
                        if (lValueOf10 == null) {
                            lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.sn(m, restaurantConditionV6, map));
                        }
                        osList5.V(i9, lValueOf10.longValue());
                    }
                }
                OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
                W<SnapPhotoConditionV5> snapPhotos = facilityConditionResponseV7.getSnapPhotos();
                if (snapPhotos == null || snapPhotos.size() != osList6.Y()) {
                    osList6.K();
                    if (snapPhotos != null) {
                        for (SnapPhotoConditionV5 snapPhotoConditionV5 : snapPhotos) {
                            Long lValueOf11 = map.get(snapPhotoConditionV5);
                            if (lValueOf11 == null) {
                                lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.pn(m, snapPhotoConditionV5, map));
                            }
                            osList6.k(lValueOf11.longValue());
                        }
                    }
                } else {
                    int size6 = snapPhotos.size();
                    for (int i10 = 0; i10 < size6; i10++) {
                        SnapPhotoConditionV5 snapPhotoConditionV6 = snapPhotos.get(i10);
                        Long lValueOf12 = map.get(snapPhotoConditionV6);
                        if (lValueOf12 == null) {
                            lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.pn(m, snapPhotoConditionV6, map));
                        }
                        osList6.V(i10, lValueOf12.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FacilityConditionResponseV7.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityconditionresponsev7realmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityconditionresponsev7realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7, io.realm.InterfaceC1611u0
    public void C2(W<RestaurantConditionV5> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("restaurants")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
                W<RestaurantConditionV5> w2 = new W<>();
                for (RestaurantConditionV5 restaurantConditionV5 : w) {
                    if (restaurantConditionV5 == null || AbstractC1490c0.Wm(restaurantConditionV5)) {
                        w2.add(restaurantConditionV5);
                    } else {
                        w2.add((RestaurantConditionV5) m.b1(restaurantConditionV5, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.h.e().i();
        OsList osListG = this.h.f().G(this.g.i);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RestaurantConditionV5) w.get(i);
                this.h.b(z);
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
            Z z2 = (RestaurantConditionV5) w.get(i);
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7, io.realm.InterfaceC1611u0
    public void E2(W<EntertainmentConditionV7> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("entertainments")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
                W<EntertainmentConditionV7> w2 = new W<>();
                for (EntertainmentConditionV7 entertainmentConditionV7 : w) {
                    if (entertainmentConditionV7 == null || AbstractC1490c0.Wm(entertainmentConditionV7)) {
                        w2.add(entertainmentConditionV7);
                    } else {
                        w2.add((EntertainmentConditionV7) m.b1(entertainmentConditionV7, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.h.e().i();
        OsList osListG = this.h.f().G(this.g.f);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (EntertainmentConditionV7) w.get(i);
                this.h.b(z);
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
            Z z2 = (EntertainmentConditionV7) w.get(i);
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7, io.realm.InterfaceC1611u0
    public void H4(W<SnapPhotoConditionV5> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("snapPhotos")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
                W<SnapPhotoConditionV5> w2 = new W<>();
                for (SnapPhotoConditionV5 snapPhotoConditionV5 : w) {
                    if (snapPhotoConditionV5 == null || AbstractC1490c0.Wm(snapPhotoConditionV5)) {
                        w2.add(snapPhotoConditionV5);
                    } else {
                        w2.add((SnapPhotoConditionV5) m.b1(snapPhotoConditionV5, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.h.e().i();
        OsList osListG = this.h.f().G(this.g.j);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (SnapPhotoConditionV5) w.get(i);
                this.h.b(z);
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
            Z z2 = (SnapPhotoConditionV5) w.get(i);
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<FacilityConditionResponseV7> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7, io.realm.InterfaceC1611u0
    public void L3(W<ShopConditionV5> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("shops")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
                W<ShopConditionV5> w2 = new W<>();
                for (ShopConditionV5 shopConditionV5 : w) {
                    if (shopConditionV5 == null || AbstractC1490c0.Wm(shopConditionV5)) {
                        w2.add(shopConditionV5);
                    } else {
                        w2.add((ShopConditionV5) m.b1(shopConditionV5, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.h.e().i();
        OsList osListG = this.h.f().G(this.g.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (ShopConditionV5) w.get(i);
                this.h.b(z);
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
            Z z2 = (ShopConditionV5) w.get(i);
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7, io.realm.InterfaceC1611u0
    /* JADX INFO: renamed from: Q1 */
    public W<GreetingConditionV5> getGreetings() {
        this.h.e().i();
        W<GreetingConditionV5> w = this.k;
        if (w != null) {
            return w;
        }
        W<GreetingConditionV5> w2 = new W<>(GreetingConditionV5.class, this.h.f().G(this.g.g), this.h.e());
        this.k = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7, io.realm.InterfaceC1611u0
    public void V3(W<AttractionConditionV7> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("attractions")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
                W<AttractionConditionV7> w2 = new W<>();
                for (AttractionConditionV7 attractionConditionV7 : w) {
                    if (attractionConditionV7 == null || AbstractC1490c0.Wm(attractionConditionV7)) {
                        w2.add(attractionConditionV7);
                    } else {
                        w2.add((AttractionConditionV7) m.b1(attractionConditionV7, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.h.e().i();
        OsList osListG = this.h.f().G(this.g.e);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (AttractionConditionV7) w.get(i);
                this.h.b(z);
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
            Z z2 = (AttractionConditionV7) w.get(i);
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7, io.realm.InterfaceC1611u0
    public void k2(W<GreetingConditionV5> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("greetings")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
                W<GreetingConditionV5> w2 = new W<>();
                for (GreetingConditionV5 greetingConditionV5 : w) {
                    if (greetingConditionV5 == null || AbstractC1490c0.Wm(greetingConditionV5)) {
                        w2.add(greetingConditionV5);
                    } else {
                        w2.add((GreetingConditionV5) m.b1(greetingConditionV5, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.h.e().i();
        OsList osListG = this.h.f().G(this.g.g);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (GreetingConditionV5) w.get(i);
                this.h.b(z);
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
            Z z2 = (GreetingConditionV5) w.get(i);
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7, io.realm.InterfaceC1611u0
    /* JADX INFO: renamed from: l3 */
    public W<ShopConditionV5> getShops() {
        this.h.e().i();
        W<ShopConditionV5> w = this.l;
        if (w != null) {
            return w;
        }
        W<ShopConditionV5> w2 = new W<>(ShopConditionV5.class, this.h.f().G(this.g.h), this.h.e());
        this.l = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7, io.realm.InterfaceC1611u0
    /* JADX INFO: renamed from: p2 */
    public W<EntertainmentConditionV7> getEntertainments() {
        this.h.e().i();
        W<EntertainmentConditionV7> w = this.j;
        if (w != null) {
            return w;
        }
        W<EntertainmentConditionV7> w2 = new W<>(EntertainmentConditionV7.class, this.h.f().G(this.g.f), this.h.e());
        this.j = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7, io.realm.InterfaceC1611u0
    /* JADX INFO: renamed from: r2 */
    public W<RestaurantConditionV5> getRestaurants() {
        this.h.e().i();
        W<RestaurantConditionV5> w = this.m;
        if (w != null) {
            return w;
        }
        W<RestaurantConditionV5> w2 = new W<>(RestaurantConditionV5.class, this.h.f().G(this.g.i), this.h.e());
        this.m = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7, io.realm.InterfaceC1611u0
    /* JADX INFO: renamed from: v4 */
    public W<SnapPhotoConditionV5> getSnapPhotos() {
        this.h.e().i();
        W<SnapPhotoConditionV5> w = this.n;
        if (w != null) {
            return w;
        }
        W<SnapPhotoConditionV5> w2 = new W<>(SnapPhotoConditionV5.class, this.h.f().G(this.g.j), this.h.e());
        this.n = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7, io.realm.InterfaceC1611u0
    /* JADX INFO: renamed from: w3 */
    public W<AttractionConditionV7> getAttractions() {
        this.h.e().i();
        W<AttractionConditionV7> w = this.i;
        if (w != null) {
            return w;
        }
        W<AttractionConditionV7> w2 = new W<>(AttractionConditionV7.class, this.h.f().G(this.g.e), this.h.e());
        this.i = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }
}
