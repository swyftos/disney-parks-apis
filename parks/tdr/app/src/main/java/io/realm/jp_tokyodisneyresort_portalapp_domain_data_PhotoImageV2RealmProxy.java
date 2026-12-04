package io.realm;

import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy extends PhotoImageV2 implements io.realm.internal.o, InterfaceC1487b3 {
    private static final OsObjectSchemaInfo v = wn();
    private a t;
    private J<PhotoImageV2> u;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;
        long m;
        long n;
        long o;
        long p;
        long q;
        long r;
        long s;
        long t;
        long u;
        long v;
        long w;

        a(OsSchemaInfo osSchemaInfo) {
            super(19);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoImageV2");
            this.e = a("photoId", "photoId", osObjectSchemaInfoB);
            this.f = a("imageUrl", "imageUrl", osObjectSchemaInfoB);
            this.g = a("imageWithoutWaterMarkUrl", "imageWithoutWaterMarkUrl", osObjectSchemaInfoB);
            this.h = a("previewVideoUrl", "previewVideoUrl", osObjectSchemaInfoB);
            this.i = a("width", "width", osObjectSchemaInfoB);
            this.j = a("height", "height", osObjectSchemaInfoB);
            this.k = a("shootingDateTime", "shootingDateTime", osObjectSchemaInfoB);
            this.l = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.m = a("boughtDownLoad", "boughtDownLoad", osObjectSchemaInfoB);
            this.n = a("boughtCd", "boughtCd", osObjectSchemaInfoB);
            this.o = a("downloadUniqueId", "downloadUniqueId", osObjectSchemaInfoB);
            this.p = a("downloadImageUrl", "downloadImageUrl", osObjectSchemaInfoB);
            this.q = a("downloadOrderDateTime", "downloadOrderDateTime", osObjectSchemaInfoB);
            this.r = a("ridePhotoNumber", "ridePhotoNumber", osObjectSchemaInfoB);
            this.s = a("expiration", "expiration", osObjectSchemaInfoB);
            this.t = a("downloadExpiration", "downloadExpiration", osObjectSchemaInfoB);
            this.u = a("expirationDate", "expirationDate", osObjectSchemaInfoB);
            this.v = a("downloadExpirationDate", "downloadExpirationDate", osObjectSchemaInfoB);
            this.w = a("cancelRidePhotoLink", "cancelRidePhotoLink", osObjectSchemaInfoB);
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
            aVar2.k = aVar.k;
            aVar2.l = aVar.l;
            aVar2.m = aVar.m;
            aVar2.n = aVar.n;
            aVar2.o = aVar.o;
            aVar2.p = aVar.p;
            aVar2.q = aVar.q;
            aVar2.r = aVar.r;
            aVar2.s = aVar.s;
            aVar2.t = aVar.t;
            aVar2.u = aVar.u;
            aVar2.v = aVar.v;
            aVar2.w = aVar.w;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy() {
        this.u.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long An(M m, PhotoImageV2 photoImageV2, Map<Z, Long> map) {
        if ((photoImageV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoImageV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoImageV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoImageV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoImageV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoImageV2, Long.valueOf(jCreateRow));
        String photoId = photoImageV2.getPhotoId();
        if (photoId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String imageUrl = photoImageV2.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, imageUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String imageWithoutWaterMarkUrl = photoImageV2.getImageWithoutWaterMarkUrl();
        if (imageWithoutWaterMarkUrl != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, imageWithoutWaterMarkUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String previewVideoUrl = photoImageV2.getPreviewVideoUrl();
        if (previewVideoUrl != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, previewVideoUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, photoImageV2.getWidth(), false);
        Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, photoImageV2.getHeight(), false);
        Date shootingDateTime = photoImageV2.getShootingDateTime();
        if (shootingDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, shootingDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String facilityCode = photoImageV2.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        }
        Boolean boughtDownLoad = photoImageV2.getBoughtDownLoad();
        if (boughtDownLoad != null) {
            Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, boughtDownLoad.booleanValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
        }
        Boolean boughtCd = photoImageV2.getBoughtCd();
        if (boughtCd != null) {
            Table.nativeSetBoolean(nativePtr, aVar.n, jCreateRow, boughtCd.booleanValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.n, jCreateRow, false);
        }
        String downloadUniqueId = photoImageV2.getDownloadUniqueId();
        if (downloadUniqueId != null) {
            Table.nativeSetString(nativePtr, aVar.o, jCreateRow, downloadUniqueId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.o, jCreateRow, false);
        }
        String downloadImageUrl = photoImageV2.getDownloadImageUrl();
        if (downloadImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.p, jCreateRow, downloadImageUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.p, jCreateRow, false);
        }
        Date downloadOrderDateTime = photoImageV2.getDownloadOrderDateTime();
        if (downloadOrderDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.q, jCreateRow, downloadOrderDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.q, jCreateRow, false);
        }
        String ridePhotoNumber = photoImageV2.getRidePhotoNumber();
        if (ridePhotoNumber != null) {
            Table.nativeSetString(nativePtr, aVar.r, jCreateRow, ridePhotoNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.r, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.s, jCreateRow, photoImageV2.getExpiration(), false);
        Boolean downloadExpiration = photoImageV2.getDownloadExpiration();
        if (downloadExpiration != null) {
            Table.nativeSetBoolean(nativePtr, aVar.t, jCreateRow, downloadExpiration.booleanValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.t, jCreateRow, false);
        }
        Date expirationDate = photoImageV2.getExpirationDate();
        if (expirationDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.u, jCreateRow, expirationDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.u, jCreateRow, false);
        }
        Date downloadExpirationDate = photoImageV2.getDownloadExpirationDate();
        if (downloadExpirationDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.v, jCreateRow, downloadExpirationDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.v, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.w, jCreateRow, photoImageV2.getCancelRidePhotoLink(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Bn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoImageV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoImageV2.class);
        while (it.hasNext()) {
            PhotoImageV2 photoImageV2 = (PhotoImageV2) it.next();
            if (!map.containsKey(photoImageV2)) {
                if ((photoImageV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoImageV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoImageV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoImageV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoImageV2, Long.valueOf(jCreateRow));
                String photoId = photoImageV2.getPhotoId();
                if (photoId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String imageUrl = photoImageV2.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, imageUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String imageWithoutWaterMarkUrl = photoImageV2.getImageWithoutWaterMarkUrl();
                if (imageWithoutWaterMarkUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, imageWithoutWaterMarkUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String previewVideoUrl = photoImageV2.getPreviewVideoUrl();
                if (previewVideoUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, previewVideoUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, photoImageV2.getWidth(), false);
                Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, photoImageV2.getHeight(), false);
                Date shootingDateTime = photoImageV2.getShootingDateTime();
                if (shootingDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, shootingDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                String facilityCode = photoImageV2.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
                Boolean boughtDownLoad = photoImageV2.getBoughtDownLoad();
                if (boughtDownLoad != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, boughtDownLoad.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
                }
                Boolean boughtCd = photoImageV2.getBoughtCd();
                if (boughtCd != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.n, jCreateRow, boughtCd.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.n, jCreateRow, false);
                }
                String downloadUniqueId = photoImageV2.getDownloadUniqueId();
                if (downloadUniqueId != null) {
                    Table.nativeSetString(nativePtr, aVar.o, jCreateRow, downloadUniqueId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.o, jCreateRow, false);
                }
                String downloadImageUrl = photoImageV2.getDownloadImageUrl();
                if (downloadImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jCreateRow, downloadImageUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.p, jCreateRow, false);
                }
                Date downloadOrderDateTime = photoImageV2.getDownloadOrderDateTime();
                if (downloadOrderDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.q, jCreateRow, downloadOrderDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.q, jCreateRow, false);
                }
                String ridePhotoNumber = photoImageV2.getRidePhotoNumber();
                if (ridePhotoNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jCreateRow, ridePhotoNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.r, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.s, jCreateRow, photoImageV2.getExpiration(), false);
                Boolean downloadExpiration = photoImageV2.getDownloadExpiration();
                if (downloadExpiration != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.t, jCreateRow, downloadExpiration.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.t, jCreateRow, false);
                }
                Date expirationDate = photoImageV2.getExpirationDate();
                if (expirationDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.u, jCreateRow, expirationDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.u, jCreateRow, false);
                }
                Date downloadExpirationDate = photoImageV2.getDownloadExpirationDate();
                if (downloadExpirationDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.v, jCreateRow, downloadExpirationDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.v, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.w, jCreateRow, photoImageV2.getCancelRidePhotoLink(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy Cn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoImageV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_photoimagev2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photoimagev2realmproxy;
    }

    public static PhotoImageV2 sn(M m, a aVar, PhotoImageV2 photoImageV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoImageV2);
        if (oVar != null) {
            return (PhotoImageV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoImageV2.class), set);
        osObjectBuilder.n1(aVar.e, photoImageV2.getPhotoId());
        osObjectBuilder.n1(aVar.f, photoImageV2.getImageUrl());
        osObjectBuilder.n1(aVar.g, photoImageV2.getImageWithoutWaterMarkUrl());
        osObjectBuilder.n1(aVar.h, photoImageV2.getPreviewVideoUrl());
        osObjectBuilder.h1(aVar.i, Integer.valueOf(photoImageV2.getWidth()));
        osObjectBuilder.h1(aVar.j, Integer.valueOf(photoImageV2.getHeight()));
        osObjectBuilder.d1(aVar.k, photoImageV2.getShootingDateTime());
        osObjectBuilder.n1(aVar.l, photoImageV2.getFacilityCode());
        osObjectBuilder.b1(aVar.m, photoImageV2.getBoughtDownLoad());
        osObjectBuilder.b1(aVar.n, photoImageV2.getBoughtCd());
        osObjectBuilder.n1(aVar.o, photoImageV2.getDownloadUniqueId());
        osObjectBuilder.n1(aVar.p, photoImageV2.getDownloadImageUrl());
        osObjectBuilder.d1(aVar.q, photoImageV2.getDownloadOrderDateTime());
        osObjectBuilder.n1(aVar.r, photoImageV2.getRidePhotoNumber());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(photoImageV2.getExpiration()));
        osObjectBuilder.b1(aVar.t, photoImageV2.getDownloadExpiration());
        osObjectBuilder.d1(aVar.u, photoImageV2.getExpirationDate());
        osObjectBuilder.d1(aVar.v, photoImageV2.getDownloadExpirationDate());
        osObjectBuilder.b1(aVar.w, Boolean.valueOf(photoImageV2.getCancelRidePhotoLink()));
        jp_tokyodisneyresort_portalapp_domain_data_PhotoImageV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_photoimagev2realmproxyCn = Cn(m, osObjectBuilder.o1());
        map.put(photoImageV2, jp_tokyodisneyresort_portalapp_domain_data_photoimagev2realmproxyCn);
        return jp_tokyodisneyresort_portalapp_domain_data_photoimagev2realmproxyCn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoImageV2 tn(M m, a aVar, PhotoImageV2 photoImageV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoImageV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoImageV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoImageV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoImageV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoImageV2);
        return z2 != null ? (PhotoImageV2) z2 : sn(m, aVar, photoImageV2, z, map, set);
    }

    public static a un(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoImageV2 vn(PhotoImageV2 photoImageV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoImageV2 photoImageV3;
        if (i > i2 || photoImageV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoImageV2);
        if (aVar == null) {
            photoImageV3 = new PhotoImageV2();
            map.put(photoImageV2, new io.realm.internal.o.a<>(i, photoImageV3));
        } else {
            if (i >= aVar.a) {
                return (PhotoImageV2) aVar.b;
            }
            PhotoImageV2 photoImageV4 = (PhotoImageV2) aVar.b;
            aVar.a = i;
            photoImageV3 = photoImageV4;
        }
        photoImageV3.Va(photoImageV2.getPhotoId());
        photoImageV3.K0(photoImageV2.getImageUrl());
        photoImageV3.Of(photoImageV2.getImageWithoutWaterMarkUrl());
        photoImageV3.Qb(photoImageV2.getPreviewVideoUrl());
        photoImageV3.bj(photoImageV2.getWidth());
        photoImageV3.Tk(photoImageV2.getHeight());
        photoImageV3.d7(photoImageV2.getShootingDateTime());
        photoImageV3.g(photoImageV2.getFacilityCode());
        photoImageV3.Ol(photoImageV2.getBoughtDownLoad());
        photoImageV3.gd(photoImageV2.getBoughtCd());
        photoImageV3.r7(photoImageV2.getDownloadUniqueId());
        photoImageV3.M7(photoImageV2.getDownloadImageUrl());
        photoImageV3.Sl(photoImageV2.getDownloadOrderDateTime());
        photoImageV3.lh(photoImageV2.getRidePhotoNumber());
        photoImageV3.hm(photoImageV2.getExpiration());
        photoImageV3.z5(photoImageV2.getDownloadExpiration());
        photoImageV3.O3(photoImageV2.getExpirationDate());
        photoImageV3.zc(photoImageV2.getDownloadExpirationDate());
        photoImageV3.Qh(photoImageV2.getCancelRidePhotoLink());
        return photoImageV3;
    }

    private static OsObjectSchemaInfo wn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoImageV2", false, 19, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "photoId", realmFieldType, false, false, false);
        bVar.b("", "imageUrl", realmFieldType, false, false, true);
        bVar.b("", "imageWithoutWaterMarkUrl", realmFieldType, false, false, false);
        bVar.b("", "previewVideoUrl", realmFieldType, false, false, false);
        RealmFieldType realmFieldType2 = RealmFieldType.INTEGER;
        bVar.b("", "width", realmFieldType2, false, false, true);
        bVar.b("", "height", realmFieldType2, false, false, true);
        RealmFieldType realmFieldType3 = RealmFieldType.DATE;
        bVar.b("", "shootingDateTime", realmFieldType3, false, false, true);
        bVar.b("", "facilityCode", realmFieldType, false, false, true);
        RealmFieldType realmFieldType4 = RealmFieldType.BOOLEAN;
        bVar.b("", "boughtDownLoad", realmFieldType4, false, false, false);
        bVar.b("", "boughtCd", realmFieldType4, false, false, false);
        bVar.b("", "downloadUniqueId", realmFieldType, false, false, false);
        bVar.b("", "downloadImageUrl", realmFieldType, false, false, false);
        bVar.b("", "downloadOrderDateTime", realmFieldType3, false, false, false);
        bVar.b("", "ridePhotoNumber", realmFieldType, false, false, false);
        bVar.b("", "expiration", realmFieldType4, false, false, true);
        bVar.b("", "downloadExpiration", realmFieldType4, false, false, false);
        bVar.b("", "expirationDate", realmFieldType3, false, false, true);
        bVar.b("", "downloadExpirationDate", realmFieldType3, false, false, false);
        bVar.b("", "cancelRidePhotoLink", realmFieldType4, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo xn() {
        return v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long yn(M m, PhotoImageV2 photoImageV2, Map<Z, Long> map) {
        if ((photoImageV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoImageV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoImageV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoImageV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoImageV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoImageV2, Long.valueOf(jCreateRow));
        String photoId = photoImageV2.getPhotoId();
        if (photoId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoId, false);
        }
        String imageUrl = photoImageV2.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, imageUrl, false);
        }
        String imageWithoutWaterMarkUrl = photoImageV2.getImageWithoutWaterMarkUrl();
        if (imageWithoutWaterMarkUrl != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, imageWithoutWaterMarkUrl, false);
        }
        String previewVideoUrl = photoImageV2.getPreviewVideoUrl();
        if (previewVideoUrl != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, previewVideoUrl, false);
        }
        Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, photoImageV2.getWidth(), false);
        Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, photoImageV2.getHeight(), false);
        Date shootingDateTime = photoImageV2.getShootingDateTime();
        if (shootingDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, shootingDateTime.getTime(), false);
        }
        String facilityCode = photoImageV2.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, facilityCode, false);
        }
        Boolean boughtDownLoad = photoImageV2.getBoughtDownLoad();
        if (boughtDownLoad != null) {
            Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, boughtDownLoad.booleanValue(), false);
        }
        Boolean boughtCd = photoImageV2.getBoughtCd();
        if (boughtCd != null) {
            Table.nativeSetBoolean(nativePtr, aVar.n, jCreateRow, boughtCd.booleanValue(), false);
        }
        String downloadUniqueId = photoImageV2.getDownloadUniqueId();
        if (downloadUniqueId != null) {
            Table.nativeSetString(nativePtr, aVar.o, jCreateRow, downloadUniqueId, false);
        }
        String downloadImageUrl = photoImageV2.getDownloadImageUrl();
        if (downloadImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.p, jCreateRow, downloadImageUrl, false);
        }
        Date downloadOrderDateTime = photoImageV2.getDownloadOrderDateTime();
        if (downloadOrderDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.q, jCreateRow, downloadOrderDateTime.getTime(), false);
        }
        String ridePhotoNumber = photoImageV2.getRidePhotoNumber();
        if (ridePhotoNumber != null) {
            Table.nativeSetString(nativePtr, aVar.r, jCreateRow, ridePhotoNumber, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.s, jCreateRow, photoImageV2.getExpiration(), false);
        Boolean downloadExpiration = photoImageV2.getDownloadExpiration();
        if (downloadExpiration != null) {
            Table.nativeSetBoolean(nativePtr, aVar.t, jCreateRow, downloadExpiration.booleanValue(), false);
        }
        Date expirationDate = photoImageV2.getExpirationDate();
        if (expirationDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.u, jCreateRow, expirationDate.getTime(), false);
        }
        Date downloadExpirationDate = photoImageV2.getDownloadExpirationDate();
        if (downloadExpirationDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.v, jCreateRow, downloadExpirationDate.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.w, jCreateRow, photoImageV2.getCancelRidePhotoLink(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void zn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoImageV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoImageV2.class);
        while (it.hasNext()) {
            PhotoImageV2 photoImageV2 = (PhotoImageV2) it.next();
            if (!map.containsKey(photoImageV2)) {
                if ((photoImageV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoImageV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoImageV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoImageV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoImageV2, Long.valueOf(jCreateRow));
                String photoId = photoImageV2.getPhotoId();
                if (photoId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoId, false);
                }
                String imageUrl = photoImageV2.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, imageUrl, false);
                }
                String imageWithoutWaterMarkUrl = photoImageV2.getImageWithoutWaterMarkUrl();
                if (imageWithoutWaterMarkUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, imageWithoutWaterMarkUrl, false);
                }
                String previewVideoUrl = photoImageV2.getPreviewVideoUrl();
                if (previewVideoUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, previewVideoUrl, false);
                }
                Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, photoImageV2.getWidth(), false);
                Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, photoImageV2.getHeight(), false);
                Date shootingDateTime = photoImageV2.getShootingDateTime();
                if (shootingDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, shootingDateTime.getTime(), false);
                }
                String facilityCode = photoImageV2.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, facilityCode, false);
                }
                Boolean boughtDownLoad = photoImageV2.getBoughtDownLoad();
                if (boughtDownLoad != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, boughtDownLoad.booleanValue(), false);
                }
                Boolean boughtCd = photoImageV2.getBoughtCd();
                if (boughtCd != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.n, jCreateRow, boughtCd.booleanValue(), false);
                }
                String downloadUniqueId = photoImageV2.getDownloadUniqueId();
                if (downloadUniqueId != null) {
                    Table.nativeSetString(nativePtr, aVar.o, jCreateRow, downloadUniqueId, false);
                }
                String downloadImageUrl = photoImageV2.getDownloadImageUrl();
                if (downloadImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jCreateRow, downloadImageUrl, false);
                }
                Date downloadOrderDateTime = photoImageV2.getDownloadOrderDateTime();
                if (downloadOrderDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.q, jCreateRow, downloadOrderDateTime.getTime(), false);
                }
                String ridePhotoNumber = photoImageV2.getRidePhotoNumber();
                if (ridePhotoNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jCreateRow, ridePhotoNumber, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.s, jCreateRow, photoImageV2.getExpiration(), false);
                Boolean downloadExpiration = photoImageV2.getDownloadExpiration();
                if (downloadExpiration != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.t, jCreateRow, downloadExpiration.booleanValue(), false);
                }
                Date expirationDate = photoImageV2.getExpirationDate();
                if (expirationDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.u, jCreateRow, expirationDate.getTime(), false);
                }
                Date downloadExpirationDate = photoImageV2.getDownloadExpirationDate();
                if (downloadExpirationDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.v, jCreateRow, downloadExpirationDate.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.w, jCreateRow, photoImageV2.getCancelRidePhotoLink(), false);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: A0 */
    public String getImageUrl() {
        this.u.e().i();
        return this.u.f().O(this.t.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: B8 */
    public int getHeight() {
        this.u.e().i();
        return (int) this.u.f().E(this.t.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: I8 */
    public Date getShootingDateTime() {
        this.u.e().i();
        return this.u.f().H(this.t.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void K0(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'imageUrl' to null.");
            }
            this.u.f().a(this.t.f, str);
            return;
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'imageUrl' to null.");
            }
            qVarF.b().O(this.t.f, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.u != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.t = (a) dVar.c();
        J<PhotoImageV2> j = new J<>(this);
        this.u = j;
        j.m(dVar.e());
        this.u.n(dVar.f());
        this.u.j(dVar.b());
        this.u.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void M7(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.p);
                return;
            } else {
                this.u.f().a(this.t.p, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: N3 */
    public Date getExpirationDate() {
        this.u.e().i();
        return this.u.f().H(this.t.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void O3(Date date) {
        if (!this.u.g()) {
            this.u.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'expirationDate' to null.");
            }
            this.u.f().t(this.t.u, date);
            return;
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'expirationDate' to null.");
            }
            qVarF.b().J(this.t.u, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void Of(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.g);
                return;
            } else {
                this.u.f().a(this.t.g, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void Ol(Boolean bool) {
        if (!this.u.g()) {
            this.u.e().i();
            if (bool == null) {
                this.u.f().n(this.t.m);
                return;
            } else {
                this.u.f().x(this.t.m, bool.booleanValue());
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (bool == null) {
                qVarF.b().N(this.t.m, qVarF.T(), true);
            } else {
                qVarF.b().I(this.t.m, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: P6 */
    public boolean getExpiration() {
        this.u.e().i();
        return this.u.f().D(this.t.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: Pf */
    public String getDownloadImageUrl() {
        this.u.e().i();
        return this.u.f().O(this.t.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void Qb(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.h);
                return;
            } else {
                this.u.f().a(this.t.h, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: Qc */
    public String getPreviewVideoUrl() {
        this.u.e().i();
        return this.u.f().O(this.t.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void Qh(boolean z) {
        if (!this.u.g()) {
            this.u.e().i();
            this.u.f().x(this.t.w, z);
        } else if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            qVarF.b().I(this.t.w, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void Sl(Date date) {
        if (!this.u.g()) {
            this.u.e().i();
            if (date == null) {
                this.u.f().n(this.t.q);
                return;
            } else {
                this.u.f().t(this.t.q, date);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (date == null) {
                qVarF.b().N(this.t.q, qVarF.T(), true);
            } else {
                qVarF.b().J(this.t.q, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void Tk(int i) {
        if (!this.u.g()) {
            this.u.e().i();
            this.u.f().j(this.t.j, i);
        } else if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            qVarF.b().M(this.t.j, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: Tl */
    public Boolean getBoughtDownLoad() {
        this.u.e().i();
        if (this.u.f().k(this.t.m)) {
            return null;
        }
        return Boolean.valueOf(this.u.f().D(this.t.m));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: Uk */
    public Boolean getBoughtCd() {
        this.u.e().i();
        if (this.u.f().k(this.t.n)) {
            return null;
        }
        return Boolean.valueOf(this.u.f().D(this.t.n));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void Va(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.e);
                return;
            } else {
                this.u.f().a(this.t.e, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: Ve */
    public String getPhotoId() {
        this.u.e().i();
        return this.u.f().O(this.t.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: X7 */
    public String getRidePhotoNumber() {
        this.u.e().i();
        return this.u.f().O(this.t.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: X8 */
    public Date getDownloadExpirationDate() {
        this.u.e().i();
        if (this.u.f().k(this.t.v)) {
            return null;
        }
        return this.u.f().H(this.t.v);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void bj(int i) {
        if (!this.u.g()) {
            this.u.e().i();
            this.u.f().j(this.t.i, i);
        } else if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            qVarF.b().M(this.t.i, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: cf */
    public String getDownloadUniqueId() {
        this.u.e().i();
        return this.u.f().O(this.t.o);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void d7(Date date) {
        if (!this.u.g()) {
            this.u.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'shootingDateTime' to null.");
            }
            this.u.f().t(this.t.k, date);
            return;
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'shootingDateTime' to null.");
            }
            qVarF.b().J(this.t.k, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: di */
    public boolean getCancelRidePhotoLink() {
        this.u.e().i();
        return this.u.f().D(this.t.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: em */
    public String getImageWithoutWaterMarkUrl() {
        this.u.e().i();
        return this.u.f().O(this.t.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.u.e().i();
        return this.u.f().O(this.t.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void g(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.u.f().a(this.t.l, str);
            return;
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.t.l, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void gd(Boolean bool) {
        if (!this.u.g()) {
            this.u.e().i();
            if (bool == null) {
                this.u.f().n(this.t.n);
                return;
            } else {
                this.u.f().x(this.t.n, bool.booleanValue());
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (bool == null) {
                qVarF.b().N(this.t.n, qVarF.T(), true);
            } else {
                qVarF.b().I(this.t.n, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void hm(boolean z) {
        if (!this.u.g()) {
            this.u.e().i();
            this.u.f().x(this.t.s, z);
        } else if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            qVarF.b().I(this.t.s, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void lh(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.r);
                return;
            } else {
                this.u.f().a(this.t.r, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.r, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.r, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void r7(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.o);
                return;
            } else {
                this.u.f().a(this.t.o, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.o, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.o, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: v6 */
    public Boolean getDownloadExpiration() {
        this.u.e().i();
        if (this.u.f().k(this.t.t)) {
            return null;
        }
        return Boolean.valueOf(this.u.f().D(this.t.t));
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.u;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: yi */
    public int getWidth() {
        this.u.e().i();
        return (int) this.u.f().E(this.t.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    /* JADX INFO: renamed from: yl */
    public Date getDownloadOrderDateTime() {
        this.u.e().i();
        if (this.u.f().k(this.t.q)) {
            return null;
        }
        return this.u.f().H(this.t.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void z5(Boolean bool) {
        if (!this.u.g()) {
            this.u.e().i();
            if (bool == null) {
                this.u.f().n(this.t.t);
                return;
            } else {
                this.u.f().x(this.t.t, bool.booleanValue());
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (bool == null) {
                qVarF.b().N(this.t.t, qVarF.T(), true);
            } else {
                qVarF.b().I(this.t.t, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2, io.realm.InterfaceC1487b3
    public void zc(Date date) {
        if (!this.u.g()) {
            this.u.e().i();
            if (date == null) {
                this.u.f().n(this.t.v);
                return;
            } else {
                this.u.f().t(this.t.v, date);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (date == null) {
                qVarF.b().N(this.t.v, qVarF.T(), true);
            } else {
                qVarF.b().J(this.t.v, qVarF.T(), date, true);
            }
        }
    }
}
