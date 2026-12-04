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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy extends PhotoOrderCheckoutAuthorizeResponse implements io.realm.internal.o, U0 {
    private static final OsObjectSchemaInfo e = fn();
    private a c;
    private J<PhotoOrderCheckoutAuthorizeResponse> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoOrderCheckoutAuthorizeResponse");
            this.e = a("orderNumber", "orderNumber", osObjectSchemaInfoB);
            this.f = a("orderDateTime", "orderDateTime", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy() {
        this.d.k();
    }

    public static PhotoOrderCheckoutAuthorizeResponse bn(M m, a aVar, PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoOrderCheckoutAuthorizeResponse);
        if (oVar != null) {
            return (PhotoOrderCheckoutAuthorizeResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoOrderCheckoutAuthorizeResponse.class), set);
        osObjectBuilder.n1(aVar.e, photoOrderCheckoutAuthorizeResponse.getOrderNumber());
        osObjectBuilder.d1(aVar.f, photoOrderCheckoutAuthorizeResponse.getOrderDateTime());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutauthorizeresponserealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(photoOrderCheckoutAuthorizeResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutauthorizeresponserealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutauthorizeresponserealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderCheckoutAuthorizeResponse cn(M m, a aVar, PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoOrderCheckoutAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderCheckoutAuthorizeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutAuthorizeResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoOrderCheckoutAuthorizeResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoOrderCheckoutAuthorizeResponse);
        return z2 != null ? (PhotoOrderCheckoutAuthorizeResponse) z2 : bn(m, aVar, photoOrderCheckoutAuthorizeResponse, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderCheckoutAuthorizeResponse en(PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse2;
        if (i > i2 || photoOrderCheckoutAuthorizeResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoOrderCheckoutAuthorizeResponse);
        if (aVar == null) {
            photoOrderCheckoutAuthorizeResponse2 = new PhotoOrderCheckoutAuthorizeResponse();
            map.put(photoOrderCheckoutAuthorizeResponse, new io.realm.internal.o.a<>(i, photoOrderCheckoutAuthorizeResponse2));
        } else {
            if (i >= aVar.a) {
                return (PhotoOrderCheckoutAuthorizeResponse) aVar.b;
            }
            PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse3 = (PhotoOrderCheckoutAuthorizeResponse) aVar.b;
            aVar.a = i;
            photoOrderCheckoutAuthorizeResponse2 = photoOrderCheckoutAuthorizeResponse3;
        }
        photoOrderCheckoutAuthorizeResponse2.b3(photoOrderCheckoutAuthorizeResponse.getOrderNumber());
        photoOrderCheckoutAuthorizeResponse2.D3(photoOrderCheckoutAuthorizeResponse.getOrderDateTime());
        return photoOrderCheckoutAuthorizeResponse2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoOrderCheckoutAuthorizeResponse", false, 2, 0);
        bVar.b("", "orderNumber", RealmFieldType.STRING, false, false, false);
        bVar.b("", "orderDateTime", RealmFieldType.DATE, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse, Map<Z, Long> map) {
        if ((photoOrderCheckoutAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderCheckoutAuthorizeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutAuthorizeResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderCheckoutAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderCheckoutAuthorizeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderCheckoutAuthorizeResponse, Long.valueOf(jCreateRow));
        String orderNumber = photoOrderCheckoutAuthorizeResponse.getOrderNumber();
        if (orderNumber != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderNumber, false);
        }
        Date orderDateTime = photoOrderCheckoutAuthorizeResponse.getOrderDateTime();
        if (orderDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, orderDateTime.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderCheckoutAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderCheckoutAuthorizeResponse.class);
        while (it.hasNext()) {
            PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse = (PhotoOrderCheckoutAuthorizeResponse) it.next();
            if (!map.containsKey(photoOrderCheckoutAuthorizeResponse)) {
                if ((photoOrderCheckoutAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderCheckoutAuthorizeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutAuthorizeResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderCheckoutAuthorizeResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderCheckoutAuthorizeResponse, Long.valueOf(jCreateRow));
                String orderNumber = photoOrderCheckoutAuthorizeResponse.getOrderNumber();
                if (orderNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderNumber, false);
                }
                Date orderDateTime = photoOrderCheckoutAuthorizeResponse.getOrderDateTime();
                if (orderDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, orderDateTime.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse, Map<Z, Long> map) {
        if ((photoOrderCheckoutAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderCheckoutAuthorizeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutAuthorizeResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderCheckoutAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderCheckoutAuthorizeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderCheckoutAuthorizeResponse, Long.valueOf(jCreateRow));
        String orderNumber = photoOrderCheckoutAuthorizeResponse.getOrderNumber();
        if (orderNumber != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date orderDateTime = photoOrderCheckoutAuthorizeResponse.getOrderDateTime();
        if (orderDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, orderDateTime.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderCheckoutAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderCheckoutAuthorizeResponse.class);
        while (it.hasNext()) {
            PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse = (PhotoOrderCheckoutAuthorizeResponse) it.next();
            if (!map.containsKey(photoOrderCheckoutAuthorizeResponse)) {
                if ((photoOrderCheckoutAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderCheckoutAuthorizeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutAuthorizeResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderCheckoutAuthorizeResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderCheckoutAuthorizeResponse, Long.valueOf(jCreateRow));
                String orderNumber = photoOrderCheckoutAuthorizeResponse.getOrderNumber();
                if (orderNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date orderDateTime = photoOrderCheckoutAuthorizeResponse.getOrderDateTime();
                if (orderDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, orderDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoOrderCheckoutAuthorizeResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutauthorizeresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutauthorizeresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse, io.realm.U0
    /* JADX INFO: renamed from: A3 */
    public String getOrderNumber() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse, io.realm.U0
    public void D3(Date date) {
        if (!this.d.g()) {
            this.d.e().i();
            if (date == null) {
                this.d.f().n(this.c.f);
                return;
            } else {
                this.d.f().t(this.c.f, date);
                return;
            }
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (date == null) {
                qVarF.b().N(this.c.f, qVarF.T(), true);
            } else {
                qVarF.b().J(this.c.f, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse, io.realm.U0
    /* JADX INFO: renamed from: F3 */
    public Date getOrderDateTime() {
        this.d.e().i();
        if (this.d.f().k(this.c.f)) {
            return null;
        }
        return this.d.f().H(this.c.f);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<PhotoOrderCheckoutAuthorizeResponse> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse, io.realm.U0
    public void b3(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                this.d.f().n(this.c.e);
                return;
            } else {
                this.d.f().a(this.c.e, str);
                return;
            }
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                qVarF.b().N(this.c.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.c.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
