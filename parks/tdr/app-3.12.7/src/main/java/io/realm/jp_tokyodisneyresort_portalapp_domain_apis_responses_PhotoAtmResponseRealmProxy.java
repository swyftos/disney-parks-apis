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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy extends PhotoAtmResponse implements io.realm.internal.o, N0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35116g = Nn();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f35117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private J<PhotoAtmResponse> f35118f;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35119e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35120f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35121g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35122h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoAtmResponse");
            this.f35119e = a("shunoKikanNumber", "shunoKikanNumber", osObjectSchemaInfoB);
            this.f35120f = a("customerNumber", "customerNumber", osObjectSchemaInfoB);
            this.f35121g = a("confirmNumber", "confirmNumber", osObjectSchemaInfoB);
            this.f35122h = a("payLimit", "payLimit", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35119e = aVar.f35119e;
            aVar2.f35120f = aVar.f35120f;
            aVar2.f35121g = aVar.f35121g;
            aVar2.f35122h = aVar.f35122h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy() {
        this.f35118f.k();
    }

    public static PhotoAtmResponse Jn(M m10, a aVar, PhotoAtmResponse photoAtmResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(photoAtmResponse);
        if (oVar != null) {
            return (PhotoAtmResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PhotoAtmResponse.class), set);
        osObjectBuilder.n1(aVar.f35119e, photoAtmResponse.getShunoKikanNumber());
        osObjectBuilder.n1(aVar.f35120f, photoAtmResponse.getCustomerNumber());
        osObjectBuilder.n1(aVar.f35121g, photoAtmResponse.getConfirmNumber());
        osObjectBuilder.d1(aVar.f35122h, photoAtmResponse.getPayLimit());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoatmresponserealmproxyTn = Tn(m10, osObjectBuilder.o1());
        map.put(photoAtmResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoatmresponserealmproxyTn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoatmresponserealmproxyTn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoAtmResponse Kn(M m10, a aVar, PhotoAtmResponse photoAtmResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((photoAtmResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoAtmResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoAtmResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return photoAtmResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(photoAtmResponse);
        return z11 != null ? (PhotoAtmResponse) z11 : Jn(m10, aVar, photoAtmResponse, z10, map, set);
    }

    public static a Ln(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoAtmResponse Mn(PhotoAtmResponse photoAtmResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoAtmResponse photoAtmResponse2;
        if (i10 > i11 || photoAtmResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoAtmResponse);
        if (aVar == null) {
            photoAtmResponse2 = new PhotoAtmResponse();
            map.put(photoAtmResponse, new io.realm.internal.o.a<>(i10, photoAtmResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PhotoAtmResponse) aVar.f34853b;
            }
            PhotoAtmResponse photoAtmResponse3 = (PhotoAtmResponse) aVar.f34853b;
            aVar.f34852a = i10;
            photoAtmResponse2 = photoAtmResponse3;
        }
        photoAtmResponse2.wg(photoAtmResponse.getShunoKikanNumber());
        photoAtmResponse2.dc(photoAtmResponse.getCustomerNumber());
        photoAtmResponse2.Ih(photoAtmResponse.getConfirmNumber());
        photoAtmResponse2.l5(photoAtmResponse.getPayLimit());
        return photoAtmResponse2;
    }

    private static OsObjectSchemaInfo Nn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoAtmResponse", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "shunoKikanNumber", realmFieldType, false, false, false);
        bVar.b("", "customerNumber", realmFieldType, false, false, false);
        bVar.b("", "confirmNumber", realmFieldType, false, false, false);
        bVar.b("", "payLimit", RealmFieldType.DATE, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo On() {
        return f35116g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, PhotoAtmResponse photoAtmResponse, Map<Z, Long> map) {
        if ((photoAtmResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoAtmResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoAtmResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoAtmResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoAtmResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoAtmResponse, Long.valueOf(jCreateRow));
        String shunoKikanNumber = photoAtmResponse.getShunoKikanNumber();
        if (shunoKikanNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f35119e, jCreateRow, shunoKikanNumber, false);
        }
        String customerNumber = photoAtmResponse.getCustomerNumber();
        if (customerNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f35120f, jCreateRow, customerNumber, false);
        }
        String confirmNumber = photoAtmResponse.getConfirmNumber();
        if (confirmNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f35121g, jCreateRow, confirmNumber, false);
        }
        Date payLimit = photoAtmResponse.getPayLimit();
        if (payLimit != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35122h, jCreateRow, payLimit.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoAtmResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoAtmResponse.class);
        while (it.hasNext()) {
            PhotoAtmResponse photoAtmResponse = (PhotoAtmResponse) it.next();
            if (!map.containsKey(photoAtmResponse)) {
                if ((photoAtmResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoAtmResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoAtmResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoAtmResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoAtmResponse, Long.valueOf(jCreateRow));
                String shunoKikanNumber = photoAtmResponse.getShunoKikanNumber();
                if (shunoKikanNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f35119e, jCreateRow, shunoKikanNumber, false);
                }
                String customerNumber = photoAtmResponse.getCustomerNumber();
                if (customerNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f35120f, jCreateRow, customerNumber, false);
                }
                String confirmNumber = photoAtmResponse.getConfirmNumber();
                if (confirmNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f35121g, jCreateRow, confirmNumber, false);
                }
                Date payLimit = photoAtmResponse.getPayLimit();
                if (payLimit != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35122h, jCreateRow, payLimit.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Rn(M m10, PhotoAtmResponse photoAtmResponse, Map<Z, Long> map) {
        if ((photoAtmResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoAtmResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoAtmResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoAtmResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoAtmResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoAtmResponse, Long.valueOf(jCreateRow));
        String shunoKikanNumber = photoAtmResponse.getShunoKikanNumber();
        if (shunoKikanNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f35119e, jCreateRow, shunoKikanNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35119e, jCreateRow, false);
        }
        String customerNumber = photoAtmResponse.getCustomerNumber();
        if (customerNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f35120f, jCreateRow, customerNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35120f, jCreateRow, false);
        }
        String confirmNumber = photoAtmResponse.getConfirmNumber();
        if (confirmNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f35121g, jCreateRow, confirmNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35121g, jCreateRow, false);
        }
        Date payLimit = photoAtmResponse.getPayLimit();
        if (payLimit != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35122h, jCreateRow, payLimit.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35122h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Sn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoAtmResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoAtmResponse.class);
        while (it.hasNext()) {
            PhotoAtmResponse photoAtmResponse = (PhotoAtmResponse) it.next();
            if (!map.containsKey(photoAtmResponse)) {
                if ((photoAtmResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoAtmResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoAtmResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoAtmResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoAtmResponse, Long.valueOf(jCreateRow));
                String shunoKikanNumber = photoAtmResponse.getShunoKikanNumber();
                if (shunoKikanNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f35119e, jCreateRow, shunoKikanNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35119e, jCreateRow, false);
                }
                String customerNumber = photoAtmResponse.getCustomerNumber();
                if (customerNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f35120f, jCreateRow, customerNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35120f, jCreateRow, false);
                }
                String confirmNumber = photoAtmResponse.getConfirmNumber();
                if (confirmNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f35121g, jCreateRow, confirmNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35121g, jCreateRow, false);
                }
                Date payLimit = photoAtmResponse.getPayLimit();
                if (payLimit != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35122h, jCreateRow, payLimit.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35122h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy Tn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PhotoAtmResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoatmresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoatmresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    public void Ih(String str) {
        if (!this.f35118f.g()) {
            this.f35118f.e().i();
            if (str == null) {
                this.f35118f.f().n(this.f35117e.f35121g);
                return;
            } else {
                this.f35118f.f().a(this.f35117e.f35121g, str);
                return;
            }
        }
        if (this.f35118f.c()) {
            io.realm.internal.q qVarF = this.f35118f.f();
            if (str == null) {
                qVarF.b().N(this.f35117e.f35121g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35117e.f35121g, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35118f;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    /* JADX INFO: renamed from: Kk */
    public String getCustomerNumber() {
        this.f35118f.e().i();
        return this.f35118f.f().O(this.f35117e.f35120f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    /* JADX INFO: renamed from: Xa */
    public String getConfirmNumber() {
        this.f35118f.e().i();
        return this.f35118f.f().O(this.f35117e.f35121g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    public void dc(String str) {
        if (!this.f35118f.g()) {
            this.f35118f.e().i();
            if (str == null) {
                this.f35118f.f().n(this.f35117e.f35120f);
                return;
            } else {
                this.f35118f.f().a(this.f35117e.f35120f, str);
                return;
            }
        }
        if (this.f35118f.c()) {
            io.realm.internal.q qVarF = this.f35118f.f();
            if (str == null) {
                qVarF.b().N(this.f35117e.f35120f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35117e.f35120f, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    /* JADX INFO: renamed from: h9 */
    public String getShunoKikanNumber() {
        this.f35118f.e().i();
        return this.f35118f.f().O(this.f35117e.f35119e);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35118f != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35117e = (a) dVar.c();
        J<PhotoAtmResponse> j10 = new J<>(this);
        this.f35118f = j10;
        j10.m(dVar.e());
        this.f35118f.n(dVar.f());
        this.f35118f.j(dVar.b());
        this.f35118f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    public void l5(Date date) {
        if (!this.f35118f.g()) {
            this.f35118f.e().i();
            if (date == null) {
                this.f35118f.f().n(this.f35117e.f35122h);
                return;
            } else {
                this.f35118f.f().t(this.f35117e.f35122h, date);
                return;
            }
        }
        if (this.f35118f.c()) {
            io.realm.internal.q qVarF = this.f35118f.f();
            if (date == null) {
                qVarF.b().N(this.f35117e.f35122h, qVarF.S(), true);
            } else {
                qVarF.b().J(this.f35117e.f35122h, qVarF.S(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    public void wg(String str) {
        if (!this.f35118f.g()) {
            this.f35118f.e().i();
            if (str == null) {
                this.f35118f.f().n(this.f35117e.f35119e);
                return;
            } else {
                this.f35118f.f().a(this.f35117e.f35119e, str);
                return;
            }
        }
        if (this.f35118f.c()) {
            io.realm.internal.q qVarF = this.f35118f.f();
            if (str == null) {
                qVarF.b().N(this.f35117e.f35119e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35117e.f35119e, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    /* JADX INFO: renamed from: y4 */
    public Date getPayLimit() {
        this.f35118f.e().i();
        if (this.f35118f.f().k(this.f35117e.f35122h)) {
            return null;
        }
        return this.f35118f.f().H(this.f35117e.f35122h);
    }
}
