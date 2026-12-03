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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy extends PhotoYamatoResponse implements io.realm.internal.o, Y0 {
    private static final OsObjectSchemaInfo f = gn();
    private a d;
    private J<PhotoYamatoResponse> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoYamatoResponse");
            this.e = a("returnCode", "returnCode", osObjectSchemaInfoB);
            this.f = a("result", "result", osObjectSchemaInfoB);
            this.g = a("errorCode", "errorCode", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy() {
        this.e.k();
    }

    public static PhotoYamatoResponse cn(M m, a aVar, PhotoYamatoResponse photoYamatoResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoYamatoResponse);
        if (oVar != null) {
            return (PhotoYamatoResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoYamatoResponse.class), set);
        osObjectBuilder.n1(aVar.e, photoYamatoResponse.getReturnCode());
        osObjectBuilder.n1(aVar.f, photoYamatoResponse.getResult());
        osObjectBuilder.n1(aVar.g, photoYamatoResponse.getErrorCode());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoyamatoresponserealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(photoYamatoResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoyamatoresponserealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoyamatoresponserealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoYamatoResponse dn(M m, a aVar, PhotoYamatoResponse photoYamatoResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoYamatoResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoYamatoResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoYamatoResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoYamatoResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoYamatoResponse);
        return z2 != null ? (PhotoYamatoResponse) z2 : cn(m, aVar, photoYamatoResponse, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoYamatoResponse fn(PhotoYamatoResponse photoYamatoResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoYamatoResponse photoYamatoResponse2;
        if (i > i2 || photoYamatoResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoYamatoResponse);
        if (aVar == null) {
            photoYamatoResponse2 = new PhotoYamatoResponse();
            map.put(photoYamatoResponse, new io.realm.internal.o.a<>(i, photoYamatoResponse2));
        } else {
            if (i >= aVar.a) {
                return (PhotoYamatoResponse) aVar.b;
            }
            PhotoYamatoResponse photoYamatoResponse3 = (PhotoYamatoResponse) aVar.b;
            aVar.a = i;
            photoYamatoResponse2 = photoYamatoResponse3;
        }
        photoYamatoResponse2.jg(photoYamatoResponse.getReturnCode());
        photoYamatoResponse2.j3(photoYamatoResponse.getResult());
        photoYamatoResponse2.nb(photoYamatoResponse.getErrorCode());
        return photoYamatoResponse2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoYamatoResponse", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "returnCode", realmFieldType, false, false, false);
        bVar.b("", "result", realmFieldType, false, false, false);
        bVar.b("", "errorCode", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PhotoYamatoResponse photoYamatoResponse, Map<Z, Long> map) {
        if ((photoYamatoResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoYamatoResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoYamatoResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoYamatoResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoYamatoResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoYamatoResponse, Long.valueOf(jCreateRow));
        String returnCode = photoYamatoResponse.getReturnCode();
        if (returnCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, returnCode, false);
        }
        String result = photoYamatoResponse.getResult();
        if (result != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, result, false);
        }
        String errorCode = photoYamatoResponse.getErrorCode();
        if (errorCode != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, errorCode, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoYamatoResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoYamatoResponse.class);
        while (it.hasNext()) {
            PhotoYamatoResponse photoYamatoResponse = (PhotoYamatoResponse) it.next();
            if (!map.containsKey(photoYamatoResponse)) {
                if ((photoYamatoResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoYamatoResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoYamatoResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoYamatoResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoYamatoResponse, Long.valueOf(jCreateRow));
                String returnCode = photoYamatoResponse.getReturnCode();
                if (returnCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, returnCode, false);
                }
                String result = photoYamatoResponse.getResult();
                if (result != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, result, false);
                }
                String errorCode = photoYamatoResponse.getErrorCode();
                if (errorCode != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, errorCode, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, PhotoYamatoResponse photoYamatoResponse, Map<Z, Long> map) {
        if ((photoYamatoResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoYamatoResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoYamatoResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoYamatoResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoYamatoResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoYamatoResponse, Long.valueOf(jCreateRow));
        String returnCode = photoYamatoResponse.getReturnCode();
        if (returnCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, returnCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String result = photoYamatoResponse.getResult();
        if (result != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, result, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String errorCode = photoYamatoResponse.getErrorCode();
        if (errorCode != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, errorCode, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoYamatoResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoYamatoResponse.class);
        while (it.hasNext()) {
            PhotoYamatoResponse photoYamatoResponse = (PhotoYamatoResponse) it.next();
            if (!map.containsKey(photoYamatoResponse)) {
                if ((photoYamatoResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoYamatoResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoYamatoResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoYamatoResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoYamatoResponse, Long.valueOf(jCreateRow));
                String returnCode = photoYamatoResponse.getReturnCode();
                if (returnCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, returnCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String result = photoYamatoResponse.getResult();
                if (result != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, result, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String errorCode = photoYamatoResponse.getErrorCode();
                if (errorCode != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, errorCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoYamatoResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoyamatoresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoYamatoResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoyamatoresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<PhotoYamatoResponse> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse, io.realm.Y0
    /* JADX INFO: renamed from: Wf */
    public String getErrorCode() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse, io.realm.Y0
    /* JADX INFO: renamed from: d3 */
    public String getResult() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse, io.realm.Y0
    public void j3(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.f);
                return;
            } else {
                this.e.f().a(this.d.f, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse, io.realm.Y0
    public void jg(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.e);
                return;
            } else {
                this.e.f().a(this.d.e, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse, io.realm.Y0
    /* JADX INFO: renamed from: jl */
    public String getReturnCode() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse, io.realm.Y0
    public void nb(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.g);
                return;
            } else {
                this.e.f().a(this.d.g, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
