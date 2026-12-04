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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetPhotosResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy extends PhotoGetPhotosResponseV2 implements io.realm.internal.o, Q0 {
    private static final OsObjectSchemaInfo g = fn();
    private a c;
    private J<PhotoGetPhotosResponseV2> d;
    private W<PhotoImageV2> e;
    private W<PhotoFacility> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoGetPhotosResponseV2");
            this.e = a("photos", "photos", osObjectSchemaInfoB);
            this.f = a("facilities", "facilities", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy() {
        this.d.k();
    }

    public static PhotoGetPhotosResponseV2 bn(M m, a aVar, PhotoGetPhotosResponseV2 photoGetPhotosResponseV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoGetPhotosResponseV2);
        if (oVar != null) {
            return (PhotoGetPhotosResponseV2) oVar;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetphotosresponsev2realmproxyLn = ln(m, new OsObjectBuilder(m.n1(PhotoGetPhotosResponseV2.class), set).o1());
        map.put(photoGetPhotosResponseV2, jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetphotosresponsev2realmproxyLn);
        W<PhotoImageV2> photos = photoGetPhotosResponseV2.getPhotos();
        if (photos != null) {
            W<PhotoImageV2> photos2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetphotosresponsev2realmproxyLn.getPhotos();
            photos2.clear();
            for (int i = 0; i < photos.size(); i++) {
                PhotoImageV2 photoImageV2 = photos.get(i);
                PhotoImageV2 photoImageV3 = (PhotoImageV2) map.get(photoImageV2);
                if (photoImageV3 != null) {
                    photos2.add(photoImageV3);
                } else {
                    photos2.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.tn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.a) m.Y().h(PhotoImageV2.class), photoImageV2, z, map, set));
                }
            }
        }
        W<PhotoFacility> facilities = photoGetPhotosResponseV2.getFacilities();
        if (facilities != null) {
            W<PhotoFacility> facilities2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetphotosresponsev2realmproxyLn.getFacilities();
            facilities2.clear();
            for (int i2 = 0; i2 < facilities.size(); i2++) {
                PhotoFacility photoFacility = facilities.get(i2);
                PhotoFacility photoFacility2 = (PhotoFacility) map.get(photoFacility);
                if (photoFacility2 != null) {
                    facilities2.add(photoFacility2);
                } else {
                    facilities2.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.a) m.Y().h(PhotoFacility.class), photoFacility, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetphotosresponsev2realmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoGetPhotosResponseV2 cn(M m, a aVar, PhotoGetPhotosResponseV2 photoGetPhotosResponseV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoGetPhotosResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoGetPhotosResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoGetPhotosResponseV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoGetPhotosResponseV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoGetPhotosResponseV2);
        return z2 != null ? (PhotoGetPhotosResponseV2) z2 : bn(m, aVar, photoGetPhotosResponseV2, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoGetPhotosResponseV2 en(PhotoGetPhotosResponseV2 photoGetPhotosResponseV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoGetPhotosResponseV2 photoGetPhotosResponseV3;
        if (i > i2 || photoGetPhotosResponseV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoGetPhotosResponseV2);
        if (aVar == null) {
            photoGetPhotosResponseV3 = new PhotoGetPhotosResponseV2();
            map.put(photoGetPhotosResponseV2, new io.realm.internal.o.a<>(i, photoGetPhotosResponseV3));
        } else {
            if (i >= aVar.a) {
                return (PhotoGetPhotosResponseV2) aVar.b;
            }
            PhotoGetPhotosResponseV2 photoGetPhotosResponseV4 = (PhotoGetPhotosResponseV2) aVar.b;
            aVar.a = i;
            photoGetPhotosResponseV3 = photoGetPhotosResponseV4;
        }
        if (i == i2) {
            photoGetPhotosResponseV3.ie(null);
        } else {
            W<PhotoImageV2> photos = photoGetPhotosResponseV2.getPhotos();
            W<PhotoImageV2> w = new W<>();
            photoGetPhotosResponseV3.ie(w);
            int i3 = i + 1;
            int size = photos.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.vn(photos.get(i4), i3, i2, map));
            }
        }
        if (i == i2) {
            photoGetPhotosResponseV3.F4(null);
            return photoGetPhotosResponseV3;
        }
        W<PhotoFacility> facilities = photoGetPhotosResponseV2.getFacilities();
        W<PhotoFacility> w2 = new W<>();
        photoGetPhotosResponseV3.F4(w2);
        int i9 = i + 1;
        int size2 = facilities.size();
        for (int i10 = 0; i10 < size2; i10++) {
            w2.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.en(facilities.get(i10), i9, i2, map));
        }
        return photoGetPhotosResponseV3;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoGetPhotosResponseV2", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.LIST;
        bVar.a("", "photos", realmFieldType, "PhotoImageV2");
        bVar.a("", "facilities", realmFieldType, "PhotoFacility");
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, PhotoGetPhotosResponseV2 photoGetPhotosResponseV2, Map<Z, Long> map) {
        if ((photoGetPhotosResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoGetPhotosResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoGetPhotosResponseV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoGetPhotosResponseV2.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoGetPhotosResponseV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoGetPhotosResponseV2, Long.valueOf(jCreateRow));
        W<PhotoImageV2> photos = photoGetPhotosResponseV2.getPhotos();
        if (photos != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (PhotoImageV2 photoImageV2 : photos) {
                Long lValueOf = map.get(photoImageV2);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.yn(m, photoImageV2, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        W<PhotoFacility> facilities = photoGetPhotosResponseV2.getFacilities();
        if (facilities != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (PhotoFacility photoFacility : facilities) {
                Long lValueOf2 = map.get(photoFacility);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.hn(m, photoFacility, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoGetPhotosResponseV2.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoGetPhotosResponseV2.class);
        while (it.hasNext()) {
            PhotoGetPhotosResponseV2 photoGetPhotosResponseV2 = (PhotoGetPhotosResponseV2) it.next();
            if (!map.containsKey(photoGetPhotosResponseV2)) {
                if ((photoGetPhotosResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoGetPhotosResponseV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoGetPhotosResponseV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoGetPhotosResponseV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoGetPhotosResponseV2, Long.valueOf(jCreateRow));
                W<PhotoImageV2> photos = photoGetPhotosResponseV2.getPhotos();
                if (photos != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (PhotoImageV2 photoImageV2 : photos) {
                        Long lValueOf = map.get(photoImageV2);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.yn(m, photoImageV2, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                W<PhotoFacility> facilities = photoGetPhotosResponseV2.getFacilities();
                if (facilities != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (PhotoFacility photoFacility : facilities) {
                        Long lValueOf2 = map.get(photoFacility);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.hn(m, photoFacility, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PhotoGetPhotosResponseV2 photoGetPhotosResponseV2, Map<Z, Long> map) {
        if ((photoGetPhotosResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoGetPhotosResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoGetPhotosResponseV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoGetPhotosResponseV2.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoGetPhotosResponseV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoGetPhotosResponseV2, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<PhotoImageV2> photos = photoGetPhotosResponseV2.getPhotos();
        if (photos == null || photos.size() != osList.Y()) {
            osList.K();
            if (photos != null) {
                for (PhotoImageV2 photoImageV2 : photos) {
                    Long lValueOf = map.get(photoImageV2);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.An(m, photoImageV2, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = photos.size();
            for (int i = 0; i < size; i++) {
                PhotoImageV2 photoImageV3 = photos.get(i);
                Long lValueOf2 = map.get(photoImageV3);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.An(m, photoImageV3, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<PhotoFacility> facilities = photoGetPhotosResponseV2.getFacilities();
        if (facilities == null || facilities.size() != osList2.Y()) {
            osList2.K();
            if (facilities != null) {
                for (PhotoFacility photoFacility : facilities) {
                    Long lValueOf3 = map.get(photoFacility);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.jn(m, photoFacility, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = facilities.size();
            for (int i2 = 0; i2 < size2; i2++) {
                PhotoFacility photoFacility2 = facilities.get(i2);
                Long lValueOf4 = map.get(photoFacility2);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.jn(m, photoFacility2, map));
                }
                osList2.V(i2, lValueOf4.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoGetPhotosResponseV2.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoGetPhotosResponseV2.class);
        while (it.hasNext()) {
            PhotoGetPhotosResponseV2 photoGetPhotosResponseV2 = (PhotoGetPhotosResponseV2) it.next();
            if (!map.containsKey(photoGetPhotosResponseV2)) {
                if ((photoGetPhotosResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoGetPhotosResponseV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoGetPhotosResponseV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoGetPhotosResponseV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoGetPhotosResponseV2, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<PhotoImageV2> photos = photoGetPhotosResponseV2.getPhotos();
                if (photos == null || photos.size() != osList.Y()) {
                    osList.K();
                    if (photos != null) {
                        for (PhotoImageV2 photoImageV2 : photos) {
                            Long lValueOf = map.get(photoImageV2);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.An(m, photoImageV2, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = photos.size();
                    for (int i = 0; i < size; i++) {
                        PhotoImageV2 photoImageV3 = photos.get(i);
                        Long lValueOf2 = map.get(photoImageV3);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy.An(m, photoImageV3, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<PhotoFacility> facilities = photoGetPhotosResponseV2.getFacilities();
                if (facilities == null || facilities.size() != osList2.Y()) {
                    osList2.K();
                    if (facilities != null) {
                        for (PhotoFacility photoFacility : facilities) {
                            Long lValueOf3 = map.get(photoFacility);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.jn(m, photoFacility, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = facilities.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        PhotoFacility photoFacility2 = facilities.get(i2);
                        Long lValueOf4 = map.get(photoFacility2);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy.jn(m, photoFacility2, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoGetPhotosResponseV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetphotosresponsev2realmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetphotosresponsev2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetPhotosResponseV2, io.realm.Q0
    public void F4(W<PhotoFacility> w) {
        int i = 0;
        if (this.d.g()) {
            if (!this.d.c() || this.d.d().contains("facilities")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.d.e();
                W<PhotoFacility> w2 = new W<>();
                for (PhotoFacility photoFacility : w) {
                    if (photoFacility == null || AbstractC1490c0.Wm(photoFacility)) {
                        w2.add(photoFacility);
                    } else {
                        w2.add((PhotoFacility) m.Z0(photoFacility, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.d.e().i();
        OsList osListG = this.d.f().G(this.c.f);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (PhotoFacility) w.get(i);
                this.d.b(z);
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
            Z z2 = (PhotoFacility) w.get(i);
            this.d.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<PhotoGetPhotosResponseV2> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetPhotosResponseV2, io.realm.Q0
    /* JADX INFO: renamed from: hh */
    public W<PhotoImageV2> getPhotos() {
        this.d.e().i();
        W<PhotoImageV2> w = this.e;
        if (w != null) {
            return w;
        }
        W<PhotoImageV2> w2 = new W<>(PhotoImageV2.class, this.d.f().G(this.c.e), this.d.e());
        this.e = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetPhotosResponseV2, io.realm.Q0
    public void ie(W<PhotoImageV2> w) {
        int i = 0;
        if (this.d.g()) {
            if (!this.d.c() || this.d.d().contains("photos")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.d.e();
                W<PhotoImageV2> w2 = new W<>();
                for (PhotoImageV2 photoImageV2 : w) {
                    if (photoImageV2 == null || AbstractC1490c0.Wm(photoImageV2)) {
                        w2.add(photoImageV2);
                    } else {
                        w2.add((PhotoImageV2) m.Z0(photoImageV2, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.d.e().i();
        OsList osListG = this.d.f().G(this.c.e);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (PhotoImageV2) w.get(i);
                this.d.b(z);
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
            Z z2 = (PhotoImageV2) w.get(i);
            this.d.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetPhotosResponseV2, io.realm.Q0
    /* JADX INFO: renamed from: s5 */
    public W<PhotoFacility> getFacilities() {
        this.d.e().i();
        W<PhotoFacility> w = this.f;
        if (w != null) {
            return w;
        }
        W<PhotoFacility> w2 = new W<>(PhotoFacility.class, this.d.f().G(this.c.f), this.d.e());
        this.f = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
