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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy extends PhotoYamatoResponse implements io.realm.internal.o, Y0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35192f = Mn();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f35193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private J<PhotoYamatoResponse> f35194e;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35195e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35196f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35197g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoYamatoResponse");
            this.f35195e = a("returnCode", "returnCode", osObjectSchemaInfoB);
            this.f35196f = a("result", "result", osObjectSchemaInfoB);
            this.f35197g = a("errorCode", "errorCode", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35195e = aVar.f35195e;
            aVar2.f35196f = aVar.f35196f;
            aVar2.f35197g = aVar.f35197g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy() {
        this.f35194e.k();
    }

    public static PhotoYamatoResponse In(M m10, a aVar, PhotoYamatoResponse photoYamatoResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(photoYamatoResponse);
        if (oVar != null) {
            return (PhotoYamatoResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PhotoYamatoResponse.class), set);
        osObjectBuilder.n1(aVar.f35195e, photoYamatoResponse.getReturnCode());
        osObjectBuilder.n1(aVar.f35196f, photoYamatoResponse.getResult());
        osObjectBuilder.n1(aVar.f35197g, photoYamatoResponse.getErrorCode());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoyamatoresponserealmproxySn = Sn(m10, osObjectBuilder.o1());
        map.put(photoYamatoResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoyamatoresponserealmproxySn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoyamatoresponserealmproxySn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoYamatoResponse Jn(M m10, a aVar, PhotoYamatoResponse photoYamatoResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((photoYamatoResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoYamatoResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoYamatoResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return photoYamatoResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(photoYamatoResponse);
        return z11 != null ? (PhotoYamatoResponse) z11 : In(m10, aVar, photoYamatoResponse, z10, map, set);
    }

    public static a Kn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoYamatoResponse Ln(PhotoYamatoResponse photoYamatoResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoYamatoResponse photoYamatoResponse2;
        if (i10 > i11 || photoYamatoResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoYamatoResponse);
        if (aVar == null) {
            photoYamatoResponse2 = new PhotoYamatoResponse();
            map.put(photoYamatoResponse, new io.realm.internal.o.a<>(i10, photoYamatoResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PhotoYamatoResponse) aVar.f34853b;
            }
            PhotoYamatoResponse photoYamatoResponse3 = (PhotoYamatoResponse) aVar.f34853b;
            aVar.f34852a = i10;
            photoYamatoResponse2 = photoYamatoResponse3;
        }
        photoYamatoResponse2.Bg(photoYamatoResponse.getReturnCode());
        photoYamatoResponse2.j3(photoYamatoResponse.getResult());
        photoYamatoResponse2.xb(photoYamatoResponse.getErrorCode());
        return photoYamatoResponse2;
    }

    private static OsObjectSchemaInfo Mn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoYamatoResponse", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "returnCode", realmFieldType, false, false, false);
        bVar.b("", "result", realmFieldType, false, false, false);
        bVar.b("", "errorCode", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Nn() {
        return f35192f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, PhotoYamatoResponse photoYamatoResponse, Map<Z, Long> map) {
        if ((photoYamatoResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoYamatoResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoYamatoResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoYamatoResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoYamatoResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoYamatoResponse, Long.valueOf(jCreateRow));
        String returnCode = photoYamatoResponse.getReturnCode();
        if (returnCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35195e, jCreateRow, returnCode, false);
        }
        String result = photoYamatoResponse.getResult();
        if (result != null) {
            Table.nativeSetString(nativePtr, aVar.f35196f, jCreateRow, result, false);
        }
        String errorCode = photoYamatoResponse.getErrorCode();
        if (errorCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35197g, jCreateRow, errorCode, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoYamatoResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoYamatoResponse.class);
        while (it.hasNext()) {
            PhotoYamatoResponse photoYamatoResponse = (PhotoYamatoResponse) it.next();
            if (!map.containsKey(photoYamatoResponse)) {
                if ((photoYamatoResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoYamatoResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoYamatoResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoYamatoResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoYamatoResponse, Long.valueOf(jCreateRow));
                String returnCode = photoYamatoResponse.getReturnCode();
                if (returnCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35195e, jCreateRow, returnCode, false);
                }
                String result = photoYamatoResponse.getResult();
                if (result != null) {
                    Table.nativeSetString(nativePtr, aVar.f35196f, jCreateRow, result, false);
                }
                String errorCode = photoYamatoResponse.getErrorCode();
                if (errorCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35197g, jCreateRow, errorCode, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Qn(M m10, PhotoYamatoResponse photoYamatoResponse, Map<Z, Long> map) {
        if ((photoYamatoResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoYamatoResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoYamatoResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoYamatoResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoYamatoResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoYamatoResponse, Long.valueOf(jCreateRow));
        String returnCode = photoYamatoResponse.getReturnCode();
        if (returnCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35195e, jCreateRow, returnCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35195e, jCreateRow, false);
        }
        String result = photoYamatoResponse.getResult();
        if (result != null) {
            Table.nativeSetString(nativePtr, aVar.f35196f, jCreateRow, result, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35196f, jCreateRow, false);
        }
        String errorCode = photoYamatoResponse.getErrorCode();
        if (errorCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35197g, jCreateRow, errorCode, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35197g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Rn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoYamatoResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoYamatoResponse.class);
        while (it.hasNext()) {
            PhotoYamatoResponse photoYamatoResponse = (PhotoYamatoResponse) it.next();
            if (!map.containsKey(photoYamatoResponse)) {
                if ((photoYamatoResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoYamatoResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoYamatoResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoYamatoResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoYamatoResponse, Long.valueOf(jCreateRow));
                String returnCode = photoYamatoResponse.getReturnCode();
                if (returnCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35195e, jCreateRow, returnCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35195e, jCreateRow, false);
                }
                String result = photoYamatoResponse.getResult();
                if (result != null) {
                    Table.nativeSetString(nativePtr, aVar.f35196f, jCreateRow, result, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35196f, jCreateRow, false);
                }
                String errorCode = photoYamatoResponse.getErrorCode();
                if (errorCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35197g, jCreateRow, errorCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35197g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy Sn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PhotoYamatoResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoyamatoresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoyamatoresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse, io.realm.Y0
    public void Bg(String str) {
        if (!this.f35194e.g()) {
            this.f35194e.e().i();
            if (str == null) {
                this.f35194e.f().n(this.f35193d.f35195e);
                return;
            } else {
                this.f35194e.f().a(this.f35193d.f35195e, str);
                return;
            }
        }
        if (this.f35194e.c()) {
            io.realm.internal.q qVarF = this.f35194e.f();
            if (str == null) {
                qVarF.b().N(this.f35193d.f35195e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35193d.f35195e, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35194e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse, io.realm.Y0
    /* JADX INFO: renamed from: Ll */
    public String getReturnCode() {
        this.f35194e.e().i();
        return this.f35194e.f().O(this.f35193d.f35195e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse, io.realm.Y0
    /* JADX INFO: renamed from: d3 */
    public String getResult() {
        this.f35194e.e().i();
        return this.f35194e.f().O(this.f35193d.f35196f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse, io.realm.Y0
    public void j3(String str) {
        if (!this.f35194e.g()) {
            this.f35194e.e().i();
            if (str == null) {
                this.f35194e.f().n(this.f35193d.f35196f);
                return;
            } else {
                this.f35194e.f().a(this.f35193d.f35196f, str);
                return;
            }
        }
        if (this.f35194e.c()) {
            io.realm.internal.q qVarF = this.f35194e.f();
            if (str == null) {
                qVarF.b().N(this.f35193d.f35196f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35193d.f35196f, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35194e != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35193d = (a) dVar.c();
        J<PhotoYamatoResponse> j10 = new J<>(this);
        this.f35194e = j10;
        j10.m(dVar.e());
        this.f35194e.n(dVar.f());
        this.f35194e.j(dVar.b());
        this.f35194e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse, io.realm.Y0
    /* JADX INFO: renamed from: ng */
    public String getErrorCode() {
        this.f35194e.e().i();
        return this.f35194e.f().O(this.f35193d.f35197g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse, io.realm.Y0
    public void xb(String str) {
        if (!this.f35194e.g()) {
            this.f35194e.e().i();
            if (str == null) {
                this.f35194e.f().n(this.f35193d.f35197g);
                return;
            } else {
                this.f35194e.f().a(this.f35193d.f35197g, str);
                return;
            }
        }
        if (this.f35194e.c()) {
            io.realm.internal.q qVarF = this.f35194e.f();
            if (str == null) {
                qVarF.b().N(this.f35193d.f35197g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35193d.f35197g, qVarF.S(), str, true);
            }
        }
    }
}
