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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy extends PhotoOrderCheckoutAuthorizeResponse implements io.realm.internal.o, U0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35163e = Ln();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f35164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private J<PhotoOrderCheckoutAuthorizeResponse> f35165d;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35166e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35167f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoOrderCheckoutAuthorizeResponse");
            this.f35166e = a("orderNumber", "orderNumber", osObjectSchemaInfoB);
            this.f35167f = a("orderDateTime", "orderDateTime", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35166e = aVar.f35166e;
            aVar2.f35167f = aVar.f35167f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy() {
        this.f35165d.k();
    }

    public static PhotoOrderCheckoutAuthorizeResponse Hn(M m10, a aVar, PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(photoOrderCheckoutAuthorizeResponse);
        if (oVar != null) {
            return (PhotoOrderCheckoutAuthorizeResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PhotoOrderCheckoutAuthorizeResponse.class), set);
        osObjectBuilder.n1(aVar.f35166e, photoOrderCheckoutAuthorizeResponse.getOrderNumber());
        osObjectBuilder.d1(aVar.f35167f, photoOrderCheckoutAuthorizeResponse.getOrderDateTime());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutauthorizeresponserealmproxyRn = Rn(m10, osObjectBuilder.o1());
        map.put(photoOrderCheckoutAuthorizeResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutauthorizeresponserealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutauthorizeresponserealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderCheckoutAuthorizeResponse In(M m10, a aVar, PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((photoOrderCheckoutAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderCheckoutAuthorizeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutAuthorizeResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return photoOrderCheckoutAuthorizeResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(photoOrderCheckoutAuthorizeResponse);
        return z11 != null ? (PhotoOrderCheckoutAuthorizeResponse) z11 : Hn(m10, aVar, photoOrderCheckoutAuthorizeResponse, z10, map, set);
    }

    public static a Jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderCheckoutAuthorizeResponse Kn(PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse2;
        if (i10 > i11 || photoOrderCheckoutAuthorizeResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoOrderCheckoutAuthorizeResponse);
        if (aVar == null) {
            photoOrderCheckoutAuthorizeResponse2 = new PhotoOrderCheckoutAuthorizeResponse();
            map.put(photoOrderCheckoutAuthorizeResponse, new io.realm.internal.o.a<>(i10, photoOrderCheckoutAuthorizeResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PhotoOrderCheckoutAuthorizeResponse) aVar.f34853b;
            }
            PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse3 = (PhotoOrderCheckoutAuthorizeResponse) aVar.f34853b;
            aVar.f34852a = i10;
            photoOrderCheckoutAuthorizeResponse2 = photoOrderCheckoutAuthorizeResponse3;
        }
        photoOrderCheckoutAuthorizeResponse2.b3(photoOrderCheckoutAuthorizeResponse.getOrderNumber());
        photoOrderCheckoutAuthorizeResponse2.D3(photoOrderCheckoutAuthorizeResponse.getOrderDateTime());
        return photoOrderCheckoutAuthorizeResponse2;
    }

    private static OsObjectSchemaInfo Ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoOrderCheckoutAuthorizeResponse", false, 2, 0);
        bVar.b("", "orderNumber", RealmFieldType.STRING, false, false, false);
        bVar.b("", "orderDateTime", RealmFieldType.DATE, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Mn() {
        return f35163e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Nn(M m10, PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse, Map<Z, Long> map) {
        if ((photoOrderCheckoutAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderCheckoutAuthorizeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutAuthorizeResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoOrderCheckoutAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoOrderCheckoutAuthorizeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderCheckoutAuthorizeResponse, Long.valueOf(jCreateRow));
        String orderNumber = photoOrderCheckoutAuthorizeResponse.getOrderNumber();
        if (orderNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f35166e, jCreateRow, orderNumber, false);
        }
        Date orderDateTime = photoOrderCheckoutAuthorizeResponse.getOrderDateTime();
        if (orderDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35167f, jCreateRow, orderDateTime.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void On(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoOrderCheckoutAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoOrderCheckoutAuthorizeResponse.class);
        while (it.hasNext()) {
            PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse = (PhotoOrderCheckoutAuthorizeResponse) it.next();
            if (!map.containsKey(photoOrderCheckoutAuthorizeResponse)) {
                if ((photoOrderCheckoutAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderCheckoutAuthorizeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutAuthorizeResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoOrderCheckoutAuthorizeResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderCheckoutAuthorizeResponse, Long.valueOf(jCreateRow));
                String orderNumber = photoOrderCheckoutAuthorizeResponse.getOrderNumber();
                if (orderNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f35166e, jCreateRow, orderNumber, false);
                }
                Date orderDateTime = photoOrderCheckoutAuthorizeResponse.getOrderDateTime();
                if (orderDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35167f, jCreateRow, orderDateTime.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse, Map<Z, Long> map) {
        if ((photoOrderCheckoutAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderCheckoutAuthorizeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutAuthorizeResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoOrderCheckoutAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoOrderCheckoutAuthorizeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderCheckoutAuthorizeResponse, Long.valueOf(jCreateRow));
        String orderNumber = photoOrderCheckoutAuthorizeResponse.getOrderNumber();
        if (orderNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f35166e, jCreateRow, orderNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35166e, jCreateRow, false);
        }
        Date orderDateTime = photoOrderCheckoutAuthorizeResponse.getOrderDateTime();
        if (orderDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35167f, jCreateRow, orderDateTime.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35167f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoOrderCheckoutAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoOrderCheckoutAuthorizeResponse.class);
        while (it.hasNext()) {
            PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse = (PhotoOrderCheckoutAuthorizeResponse) it.next();
            if (!map.containsKey(photoOrderCheckoutAuthorizeResponse)) {
                if ((photoOrderCheckoutAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderCheckoutAuthorizeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderCheckoutAuthorizeResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoOrderCheckoutAuthorizeResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderCheckoutAuthorizeResponse, Long.valueOf(jCreateRow));
                String orderNumber = photoOrderCheckoutAuthorizeResponse.getOrderNumber();
                if (orderNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f35166e, jCreateRow, orderNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35166e, jCreateRow, false);
                }
                Date orderDateTime = photoOrderCheckoutAuthorizeResponse.getOrderDateTime();
                if (orderDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35167f, jCreateRow, orderDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35167f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy Rn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PhotoOrderCheckoutAuthorizeResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutauthorizeresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutAuthorizeResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoordercheckoutauthorizeresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse, io.realm.U0
    /* JADX INFO: renamed from: A3 */
    public String getOrderNumber() {
        this.f35165d.e().i();
        return this.f35165d.f().O(this.f35164c.f35166e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse, io.realm.U0
    public void D3(Date date) {
        if (!this.f35165d.g()) {
            this.f35165d.e().i();
            if (date == null) {
                this.f35165d.f().n(this.f35164c.f35167f);
                return;
            } else {
                this.f35165d.f().t(this.f35164c.f35167f, date);
                return;
            }
        }
        if (this.f35165d.c()) {
            io.realm.internal.q qVarF = this.f35165d.f();
            if (date == null) {
                qVarF.b().N(this.f35164c.f35167f, qVarF.S(), true);
            } else {
                qVarF.b().J(this.f35164c.f35167f, qVarF.S(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse, io.realm.U0
    /* JADX INFO: renamed from: F3 */
    public Date getOrderDateTime() {
        this.f35165d.e().i();
        if (this.f35165d.f().k(this.f35164c.f35167f)) {
            return null;
        }
        return this.f35165d.f().H(this.f35164c.f35167f);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35165d;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse, io.realm.U0
    public void b3(String str) {
        if (!this.f35165d.g()) {
            this.f35165d.e().i();
            if (str == null) {
                this.f35165d.f().n(this.f35164c.f35166e);
                return;
            } else {
                this.f35165d.f().a(this.f35164c.f35166e, str);
                return;
            }
        }
        if (this.f35165d.c()) {
            io.realm.internal.q qVarF = this.f35165d.f();
            if (str == null) {
                qVarF.b().N(this.f35164c.f35166e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35164c.f35166e, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35165d != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35164c = (a) dVar.c();
        J<PhotoOrderCheckoutAuthorizeResponse> j10 = new J<>(this);
        this.f35165d = j10;
        j10.m(dVar.e());
        this.f35165d.n(dVar.f());
        this.f35165d.j(dVar.b());
        this.f35165d.l(dVar.d());
    }
}
