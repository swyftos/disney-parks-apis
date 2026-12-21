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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy extends PhotoAddressResponse implements io.realm.internal.o, M0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35108h = On();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f35109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private J<PhotoAddressResponse> f35110g;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35111e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35112f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35113g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35114h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f35115i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoAddressResponse");
            this.f35111e = a("postalCode", "postalCode", osObjectSchemaInfoB);
            this.f35112f = a("state", "state", osObjectSchemaInfoB);
            this.f35113g = a("city", "city", osObjectSchemaInfoB);
            this.f35114h = a("addressLine1", "addressLine1", osObjectSchemaInfoB);
            this.f35115i = a("addressLine2", "addressLine2", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35111e = aVar.f35111e;
            aVar2.f35112f = aVar.f35112f;
            aVar2.f35113g = aVar.f35113g;
            aVar2.f35114h = aVar.f35114h;
            aVar2.f35115i = aVar.f35115i;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy() {
        this.f35110g.k();
    }

    public static PhotoAddressResponse Kn(M m10, a aVar, PhotoAddressResponse photoAddressResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(photoAddressResponse);
        if (oVar != null) {
            return (PhotoAddressResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PhotoAddressResponse.class), set);
        osObjectBuilder.n1(aVar.f35111e, photoAddressResponse.getPostalCode());
        osObjectBuilder.n1(aVar.f35112f, photoAddressResponse.getState());
        osObjectBuilder.n1(aVar.f35113g, photoAddressResponse.getCity());
        osObjectBuilder.n1(aVar.f35114h, photoAddressResponse.getAddressLine1());
        osObjectBuilder.n1(aVar.f35115i, photoAddressResponse.getAddressLine2());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoaddressresponserealmproxyUn = Un(m10, osObjectBuilder.o1());
        map.put(photoAddressResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoaddressresponserealmproxyUn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoaddressresponserealmproxyUn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoAddressResponse Ln(M m10, a aVar, PhotoAddressResponse photoAddressResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((photoAddressResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoAddressResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoAddressResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return photoAddressResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(photoAddressResponse);
        return z11 != null ? (PhotoAddressResponse) z11 : Kn(m10, aVar, photoAddressResponse, z10, map, set);
    }

    public static a Mn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoAddressResponse Nn(PhotoAddressResponse photoAddressResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoAddressResponse photoAddressResponse2;
        if (i10 > i11 || photoAddressResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoAddressResponse);
        if (aVar == null) {
            photoAddressResponse2 = new PhotoAddressResponse();
            map.put(photoAddressResponse, new io.realm.internal.o.a<>(i10, photoAddressResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PhotoAddressResponse) aVar.f34853b;
            }
            PhotoAddressResponse photoAddressResponse3 = (PhotoAddressResponse) aVar.f34853b;
            aVar.f34852a = i10;
            photoAddressResponse2 = photoAddressResponse3;
        }
        photoAddressResponse2.d2(photoAddressResponse.getPostalCode());
        photoAddressResponse2.V1(photoAddressResponse.getState());
        photoAddressResponse2.j2(photoAddressResponse.getCity());
        photoAddressResponse2.rl(photoAddressResponse.getAddressLine1());
        photoAddressResponse2.qk(photoAddressResponse.getAddressLine2());
        return photoAddressResponse2;
    }

    private static OsObjectSchemaInfo On() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoAddressResponse", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "postalCode", realmFieldType, false, false, false);
        bVar.b("", "state", realmFieldType, false, false, false);
        bVar.b("", "city", realmFieldType, false, false, false);
        bVar.b("", "addressLine1", realmFieldType, false, false, false);
        bVar.b("", "addressLine2", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Pn() {
        return f35108h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Qn(M m10, PhotoAddressResponse photoAddressResponse, Map<Z, Long> map) {
        if ((photoAddressResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoAddressResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoAddressResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoAddressResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoAddressResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoAddressResponse, Long.valueOf(jCreateRow));
        String postalCode = photoAddressResponse.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35111e, jCreateRow, postalCode, false);
        }
        String state = photoAddressResponse.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.f35112f, jCreateRow, state, false);
        }
        String city = photoAddressResponse.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.f35113g, jCreateRow, city, false);
        }
        String addressLine1 = photoAddressResponse.getAddressLine1();
        if (addressLine1 != null) {
            Table.nativeSetString(nativePtr, aVar.f35114h, jCreateRow, addressLine1, false);
        }
        String addressLine2 = photoAddressResponse.getAddressLine2();
        if (addressLine2 != null) {
            Table.nativeSetString(nativePtr, aVar.f35115i, jCreateRow, addressLine2, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Rn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoAddressResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoAddressResponse.class);
        while (it.hasNext()) {
            PhotoAddressResponse photoAddressResponse = (PhotoAddressResponse) it.next();
            if (!map.containsKey(photoAddressResponse)) {
                if ((photoAddressResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoAddressResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoAddressResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoAddressResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoAddressResponse, Long.valueOf(jCreateRow));
                String postalCode = photoAddressResponse.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35111e, jCreateRow, postalCode, false);
                }
                String state = photoAddressResponse.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.f35112f, jCreateRow, state, false);
                }
                String city = photoAddressResponse.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.f35113g, jCreateRow, city, false);
                }
                String addressLine1 = photoAddressResponse.getAddressLine1();
                if (addressLine1 != null) {
                    Table.nativeSetString(nativePtr, aVar.f35114h, jCreateRow, addressLine1, false);
                }
                String addressLine2 = photoAddressResponse.getAddressLine2();
                if (addressLine2 != null) {
                    Table.nativeSetString(nativePtr, aVar.f35115i, jCreateRow, addressLine2, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Sn(M m10, PhotoAddressResponse photoAddressResponse, Map<Z, Long> map) {
        if ((photoAddressResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoAddressResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoAddressResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoAddressResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoAddressResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoAddressResponse, Long.valueOf(jCreateRow));
        String postalCode = photoAddressResponse.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35111e, jCreateRow, postalCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35111e, jCreateRow, false);
        }
        String state = photoAddressResponse.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.f35112f, jCreateRow, state, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35112f, jCreateRow, false);
        }
        String city = photoAddressResponse.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.f35113g, jCreateRow, city, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35113g, jCreateRow, false);
        }
        String addressLine1 = photoAddressResponse.getAddressLine1();
        if (addressLine1 != null) {
            Table.nativeSetString(nativePtr, aVar.f35114h, jCreateRow, addressLine1, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35114h, jCreateRow, false);
        }
        String addressLine2 = photoAddressResponse.getAddressLine2();
        if (addressLine2 != null) {
            Table.nativeSetString(nativePtr, aVar.f35115i, jCreateRow, addressLine2, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35115i, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Tn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoAddressResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoAddressResponse.class);
        while (it.hasNext()) {
            PhotoAddressResponse photoAddressResponse = (PhotoAddressResponse) it.next();
            if (!map.containsKey(photoAddressResponse)) {
                if ((photoAddressResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoAddressResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoAddressResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoAddressResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoAddressResponse, Long.valueOf(jCreateRow));
                String postalCode = photoAddressResponse.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35111e, jCreateRow, postalCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35111e, jCreateRow, false);
                }
                String state = photoAddressResponse.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.f35112f, jCreateRow, state, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35112f, jCreateRow, false);
                }
                String city = photoAddressResponse.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.f35113g, jCreateRow, city, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35113g, jCreateRow, false);
                }
                String addressLine1 = photoAddressResponse.getAddressLine1();
                if (addressLine1 != null) {
                    Table.nativeSetString(nativePtr, aVar.f35114h, jCreateRow, addressLine1, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35114h, jCreateRow, false);
                }
                String addressLine2 = photoAddressResponse.getAddressLine2();
                if (addressLine2 != null) {
                    Table.nativeSetString(nativePtr, aVar.f35115i, jCreateRow, addressLine2, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35115i, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy Un(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PhotoAddressResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoaddressresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoaddressresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    /* JADX INFO: renamed from: Dh */
    public String getAddressLine2() {
        this.f35110g.e().i();
        return this.f35110g.f().O(this.f35109f.f35115i);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35110g;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    /* JADX INFO: renamed from: Ri */
    public String getAddressLine1() {
        this.f35110g.e().i();
        return this.f35110g.f().O(this.f35109f.f35114h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    public void V1(String str) {
        if (!this.f35110g.g()) {
            this.f35110g.e().i();
            if (str == null) {
                this.f35110g.f().n(this.f35109f.f35112f);
                return;
            } else {
                this.f35110g.f().a(this.f35109f.f35112f, str);
                return;
            }
        }
        if (this.f35110g.c()) {
            io.realm.internal.q qVarF = this.f35110g.f();
            if (str == null) {
                qVarF.b().N(this.f35109f.f35112f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35109f.f35112f, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    /* JADX INFO: renamed from: W1 */
    public String getState() {
        this.f35110g.e().i();
        return this.f35110g.f().O(this.f35109f.f35112f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    /* JADX INFO: renamed from: c2 */
    public String getCity() {
        this.f35110g.e().i();
        return this.f35110g.f().O(this.f35109f.f35113g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    public void d2(String str) {
        if (!this.f35110g.g()) {
            this.f35110g.e().i();
            if (str == null) {
                this.f35110g.f().n(this.f35109f.f35111e);
                return;
            } else {
                this.f35110g.f().a(this.f35109f.f35111e, str);
                return;
            }
        }
        if (this.f35110g.c()) {
            io.realm.internal.q qVarF = this.f35110g.f();
            if (str == null) {
                qVarF.b().N(this.f35109f.f35111e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35109f.f35111e, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    /* JADX INFO: renamed from: i2 */
    public String getPostalCode() {
        this.f35110g.e().i();
        return this.f35110g.f().O(this.f35109f.f35111e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    public void j2(String str) {
        if (!this.f35110g.g()) {
            this.f35110g.e().i();
            if (str == null) {
                this.f35110g.f().n(this.f35109f.f35113g);
                return;
            } else {
                this.f35110g.f().a(this.f35109f.f35113g, str);
                return;
            }
        }
        if (this.f35110g.c()) {
            io.realm.internal.q qVarF = this.f35110g.f();
            if (str == null) {
                qVarF.b().N(this.f35109f.f35113g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35109f.f35113g, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35110g != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35109f = (a) dVar.c();
        J<PhotoAddressResponse> j10 = new J<>(this);
        this.f35110g = j10;
        j10.m(dVar.e());
        this.f35110g.n(dVar.f());
        this.f35110g.j(dVar.b());
        this.f35110g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    public void qk(String str) {
        if (!this.f35110g.g()) {
            this.f35110g.e().i();
            if (str == null) {
                this.f35110g.f().n(this.f35109f.f35115i);
                return;
            } else {
                this.f35110g.f().a(this.f35109f.f35115i, str);
                return;
            }
        }
        if (this.f35110g.c()) {
            io.realm.internal.q qVarF = this.f35110g.f();
            if (str == null) {
                qVarF.b().N(this.f35109f.f35115i, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35109f.f35115i, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    public void rl(String str) {
        if (!this.f35110g.g()) {
            this.f35110g.e().i();
            if (str == null) {
                this.f35110g.f().n(this.f35109f.f35114h);
                return;
            } else {
                this.f35110g.f().a(this.f35109f.f35114h, str);
                return;
            }
        }
        if (this.f35110g.c()) {
            io.realm.internal.q qVarF = this.f35110g.f();
            if (str == null) {
                qVarF.b().N(this.f35109f.f35114h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35109f.f35114h, qVarF.S(), str, true);
            }
        }
    }
}
