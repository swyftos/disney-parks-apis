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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy extends PhotoOrderCheckoutResponse implements io.realm.internal.o, V0 {
    private static final OsObjectSchemaInfo i = jn();
    private a g;
    private J<PhotoOrderCheckoutResponse> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoOrderCheckoutResponse");
            this.e = a("orderNumber", "orderNumber", osObjectSchemaInfoB);
            this.f = a("orderDateTime", "orderDateTime", osObjectSchemaInfoB);
            this.g = a("paymentResult", "paymentResult", osObjectSchemaInfoB);
            this.h = a("cvsResponse", "cvsResponse", osObjectSchemaInfoB);
            this.i = a("atmResponse", "atmResponse", osObjectSchemaInfoB);
            this.j = a("yamatoDeferredResponse", "yamatoDeferredResponse", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy() {
        this.h.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0070  */
    /* JADX WARN: Code duplicated, block: B:19:0x0078  */
    /* JADX WARN: Code duplicated, block: B:20:0x007c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0096  */
    /* JADX WARN: Code duplicated, block: B:24:0x009a  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
    public static PhotoOrderCheckoutResponse fn(M m, a aVar, PhotoOrderCheckoutResponse photoOrderCheckoutResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        PhotoCvsResponse cvsResponse;
        PhotoCvsResponse photoCvsResponse;
        PhotoAtmResponse atmResponse;
        PhotoAtmResponse photoAtmResponse;
        PhotoYamatoResponse yamatoDeferredResponse;
        PhotoYamatoResponse photoYamatoResponse;
        io.realm.internal.o oVar = map.get(photoOrderCheckoutResponse);
        if (oVar != null) {
            return (PhotoOrderCheckoutResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoOrderCheckoutResponse.class), set);
        osObjectBuilder.n1(aVar.e, photoOrderCheckoutResponse.getOrderNumber());
        osObjectBuilder.d1(aVar.f, photoOrderCheckoutResponse.getOrderDateTime());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn = pn(m, osObjectBuilder.o1());
        map.put(photoOrderCheckoutResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn);
        PhotoPaymentResult paymentResult = photoOrderCheckoutResponse.getPaymentResult();
        if (paymentResult != null) {
            PhotoPaymentResult photoPaymentResult = (PhotoPaymentResult) map.get(paymentResult);
            if (photoPaymentResult != null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.Vf(photoPaymentResult);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.Vf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.a) m.Y().h(PhotoPaymentResult.class), paymentResult, z2, map3, set2));
                map2 = map3;
            }
            cvsResponse = photoOrderCheckoutResponse.getCvsResponse();
            if (cvsResponse == null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.ad(null);
            } else {
                photoCvsResponse = (PhotoCvsResponse) map2.get(cvsResponse);
                if (photoCvsResponse != null) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.ad(photoCvsResponse);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.ad(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.a) m2.Y().h(PhotoCvsResponse.class), cvsResponse, z2, map2, set2));
                }
            }
            atmResponse = photoOrderCheckoutResponse.getAtmResponse();
            if (atmResponse == null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.im(null);
            } else {
                photoAtmResponse = (PhotoAtmResponse) map2.get(atmResponse);
                if (photoAtmResponse != null) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.im(photoAtmResponse);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.im(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.a) m2.Y().h(PhotoAtmResponse.class), atmResponse, z2, map2, set2));
                }
            }
            yamatoDeferredResponse = photoOrderCheckoutResponse.getYamatoDeferredResponse();
            if (yamatoDeferredResponse == null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.Ta(null);
                return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn;
            }
            photoYamatoResponse = (PhotoYamatoResponse) map2.get(yamatoDeferredResponse);
            if (photoYamatoResponse != null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.Ta(photoYamatoResponse);
                return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn;
            }
            jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.Ta(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.a) m2.Y().h(PhotoYamatoResponse.class), yamatoDeferredResponse, z2, map2, set2));
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.Vf(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        cvsResponse = photoOrderCheckoutResponse.getCvsResponse();
        if (cvsResponse == null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.ad(null);
        } else {
            photoCvsResponse = (PhotoCvsResponse) map2.get(cvsResponse);
            if (photoCvsResponse != null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.ad(photoCvsResponse);
            } else {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.ad(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.a) m2.Y().h(PhotoCvsResponse.class), cvsResponse, z2, map2, set2));
            }
        }
        atmResponse = photoOrderCheckoutResponse.getAtmResponse();
        if (atmResponse == null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.im(null);
        } else {
            photoAtmResponse = (PhotoAtmResponse) map2.get(atmResponse);
            if (photoAtmResponse != null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.im(photoAtmResponse);
            } else {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.im(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.a) m2.Y().h(PhotoAtmResponse.class), atmResponse, z2, map2, set2));
            }
        }
        yamatoDeferredResponse = photoOrderCheckoutResponse.getYamatoDeferredResponse();
        if (yamatoDeferredResponse == null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.Ta(null);
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn;
        }
        photoYamatoResponse = (PhotoYamatoResponse) map2.get(yamatoDeferredResponse);
        if (photoYamatoResponse != null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.Ta(photoYamatoResponse);
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn.Ta(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.a) m2.Y().h(PhotoYamatoResponse.class), yamatoDeferredResponse, z2, map2, set2));
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderCheckoutResponse gn(M m, a aVar, PhotoOrderCheckoutResponse photoOrderCheckoutResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoOrderCheckoutResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderCheckoutResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoOrderCheckoutResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoOrderCheckoutResponse);
        return z2 != null ? (PhotoOrderCheckoutResponse) z2 : fn(m, aVar, photoOrderCheckoutResponse, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderCheckoutResponse in(PhotoOrderCheckoutResponse photoOrderCheckoutResponse, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoOrderCheckoutResponse photoOrderCheckoutResponse2;
        if (i2 > i3 || photoOrderCheckoutResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoOrderCheckoutResponse);
        if (aVar == null) {
            photoOrderCheckoutResponse2 = new PhotoOrderCheckoutResponse();
            map.put(photoOrderCheckoutResponse, new io.realm.internal.o.a<>(i2, photoOrderCheckoutResponse2));
        } else {
            if (i2 >= aVar.a) {
                return (PhotoOrderCheckoutResponse) aVar.b;
            }
            PhotoOrderCheckoutResponse photoOrderCheckoutResponse3 = (PhotoOrderCheckoutResponse) aVar.b;
            aVar.a = i2;
            photoOrderCheckoutResponse2 = photoOrderCheckoutResponse3;
        }
        photoOrderCheckoutResponse2.b3(photoOrderCheckoutResponse.getOrderNumber());
        photoOrderCheckoutResponse2.D3(photoOrderCheckoutResponse.getOrderDateTime());
        int i4 = i2 + 1;
        photoOrderCheckoutResponse2.Vf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.fn(photoOrderCheckoutResponse.getPaymentResult(), i4, i3, map));
        photoOrderCheckoutResponse2.ad(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.fn(photoOrderCheckoutResponse.getCvsResponse(), i4, i3, map));
        photoOrderCheckoutResponse2.im(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.gn(photoOrderCheckoutResponse.getAtmResponse(), i4, i3, map));
        photoOrderCheckoutResponse2.Ta(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.fn(photoOrderCheckoutResponse.getYamatoDeferredResponse(), i4, i3, map));
        return photoOrderCheckoutResponse2;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoOrderCheckoutResponse", false, 6, 0);
        bVar.b("", "orderNumber", RealmFieldType.STRING, false, false, false);
        bVar.b("", "orderDateTime", RealmFieldType.DATE, false, false, false);
        RealmFieldType realmFieldType = RealmFieldType.OBJECT;
        bVar.a("", "paymentResult", realmFieldType, "PhotoPaymentResult");
        bVar.a("", "cvsResponse", realmFieldType, "PhotoCvsResponse");
        bVar.a("", "atmResponse", realmFieldType, "PhotoAtmResponse");
        bVar.a("", "yamatoDeferredResponse", realmFieldType, "PhotoYamatoResponse");
        return bVar.d();
    }

    public static OsObjectSchemaInfo kn() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, PhotoOrderCheckoutResponse photoOrderCheckoutResponse, Map<Z, Long> map) {
        if ((photoOrderCheckoutResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderCheckoutResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderCheckoutResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderCheckoutResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderCheckoutResponse, Long.valueOf(jCreateRow));
        String orderNumber = photoOrderCheckoutResponse.getOrderNumber();
        if (orderNumber != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderNumber, false);
        }
        Date orderDateTime = photoOrderCheckoutResponse.getOrderDateTime();
        if (orderDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, orderDateTime.getTime(), false);
        }
        PhotoPaymentResult paymentResult = photoOrderCheckoutResponse.getPaymentResult();
        if (paymentResult != null) {
            Long lValueOf = map.get(paymentResult);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.in(m, paymentResult, map));
            }
            Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf.longValue(), false);
        }
        PhotoCvsResponse cvsResponse = photoOrderCheckoutResponse.getCvsResponse();
        if (cvsResponse != null) {
            Long lValueOf2 = map.get(cvsResponse);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.in(m, cvsResponse, map));
            }
            Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf2.longValue(), false);
        }
        PhotoAtmResponse atmResponse = photoOrderCheckoutResponse.getAtmResponse();
        if (atmResponse != null) {
            Long lValueOf3 = map.get(atmResponse);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.jn(m, atmResponse, map));
            }
            Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf3.longValue(), false);
        }
        PhotoYamatoResponse yamatoDeferredResponse = photoOrderCheckoutResponse.getYamatoDeferredResponse();
        if (yamatoDeferredResponse != null) {
            Long lValueOf4 = map.get(yamatoDeferredResponse);
            if (lValueOf4 == null) {
                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.in(m, yamatoDeferredResponse, map));
            }
            Table.nativeSetLink(nativePtr, aVar.j, jCreateRow, lValueOf4.longValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderCheckoutResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderCheckoutResponse.class);
        while (it.hasNext()) {
            PhotoOrderCheckoutResponse photoOrderCheckoutResponse = (PhotoOrderCheckoutResponse) it.next();
            if (!map.containsKey(photoOrderCheckoutResponse)) {
                if ((photoOrderCheckoutResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderCheckoutResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderCheckoutResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderCheckoutResponse, Long.valueOf(jCreateRow));
                String orderNumber = photoOrderCheckoutResponse.getOrderNumber();
                if (orderNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderNumber, false);
                }
                Date orderDateTime = photoOrderCheckoutResponse.getOrderDateTime();
                if (orderDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, orderDateTime.getTime(), false);
                }
                PhotoPaymentResult paymentResult = photoOrderCheckoutResponse.getPaymentResult();
                if (paymentResult != null) {
                    Long lValueOf = map.get(paymentResult);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.in(m, paymentResult, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf.longValue(), false);
                }
                PhotoCvsResponse cvsResponse = photoOrderCheckoutResponse.getCvsResponse();
                if (cvsResponse != null) {
                    Long lValueOf2 = map.get(cvsResponse);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.in(m, cvsResponse, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf2.longValue(), false);
                }
                PhotoAtmResponse atmResponse = photoOrderCheckoutResponse.getAtmResponse();
                if (atmResponse != null) {
                    Long lValueOf3 = map.get(atmResponse);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.jn(m, atmResponse, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf3.longValue(), false);
                }
                PhotoYamatoResponse yamatoDeferredResponse = photoOrderCheckoutResponse.getYamatoDeferredResponse();
                if (yamatoDeferredResponse != null) {
                    Long lValueOf4 = map.get(yamatoDeferredResponse);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.in(m, yamatoDeferredResponse, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.j, jCreateRow, lValueOf4.longValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, PhotoOrderCheckoutResponse photoOrderCheckoutResponse, Map<Z, Long> map) {
        if ((photoOrderCheckoutResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderCheckoutResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderCheckoutResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderCheckoutResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderCheckoutResponse, Long.valueOf(jCreateRow));
        String orderNumber = photoOrderCheckoutResponse.getOrderNumber();
        if (orderNumber != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date orderDateTime = photoOrderCheckoutResponse.getOrderDateTime();
        if (orderDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, orderDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        PhotoPaymentResult paymentResult = photoOrderCheckoutResponse.getPaymentResult();
        if (paymentResult != null) {
            Long lValueOf = map.get(paymentResult);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.kn(m, paymentResult, map));
            }
            Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.g, jCreateRow);
        }
        PhotoCvsResponse cvsResponse = photoOrderCheckoutResponse.getCvsResponse();
        if (cvsResponse != null) {
            Long lValueOf2 = map.get(cvsResponse);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.kn(m, cvsResponse, map));
            }
            Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf2.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.h, jCreateRow);
        }
        PhotoAtmResponse atmResponse = photoOrderCheckoutResponse.getAtmResponse();
        if (atmResponse != null) {
            Long lValueOf3 = map.get(atmResponse);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.ln(m, atmResponse, map));
            }
            Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf3.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.i, jCreateRow);
        }
        PhotoYamatoResponse yamatoDeferredResponse = photoOrderCheckoutResponse.getYamatoDeferredResponse();
        if (yamatoDeferredResponse == null) {
            Table.nativeNullifyLink(nativePtr, aVar.j, jCreateRow);
            return jCreateRow;
        }
        Long lValueOf4 = map.get(yamatoDeferredResponse);
        if (lValueOf4 == null) {
            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.kn(m, yamatoDeferredResponse, map));
        }
        Table.nativeSetLink(nativePtr, aVar.j, jCreateRow, lValueOf4.longValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderCheckoutResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderCheckoutResponse.class);
        while (it.hasNext()) {
            PhotoOrderCheckoutResponse photoOrderCheckoutResponse = (PhotoOrderCheckoutResponse) it.next();
            if (!map.containsKey(photoOrderCheckoutResponse)) {
                if ((photoOrderCheckoutResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderCheckoutResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderCheckoutResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderCheckoutResponse, Long.valueOf(jCreateRow));
                String orderNumber = photoOrderCheckoutResponse.getOrderNumber();
                if (orderNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date orderDateTime = photoOrderCheckoutResponse.getOrderDateTime();
                if (orderDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, orderDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                PhotoPaymentResult paymentResult = photoOrderCheckoutResponse.getPaymentResult();
                if (paymentResult != null) {
                    Long lValueOf = map.get(paymentResult);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy.kn(m, paymentResult, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.g, jCreateRow);
                }
                PhotoCvsResponse cvsResponse = photoOrderCheckoutResponse.getCvsResponse();
                if (cvsResponse != null) {
                    Long lValueOf2 = map.get(cvsResponse);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy.kn(m, cvsResponse, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf2.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.h, jCreateRow);
                }
                PhotoAtmResponse atmResponse = photoOrderCheckoutResponse.getAtmResponse();
                if (atmResponse != null) {
                    Long lValueOf3 = map.get(atmResponse);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy.ln(m, atmResponse, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf3.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.i, jCreateRow);
                }
                PhotoYamatoResponse yamatoDeferredResponse = photoOrderCheckoutResponse.getYamatoDeferredResponse();
                if (yamatoDeferredResponse != null) {
                    Long lValueOf4 = map.get(yamatoDeferredResponse);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy.kn(m, yamatoDeferredResponse, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.j, jCreateRow, lValueOf4.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.j, jCreateRow);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoOrderCheckoutResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse, io.realm.V0
    /* JADX INFO: renamed from: A3 */
    public String getOrderNumber() {
        this.h.e().i();
        return this.h.f().O(this.g.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse, io.realm.V0
    public void D3(Date date) {
        if (!this.h.g()) {
            this.h.e().i();
            if (date == null) {
                this.h.f().n(this.g.f);
                return;
            } else {
                this.h.f().t(this.g.f, date);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (date == null) {
                qVarF.b().N(this.g.f, qVarF.T(), true);
            } else {
                qVarF.b().J(this.g.f, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse, io.realm.V0
    /* JADX INFO: renamed from: F3 */
    public Date getOrderDateTime() {
        this.h.e().i();
        if (this.h.f().k(this.g.f)) {
            return null;
        }
        return this.h.f().H(this.g.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse, io.realm.V0
    /* JADX INFO: renamed from: Ha */
    public PhotoYamatoResponse getYamatoDeferredResponse() {
        this.h.e().i();
        if (this.h.f().N(this.g.j)) {
            return null;
        }
        return (PhotoYamatoResponse) this.h.e().Q(PhotoYamatoResponse.class, this.h.f().q(this.g.j), false, Collections.EMPTY_LIST);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<PhotoOrderCheckoutResponse> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse, io.realm.V0
    /* JADX INFO: renamed from: Oi */
    public PhotoAtmResponse getAtmResponse() {
        this.h.e().i();
        if (this.h.f().N(this.g.i)) {
            return null;
        }
        return (PhotoAtmResponse) this.h.e().Q(PhotoAtmResponse.class, this.h.f().q(this.g.i), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse, io.realm.V0
    public void Ta(PhotoYamatoResponse photoYamatoResponse) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.h.e();
        if (!this.h.g()) {
            this.h.e().i();
            if (photoYamatoResponse == 0) {
                this.h.f().J(this.g.j);
                return;
            } else {
                this.h.b(photoYamatoResponse);
                this.h.f().i(this.g.j, ((io.realm.internal.o) photoYamatoResponse).wd().f().T());
                return;
            }
        }
        if (this.h.c()) {
            if (this.h.d().contains("yamatoDeferredResponse")) {
                abstractC1490c0 = photoYamatoResponse;
                return;
            }
            if (photoYamatoResponse != 0) {
                boolean zWm = AbstractC1490c0.Wm(photoYamatoResponse);
                abstractC1490c0 = photoYamatoResponse;
                if (!zWm) {
                    abstractC1490c0 = (PhotoYamatoResponse) m.Z0(photoYamatoResponse, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.h.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.g.j);
            } else {
                this.h.b(abstractC1490c0);
                qVarF.b().L(this.g.j, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse, io.realm.V0
    public void Vf(PhotoPaymentResult photoPaymentResult) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.h.e();
        if (!this.h.g()) {
            this.h.e().i();
            if (photoPaymentResult == 0) {
                this.h.f().J(this.g.g);
                return;
            } else {
                this.h.b(photoPaymentResult);
                this.h.f().i(this.g.g, ((io.realm.internal.o) photoPaymentResult).wd().f().T());
                return;
            }
        }
        if (this.h.c()) {
            if (this.h.d().contains("paymentResult")) {
                abstractC1490c0 = photoPaymentResult;
                return;
            }
            if (photoPaymentResult != 0) {
                boolean zWm = AbstractC1490c0.Wm(photoPaymentResult);
                abstractC1490c0 = photoPaymentResult;
                if (!zWm) {
                    abstractC1490c0 = (PhotoPaymentResult) m.Z0(photoPaymentResult, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.h.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.g.g);
            } else {
                this.h.b(abstractC1490c0);
                qVarF.b().L(this.g.g, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse, io.realm.V0
    /* JADX INFO: renamed from: Ya */
    public PhotoCvsResponse getCvsResponse() {
        this.h.e().i();
        if (this.h.f().N(this.g.h)) {
            return null;
        }
        return (PhotoCvsResponse) this.h.e().Q(PhotoCvsResponse.class, this.h.f().q(this.g.h), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse, io.realm.V0
    public void ad(PhotoCvsResponse photoCvsResponse) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.h.e();
        if (!this.h.g()) {
            this.h.e().i();
            if (photoCvsResponse == 0) {
                this.h.f().J(this.g.h);
                return;
            } else {
                this.h.b(photoCvsResponse);
                this.h.f().i(this.g.h, ((io.realm.internal.o) photoCvsResponse).wd().f().T());
                return;
            }
        }
        if (this.h.c()) {
            if (this.h.d().contains("cvsResponse")) {
                abstractC1490c0 = photoCvsResponse;
                return;
            }
            if (photoCvsResponse != 0) {
                boolean zWm = AbstractC1490c0.Wm(photoCvsResponse);
                abstractC1490c0 = photoCvsResponse;
                if (!zWm) {
                    abstractC1490c0 = (PhotoCvsResponse) m.Z0(photoCvsResponse, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.h.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.g.h);
            } else {
                this.h.b(abstractC1490c0);
                qVarF.b().L(this.g.h, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse, io.realm.V0
    public void b3(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.e);
                return;
            } else {
                this.h.f().a(this.g.e, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse, io.realm.V0
    /* JADX INFO: renamed from: ba */
    public PhotoPaymentResult getPaymentResult() {
        this.h.e().i();
        if (this.h.f().N(this.g.g)) {
            return null;
        }
        return (PhotoPaymentResult) this.h.e().Q(PhotoPaymentResult.class, this.h.f().q(this.g.g), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse, io.realm.V0
    public void im(PhotoAtmResponse photoAtmResponse) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.h.e();
        if (!this.h.g()) {
            this.h.e().i();
            if (photoAtmResponse == 0) {
                this.h.f().J(this.g.i);
                return;
            } else {
                this.h.b(photoAtmResponse);
                this.h.f().i(this.g.i, ((io.realm.internal.o) photoAtmResponse).wd().f().T());
                return;
            }
        }
        if (this.h.c()) {
            if (this.h.d().contains("atmResponse")) {
                abstractC1490c0 = photoAtmResponse;
                return;
            }
            if (photoAtmResponse != 0) {
                boolean zWm = AbstractC1490c0.Wm(photoAtmResponse);
                abstractC1490c0 = photoAtmResponse;
                if (!zWm) {
                    abstractC1490c0 = (PhotoAtmResponse) m.Z0(photoAtmResponse, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.h.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.g.i);
            } else {
                this.h.b(abstractC1490c0);
                qVarF.b().L(this.g.i, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }
}
