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
import jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy extends PhotoFacility implements io.realm.internal.o, Y2 {
    private static final OsObjectSchemaInfo h = fn();
    private a f;
    private J<PhotoFacility> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoFacility");
            this.e = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
            this.h = a("thumbnail", "thumbnail", osObjectSchemaInfoB);
            this.i = a("facilityImage", "facilityImage", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy() {
        this.g.k();
    }

    public static PhotoFacility bn(M m, a aVar, PhotoFacility photoFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoFacility);
        if (oVar != null) {
            return (PhotoFacility) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoFacility.class), set);
        osObjectBuilder.n1(aVar.e, photoFacility.getFacilityCode());
        osObjectBuilder.n1(aVar.f, photoFacility.getName());
        osObjectBuilder.n1(aVar.g, photoFacility.getParkTypeValue());
        osObjectBuilder.n1(aVar.h, photoFacility.getThumbnail());
        osObjectBuilder.n1(aVar.i, photoFacility.getFacilityImage());
        jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photofacilityrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(photoFacility, jp_tokyodisneyresort_portalapp_domain_data_photofacilityrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_photofacilityrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoFacility cn(M m, a aVar, PhotoFacility photoFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoFacility;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoFacility;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoFacility);
        return z2 != null ? (PhotoFacility) z2 : bn(m, aVar, photoFacility, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoFacility en(PhotoFacility photoFacility, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoFacility photoFacility2;
        if (i > i2 || photoFacility == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoFacility);
        if (aVar == null) {
            photoFacility2 = new PhotoFacility();
            map.put(photoFacility, new io.realm.internal.o.a<>(i, photoFacility2));
        } else {
            if (i >= aVar.a) {
                return (PhotoFacility) aVar.b;
            }
            PhotoFacility photoFacility3 = (PhotoFacility) aVar.b;
            aVar.a = i;
            photoFacility2 = photoFacility3;
        }
        photoFacility2.g(photoFacility.getFacilityCode());
        photoFacility2.b(photoFacility.getName());
        photoFacility2.l(photoFacility.getParkTypeValue());
        photoFacility2.S(photoFacility.getThumbnail());
        photoFacility2.Zi(photoFacility.getFacilityImage());
        return photoFacility2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoFacility", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "facilityCode", realmFieldType, false, false, true);
        bVar.b("", "name", realmFieldType, false, false, true);
        bVar.b("", "parkTypeValue", realmFieldType, false, false, true);
        bVar.b("", "thumbnail", realmFieldType, false, false, false);
        bVar.b("", "facilityImage", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, PhotoFacility photoFacility, Map<Z, Long> map) {
        if ((photoFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoFacility, Long.valueOf(jCreateRow));
        String facilityCode = photoFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
        }
        String name = photoFacility.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        }
        String parkTypeValue = photoFacility.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, parkTypeValue, false);
        }
        String thumbnail = photoFacility.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, thumbnail, false);
        }
        String facilityImage = photoFacility.getFacilityImage();
        if (facilityImage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, facilityImage, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoFacility.class);
        while (it.hasNext()) {
            PhotoFacility photoFacility = (PhotoFacility) it.next();
            if (!map.containsKey(photoFacility)) {
                if ((photoFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoFacility, Long.valueOf(jCreateRow));
                String facilityCode = photoFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
                }
                String name = photoFacility.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                }
                String parkTypeValue = photoFacility.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, parkTypeValue, false);
                }
                String thumbnail = photoFacility.getThumbnail();
                if (thumbnail != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, thumbnail, false);
                }
                String facilityImage = photoFacility.getFacilityImage();
                if (facilityImage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, facilityImage, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PhotoFacility photoFacility, Map<Z, Long> map) {
        if ((photoFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoFacility, Long.valueOf(jCreateRow));
        String facilityCode = photoFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String name = photoFacility.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String parkTypeValue = photoFacility.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String thumbnail = photoFacility.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, thumbnail, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String facilityImage = photoFacility.getFacilityImage();
        if (facilityImage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, facilityImage, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoFacility.class);
        while (it.hasNext()) {
            PhotoFacility photoFacility = (PhotoFacility) it.next();
            if (!map.containsKey(photoFacility)) {
                if ((photoFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoFacility, Long.valueOf(jCreateRow));
                String facilityCode = photoFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String name = photoFacility.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String parkTypeValue = photoFacility.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String thumbnail = photoFacility.getThumbnail();
                if (thumbnail != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, thumbnail, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String facilityImage = photoFacility.getFacilityImage();
                if (facilityImage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, facilityImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoFacility.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photofacilityrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoFacilityRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photofacilityrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<PhotoFacility> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility, io.realm.Y2
    /* JADX INFO: renamed from: O */
    public String getThumbnail() {
        this.g.e().i();
        return this.g.f().O(this.f.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility, io.realm.Y2
    public void S(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.h);
                return;
            } else {
                this.g.f().a(this.f.h, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility, io.realm.Y2
    public void Zi(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.i);
                return;
            } else {
                this.g.f().a(this.f.i, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility, io.realm.Y2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility, io.realm.Y2
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility, io.realm.Y2
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.g.e().i();
        return this.g.f().O(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility, io.realm.Y2
    public void g(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.g.f().a(this.f.e, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.f.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility, io.realm.Y2
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.g.e().i();
        return this.g.f().O(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility, io.realm.Y2
    public void l(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.g.f().a(this.f.g, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.f.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility, io.realm.Y2
    /* JADX INFO: renamed from: vi */
    public String getFacilityImage() {
        this.g.e().i();
        return this.g.f().O(this.f.i);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }
}
