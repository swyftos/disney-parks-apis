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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse;
import jp.tokyodisneyresort.portalapp.domain.data.Suspension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy extends FacilitySuspensionResponse implements io.realm.internal.o, InterfaceC1626x0 {
    private static final OsObjectSchemaInfo o = jn();
    private a g;
    private J<FacilitySuspensionResponse> h;
    private W<Suspension> i;
    private W<Suspension> j;
    private W<Suspension> k;
    private W<Suspension> l;
    private W<Suspension> m;
    private W<Suspension> n;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FacilitySuspensionResponse");
            this.e = a("attractions", "attractions", osObjectSchemaInfoB);
            this.f = a("entertainments", "entertainments", osObjectSchemaInfoB);
            this.g = a("greetings", "greetings", osObjectSchemaInfoB);
            this.h = a("shops", "shops", osObjectSchemaInfoB);
            this.i = a("restaurants", "restaurants", osObjectSchemaInfoB);
            this.j = a("serviceSpots", "serviceSpots", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy() {
        this.h.k();
    }

    public static FacilitySuspensionResponse fn(M m, a aVar, FacilitySuspensionResponse facilitySuspensionResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(facilitySuspensionResponse);
        if (oVar != null) {
            return (FacilitySuspensionResponse) oVar;
        }
        Set<EnumC1610u> set2 = set;
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitysuspensionresponserealmproxyPn = pn(m, new OsObjectBuilder(m.n1(FacilitySuspensionResponse.class), set2).o1());
        map.put(facilitySuspensionResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitysuspensionresponserealmproxyPn);
        W<Suspension> attractions = facilitySuspensionResponse.getAttractions();
        if (attractions != null) {
            W<Suspension> attractions2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitysuspensionresponserealmproxyPn.getAttractions();
            attractions2.clear();
            int i = 0;
            while (i < attractions.size()) {
                Suspension suspension = attractions.get(i);
                Suspension suspension2 = (Suspension) map.get(suspension);
                if (suspension2 != null) {
                    attractions2.add(suspension2);
                } else {
                    attractions2.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.a) m.Y().h(Suspension.class), suspension, z, map, set2));
                }
                i++;
                set2 = set;
            }
        }
        W<Suspension> entertainments = facilitySuspensionResponse.getEntertainments();
        if (entertainments != null) {
            W<Suspension> entertainments2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitysuspensionresponserealmproxyPn.getEntertainments();
            entertainments2.clear();
            for (int i2 = 0; i2 < entertainments.size(); i2++) {
                Suspension suspension3 = entertainments.get(i2);
                Suspension suspension4 = (Suspension) map.get(suspension3);
                if (suspension4 != null) {
                    entertainments2.add(suspension4);
                } else {
                    entertainments2.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.a) m.Y().h(Suspension.class), suspension3, z, map, set));
                }
            }
        }
        W<Suspension> greetings = facilitySuspensionResponse.getGreetings();
        if (greetings != null) {
            W<Suspension> greetings2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitysuspensionresponserealmproxyPn.getGreetings();
            greetings2.clear();
            for (int i3 = 0; i3 < greetings.size(); i3++) {
                Suspension suspension5 = greetings.get(i3);
                Suspension suspension6 = (Suspension) map.get(suspension5);
                if (suspension6 != null) {
                    greetings2.add(suspension6);
                } else {
                    greetings2.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.a) m.Y().h(Suspension.class), suspension5, z, map, set));
                }
            }
        }
        W<Suspension> shops = facilitySuspensionResponse.getShops();
        if (shops != null) {
            W<Suspension> shops2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitysuspensionresponserealmproxyPn.getShops();
            shops2.clear();
            for (int i4 = 0; i4 < shops.size(); i4++) {
                Suspension suspension7 = shops.get(i4);
                Suspension suspension8 = (Suspension) map.get(suspension7);
                if (suspension8 != null) {
                    shops2.add(suspension8);
                } else {
                    shops2.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.a) m.Y().h(Suspension.class), suspension7, z, map, set));
                }
            }
        }
        W<Suspension> restaurants = facilitySuspensionResponse.getRestaurants();
        if (restaurants != null) {
            W<Suspension> restaurants2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitysuspensionresponserealmproxyPn.getRestaurants();
            restaurants2.clear();
            for (int i9 = 0; i9 < restaurants.size(); i9++) {
                Suspension suspension9 = restaurants.get(i9);
                Suspension suspension10 = (Suspension) map.get(suspension9);
                if (suspension10 != null) {
                    restaurants2.add(suspension10);
                } else {
                    restaurants2.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.a) m.Y().h(Suspension.class), suspension9, z, map, set));
                }
            }
        }
        W<Suspension> serviceSpots = facilitySuspensionResponse.getServiceSpots();
        if (serviceSpots != null) {
            W<Suspension> serviceSpots2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitysuspensionresponserealmproxyPn.getServiceSpots();
            serviceSpots2.clear();
            for (int i10 = 0; i10 < serviceSpots.size(); i10++) {
                Suspension suspension11 = serviceSpots.get(i10);
                Suspension suspension12 = (Suspension) map.get(suspension11);
                if (suspension12 != null) {
                    serviceSpots2.add(suspension12);
                } else {
                    serviceSpots2.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.a) m.Y().h(Suspension.class), suspension11, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitysuspensionresponserealmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilitySuspensionResponse gn(M m, a aVar, FacilitySuspensionResponse facilitySuspensionResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((facilitySuspensionResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilitySuspensionResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilitySuspensionResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return facilitySuspensionResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(facilitySuspensionResponse);
        return z2 != null ? (FacilitySuspensionResponse) z2 : fn(m, aVar, facilitySuspensionResponse, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilitySuspensionResponse in(FacilitySuspensionResponse facilitySuspensionResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FacilitySuspensionResponse facilitySuspensionResponse2;
        if (i > i2 || facilitySuspensionResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(facilitySuspensionResponse);
        if (aVar == null) {
            facilitySuspensionResponse2 = new FacilitySuspensionResponse();
            map.put(facilitySuspensionResponse, new io.realm.internal.o.a<>(i, facilitySuspensionResponse2));
        } else {
            if (i >= aVar.a) {
                return (FacilitySuspensionResponse) aVar.b;
            }
            FacilitySuspensionResponse facilitySuspensionResponse3 = (FacilitySuspensionResponse) aVar.b;
            aVar.a = i;
            facilitySuspensionResponse2 = facilitySuspensionResponse3;
        }
        if (i == i2) {
            facilitySuspensionResponse2.V3(null);
        } else {
            W<Suspension> attractions = facilitySuspensionResponse.getAttractions();
            W<Suspension> w = new W<>();
            facilitySuspensionResponse2.V3(w);
            int i3 = i + 1;
            int size = attractions.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.gn(attractions.get(i4), i3, i2, map));
            }
        }
        if (i == i2) {
            facilitySuspensionResponse2.E2(null);
        } else {
            W<Suspension> entertainments = facilitySuspensionResponse.getEntertainments();
            W<Suspension> w2 = new W<>();
            facilitySuspensionResponse2.E2(w2);
            int i9 = i + 1;
            int size2 = entertainments.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.gn(entertainments.get(i10), i9, i2, map));
            }
        }
        if (i == i2) {
            facilitySuspensionResponse2.k2(null);
        } else {
            W<Suspension> greetings = facilitySuspensionResponse.getGreetings();
            W<Suspension> w3 = new W<>();
            facilitySuspensionResponse2.k2(w3);
            int i11 = i + 1;
            int size3 = greetings.size();
            for (int i12 = 0; i12 < size3; i12++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.gn(greetings.get(i12), i11, i2, map));
            }
        }
        if (i == i2) {
            facilitySuspensionResponse2.L3(null);
        } else {
            W<Suspension> shops = facilitySuspensionResponse.getShops();
            W<Suspension> w8 = new W<>();
            facilitySuspensionResponse2.L3(w8);
            int i13 = i + 1;
            int size4 = shops.size();
            for (int i14 = 0; i14 < size4; i14++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.gn(shops.get(i14), i13, i2, map));
            }
        }
        if (i == i2) {
            facilitySuspensionResponse2.C2(null);
        } else {
            W<Suspension> restaurants = facilitySuspensionResponse.getRestaurants();
            W<Suspension> w9 = new W<>();
            facilitySuspensionResponse2.C2(w9);
            int i15 = i + 1;
            int size5 = restaurants.size();
            for (int i16 = 0; i16 < size5; i16++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.gn(restaurants.get(i16), i15, i2, map));
            }
        }
        if (i == i2) {
            facilitySuspensionResponse2.k5(null);
            return facilitySuspensionResponse2;
        }
        W<Suspension> serviceSpots = facilitySuspensionResponse.getServiceSpots();
        W<Suspension> w10 = new W<>();
        facilitySuspensionResponse2.k5(w10);
        int i17 = i + 1;
        int size6 = serviceSpots.size();
        for (int i18 = 0; i18 < size6; i18++) {
            w10.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.gn(serviceSpots.get(i18), i17, i2, map));
        }
        return facilitySuspensionResponse2;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FacilitySuspensionResponse", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.LIST;
        bVar.a("", "attractions", realmFieldType, "Suspension");
        bVar.a("", "entertainments", realmFieldType, "Suspension");
        bVar.a("", "greetings", realmFieldType, "Suspension");
        bVar.a("", "shops", realmFieldType, "Suspension");
        bVar.a("", "restaurants", realmFieldType, "Suspension");
        bVar.a("", "serviceSpots", realmFieldType, "Suspension");
        return bVar.d();
    }

    public static OsObjectSchemaInfo kn() {
        return o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, FacilitySuspensionResponse facilitySuspensionResponse, Map<Z, Long> map) {
        if ((facilitySuspensionResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilitySuspensionResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilitySuspensionResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilitySuspensionResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilitySuspensionResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilitySuspensionResponse, Long.valueOf(jCreateRow));
        W<Suspension> attractions = facilitySuspensionResponse.getAttractions();
        if (attractions != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (Suspension suspension : attractions) {
                Long lValueOf = map.get(suspension);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, suspension, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        W<Suspension> entertainments = facilitySuspensionResponse.getEntertainments();
        if (entertainments != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (Suspension suspension2 : entertainments) {
                Long lValueOf2 = map.get(suspension2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, suspension2, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        W<Suspension> greetings = facilitySuspensionResponse.getGreetings();
        if (greetings != null) {
            OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
            for (Suspension suspension3 : greetings) {
                Long lValueOf3 = map.get(suspension3);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, suspension3, map));
                }
                osList3.k(lValueOf3.longValue());
            }
        }
        W<Suspension> shops = facilitySuspensionResponse.getShops();
        if (shops != null) {
            OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
            for (Suspension suspension4 : shops) {
                Long lValueOf4 = map.get(suspension4);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, suspension4, map));
                }
                osList4.k(lValueOf4.longValue());
            }
        }
        W<Suspension> restaurants = facilitySuspensionResponse.getRestaurants();
        if (restaurants != null) {
            OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
            for (Suspension suspension5 : restaurants) {
                Long lValueOf5 = map.get(suspension5);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, suspension5, map));
                }
                osList5.k(lValueOf5.longValue());
            }
        }
        W<Suspension> serviceSpots = facilitySuspensionResponse.getServiceSpots();
        if (serviceSpots != null) {
            OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
            for (Suspension suspension6 : serviceSpots) {
                Long lValueOf6 = map.get(suspension6);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, suspension6, map));
                }
                osList6.k(lValueOf6.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilitySuspensionResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilitySuspensionResponse.class);
        while (it.hasNext()) {
            FacilitySuspensionResponse facilitySuspensionResponse = (FacilitySuspensionResponse) it.next();
            if (!map.containsKey(facilitySuspensionResponse)) {
                if ((facilitySuspensionResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilitySuspensionResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilitySuspensionResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilitySuspensionResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilitySuspensionResponse, Long.valueOf(jCreateRow));
                W<Suspension> attractions = facilitySuspensionResponse.getAttractions();
                if (attractions != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (Suspension suspension : attractions) {
                        Long lValueOf = map.get(suspension);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, suspension, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                W<Suspension> entertainments = facilitySuspensionResponse.getEntertainments();
                if (entertainments != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (Suspension suspension2 : entertainments) {
                        Long lValueOf2 = map.get(suspension2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, suspension2, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
                W<Suspension> greetings = facilitySuspensionResponse.getGreetings();
                if (greetings != null) {
                    OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
                    for (Suspension suspension3 : greetings) {
                        Long lValueOf3 = map.get(suspension3);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, suspension3, map));
                        }
                        osList3.k(lValueOf3.longValue());
                    }
                }
                W<Suspension> shops = facilitySuspensionResponse.getShops();
                if (shops != null) {
                    OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
                    for (Suspension suspension4 : shops) {
                        Long lValueOf4 = map.get(suspension4);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, suspension4, map));
                        }
                        osList4.k(lValueOf4.longValue());
                    }
                }
                W<Suspension> restaurants = facilitySuspensionResponse.getRestaurants();
                if (restaurants != null) {
                    OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
                    for (Suspension suspension5 : restaurants) {
                        Long lValueOf5 = map.get(suspension5);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, suspension5, map));
                        }
                        osList5.k(lValueOf5.longValue());
                    }
                }
                W<Suspension> serviceSpots = facilitySuspensionResponse.getServiceSpots();
                if (serviceSpots != null) {
                    OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
                    for (Suspension suspension6 : serviceSpots) {
                        Long lValueOf6 = map.get(suspension6);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.jn(m, suspension6, map));
                        }
                        osList6.k(lValueOf6.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, FacilitySuspensionResponse facilitySuspensionResponse, Map<Z, Long> map) {
        if ((facilitySuspensionResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilitySuspensionResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilitySuspensionResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilitySuspensionResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilitySuspensionResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilitySuspensionResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<Suspension> attractions = facilitySuspensionResponse.getAttractions();
        if (attractions == null || attractions.size() != osList.Y()) {
            osList.K();
            if (attractions != null) {
                for (Suspension suspension : attractions) {
                    Long lValueOf = map.get(suspension);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = attractions.size();
            for (int i = 0; i < size; i++) {
                Suspension suspension2 = attractions.get(i);
                Long lValueOf2 = map.get(suspension2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<Suspension> entertainments = facilitySuspensionResponse.getEntertainments();
        if (entertainments == null || entertainments.size() != osList2.Y()) {
            osList2.K();
            if (entertainments != null) {
                for (Suspension suspension3 : entertainments) {
                    Long lValueOf3 = map.get(suspension3);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension3, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = entertainments.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Suspension suspension4 = entertainments.get(i2);
                Long lValueOf4 = map.get(suspension4);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension4, map));
                }
                osList2.V(i2, lValueOf4.longValue());
            }
        }
        OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
        W<Suspension> greetings = facilitySuspensionResponse.getGreetings();
        if (greetings == null || greetings.size() != osList3.Y()) {
            osList3.K();
            if (greetings != null) {
                for (Suspension suspension5 : greetings) {
                    Long lValueOf5 = map.get(suspension5);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension5, map));
                    }
                    osList3.k(lValueOf5.longValue());
                }
            }
        } else {
            int size3 = greetings.size();
            for (int i3 = 0; i3 < size3; i3++) {
                Suspension suspension6 = greetings.get(i3);
                Long lValueOf6 = map.get(suspension6);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension6, map));
                }
                osList3.V(i3, lValueOf6.longValue());
            }
        }
        OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
        W<Suspension> shops = facilitySuspensionResponse.getShops();
        if (shops == null || shops.size() != osList4.Y()) {
            osList4.K();
            if (shops != null) {
                for (Suspension suspension7 : shops) {
                    Long lValueOf7 = map.get(suspension7);
                    if (lValueOf7 == null) {
                        lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension7, map));
                    }
                    osList4.k(lValueOf7.longValue());
                }
            }
        } else {
            int size4 = shops.size();
            for (int i4 = 0; i4 < size4; i4++) {
                Suspension suspension8 = shops.get(i4);
                Long lValueOf8 = map.get(suspension8);
                if (lValueOf8 == null) {
                    lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension8, map));
                }
                osList4.V(i4, lValueOf8.longValue());
            }
        }
        OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
        W<Suspension> restaurants = facilitySuspensionResponse.getRestaurants();
        if (restaurants == null || restaurants.size() != osList5.Y()) {
            osList5.K();
            if (restaurants != null) {
                for (Suspension suspension9 : restaurants) {
                    Long lValueOf9 = map.get(suspension9);
                    if (lValueOf9 == null) {
                        lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension9, map));
                    }
                    osList5.k(lValueOf9.longValue());
                }
            }
        } else {
            int size5 = restaurants.size();
            for (int i9 = 0; i9 < size5; i9++) {
                Suspension suspension10 = restaurants.get(i9);
                Long lValueOf10 = map.get(suspension10);
                if (lValueOf10 == null) {
                    lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension10, map));
                }
                osList5.V(i9, lValueOf10.longValue());
            }
        }
        OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
        W<Suspension> serviceSpots = facilitySuspensionResponse.getServiceSpots();
        if (serviceSpots == null || serviceSpots.size() != osList6.Y()) {
            osList6.K();
            if (serviceSpots != null) {
                for (Suspension suspension11 : serviceSpots) {
                    Long lValueOf11 = map.get(suspension11);
                    if (lValueOf11 == null) {
                        lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension11, map));
                    }
                    osList6.k(lValueOf11.longValue());
                }
            }
        } else {
            int size6 = serviceSpots.size();
            for (int i10 = 0; i10 < size6; i10++) {
                Suspension suspension12 = serviceSpots.get(i10);
                Long lValueOf12 = map.get(suspension12);
                if (lValueOf12 == null) {
                    lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension12, map));
                }
                osList6.V(i10, lValueOf12.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilitySuspensionResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilitySuspensionResponse.class);
        while (it.hasNext()) {
            FacilitySuspensionResponse facilitySuspensionResponse = (FacilitySuspensionResponse) it.next();
            if (!map.containsKey(facilitySuspensionResponse)) {
                if ((facilitySuspensionResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilitySuspensionResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilitySuspensionResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilitySuspensionResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilitySuspensionResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<Suspension> attractions = facilitySuspensionResponse.getAttractions();
                if (attractions == null || attractions.size() != osList.Y()) {
                    osList.K();
                    if (attractions != null) {
                        for (Suspension suspension : attractions) {
                            Long lValueOf = map.get(suspension);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = attractions.size();
                    for (int i = 0; i < size; i++) {
                        Suspension suspension2 = attractions.get(i);
                        Long lValueOf2 = map.get(suspension2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<Suspension> entertainments = facilitySuspensionResponse.getEntertainments();
                if (entertainments == null || entertainments.size() != osList2.Y()) {
                    osList2.K();
                    if (entertainments != null) {
                        for (Suspension suspension3 : entertainments) {
                            Long lValueOf3 = map.get(suspension3);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension3, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = entertainments.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        Suspension suspension4 = entertainments.get(i2);
                        Long lValueOf4 = map.get(suspension4);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension4, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                    }
                }
                OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
                W<Suspension> greetings = facilitySuspensionResponse.getGreetings();
                if (greetings == null || greetings.size() != osList3.Y()) {
                    osList3.K();
                    if (greetings != null) {
                        for (Suspension suspension5 : greetings) {
                            Long lValueOf5 = map.get(suspension5);
                            if (lValueOf5 == null) {
                                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension5, map));
                            }
                            osList3.k(lValueOf5.longValue());
                        }
                    }
                } else {
                    int size3 = greetings.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        Suspension suspension6 = greetings.get(i3);
                        Long lValueOf6 = map.get(suspension6);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension6, map));
                        }
                        osList3.V(i3, lValueOf6.longValue());
                    }
                }
                OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
                W<Suspension> shops = facilitySuspensionResponse.getShops();
                if (shops == null || shops.size() != osList4.Y()) {
                    osList4.K();
                    if (shops != null) {
                        for (Suspension suspension7 : shops) {
                            Long lValueOf7 = map.get(suspension7);
                            if (lValueOf7 == null) {
                                lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension7, map));
                            }
                            osList4.k(lValueOf7.longValue());
                        }
                    }
                } else {
                    int size4 = shops.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        Suspension suspension8 = shops.get(i4);
                        Long lValueOf8 = map.get(suspension8);
                        if (lValueOf8 == null) {
                            lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension8, map));
                        }
                        osList4.V(i4, lValueOf8.longValue());
                    }
                }
                OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
                W<Suspension> restaurants = facilitySuspensionResponse.getRestaurants();
                if (restaurants == null || restaurants.size() != osList5.Y()) {
                    osList5.K();
                    if (restaurants != null) {
                        for (Suspension suspension9 : restaurants) {
                            Long lValueOf9 = map.get(suspension9);
                            if (lValueOf9 == null) {
                                lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension9, map));
                            }
                            osList5.k(lValueOf9.longValue());
                        }
                    }
                } else {
                    int size5 = restaurants.size();
                    for (int i9 = 0; i9 < size5; i9++) {
                        Suspension suspension10 = restaurants.get(i9);
                        Long lValueOf10 = map.get(suspension10);
                        if (lValueOf10 == null) {
                            lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension10, map));
                        }
                        osList5.V(i9, lValueOf10.longValue());
                    }
                }
                OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
                W<Suspension> serviceSpots = facilitySuspensionResponse.getServiceSpots();
                if (serviceSpots == null || serviceSpots.size() != osList6.Y()) {
                    osList6.K();
                    if (serviceSpots != null) {
                        for (Suspension suspension11 : serviceSpots) {
                            Long lValueOf11 = map.get(suspension11);
                            if (lValueOf11 == null) {
                                lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension11, map));
                            }
                            osList6.k(lValueOf11.longValue());
                        }
                    }
                } else {
                    int size6 = serviceSpots.size();
                    for (int i10 = 0; i10 < size6; i10++) {
                        Suspension suspension12 = serviceSpots.get(i10);
                        Long lValueOf12 = map.get(suspension12);
                        if (lValueOf12 == null) {
                            lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy.ln(m, suspension12, map));
                        }
                        osList6.V(i10, lValueOf12.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FacilitySuspensionResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitysuspensionresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitySuspensionResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitysuspensionresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse, io.realm.InterfaceC1626x0
    public void C2(W<Suspension> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("restaurants")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
                W<Suspension> w2 = new W<>();
                for (Suspension suspension : w) {
                    if (suspension == null || AbstractC1490c0.Wm(suspension)) {
                        w2.add(suspension);
                    } else {
                        w2.add((Suspension) m.Z0(suspension, new EnumC1610u[0]));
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
                Z z = (Suspension) w.get(i);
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
            Z z2 = (Suspension) w.get(i);
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse, io.realm.InterfaceC1626x0
    public void E2(W<Suspension> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("entertainments")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
                W<Suspension> w2 = new W<>();
                for (Suspension suspension : w) {
                    if (suspension == null || AbstractC1490c0.Wm(suspension)) {
                        w2.add(suspension);
                    } else {
                        w2.add((Suspension) m.Z0(suspension, new EnumC1610u[0]));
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
                Z z = (Suspension) w.get(i);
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
            Z z2 = (Suspension) w.get(i);
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse, io.realm.InterfaceC1626x0
    /* JADX INFO: renamed from: G4 */
    public W<Suspension> getServiceSpots() {
        this.h.e().i();
        W<Suspension> w = this.n;
        if (w != null) {
            return w;
        }
        W<Suspension> w2 = new W<>(Suspension.class, this.h.f().G(this.g.j), this.h.e());
        this.n = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<FacilitySuspensionResponse> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse, io.realm.InterfaceC1626x0
    public void L3(W<Suspension> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("shops")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
                W<Suspension> w2 = new W<>();
                for (Suspension suspension : w) {
                    if (suspension == null || AbstractC1490c0.Wm(suspension)) {
                        w2.add(suspension);
                    } else {
                        w2.add((Suspension) m.Z0(suspension, new EnumC1610u[0]));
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
                Z z = (Suspension) w.get(i);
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
            Z z2 = (Suspension) w.get(i);
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse, io.realm.InterfaceC1626x0
    /* JADX INFO: renamed from: Q1 */
    public W<Suspension> getGreetings() {
        this.h.e().i();
        W<Suspension> w = this.k;
        if (w != null) {
            return w;
        }
        W<Suspension> w2 = new W<>(Suspension.class, this.h.f().G(this.g.g), this.h.e());
        this.k = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse, io.realm.InterfaceC1626x0
    public void V3(W<Suspension> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("attractions")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
                W<Suspension> w2 = new W<>();
                for (Suspension suspension : w) {
                    if (suspension == null || AbstractC1490c0.Wm(suspension)) {
                        w2.add(suspension);
                    } else {
                        w2.add((Suspension) m.Z0(suspension, new EnumC1610u[0]));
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
                Z z = (Suspension) w.get(i);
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
            Z z2 = (Suspension) w.get(i);
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse, io.realm.InterfaceC1626x0
    public void k2(W<Suspension> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("greetings")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
                W<Suspension> w2 = new W<>();
                for (Suspension suspension : w) {
                    if (suspension == null || AbstractC1490c0.Wm(suspension)) {
                        w2.add(suspension);
                    } else {
                        w2.add((Suspension) m.Z0(suspension, new EnumC1610u[0]));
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
                Z z = (Suspension) w.get(i);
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
            Z z2 = (Suspension) w.get(i);
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse, io.realm.InterfaceC1626x0
    public void k5(W<Suspension> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("serviceSpots")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
                W<Suspension> w2 = new W<>();
                for (Suspension suspension : w) {
                    if (suspension == null || AbstractC1490c0.Wm(suspension)) {
                        w2.add(suspension);
                    } else {
                        w2.add((Suspension) m.Z0(suspension, new EnumC1610u[0]));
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
                Z z = (Suspension) w.get(i);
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
            Z z2 = (Suspension) w.get(i);
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse, io.realm.InterfaceC1626x0
    /* JADX INFO: renamed from: l3 */
    public W<Suspension> getShops() {
        this.h.e().i();
        W<Suspension> w = this.l;
        if (w != null) {
            return w;
        }
        W<Suspension> w2 = new W<>(Suspension.class, this.h.f().G(this.g.h), this.h.e());
        this.l = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse, io.realm.InterfaceC1626x0
    /* JADX INFO: renamed from: p2 */
    public W<Suspension> getEntertainments() {
        this.h.e().i();
        W<Suspension> w = this.j;
        if (w != null) {
            return w;
        }
        W<Suspension> w2 = new W<>(Suspension.class, this.h.f().G(this.g.f), this.h.e());
        this.j = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse, io.realm.InterfaceC1626x0
    /* JADX INFO: renamed from: r2 */
    public W<Suspension> getRestaurants() {
        this.h.e().i();
        W<Suspension> w = this.m;
        if (w != null) {
            return w;
        }
        W<Suspension> w2 = new W<>(Suspension.class, this.h.f().G(this.g.i), this.h.e());
        this.m = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse, io.realm.InterfaceC1626x0
    /* JADX INFO: renamed from: w3 */
    public W<Suspension> getAttractions() {
        this.h.e().i();
        W<Suspension> w = this.i;
        if (w != null) {
            return w;
        }
        W<Suspension> w2 = new W<>(Suspension.class, this.h.f().G(this.g.e), this.h.e());
        this.i = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }
}
