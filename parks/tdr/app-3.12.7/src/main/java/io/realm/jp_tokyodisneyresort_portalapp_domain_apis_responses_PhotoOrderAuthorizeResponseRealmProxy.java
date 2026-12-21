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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy extends PhotoOrderAuthorizeResponse implements io.realm.internal.o, T0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35156g = Nn();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f35157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private J<PhotoOrderAuthorizeResponse> f35158f;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35159e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35160f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35161g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35162h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoOrderAuthorizeResponse");
            this.f35159e = a("responseContents", "responseContents", osObjectSchemaInfoB);
            this.f35160f = a("successUrl", "successUrl", osObjectSchemaInfoB);
            this.f35161g = a("errorUrl", "errorUrl", osObjectSchemaInfoB);
            this.f35162h = a("cancelUrl", "cancelUrl", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35159e = aVar.f35159e;
            aVar2.f35160f = aVar.f35160f;
            aVar2.f35161g = aVar.f35161g;
            aVar2.f35162h = aVar.f35162h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy() {
        this.f35158f.k();
    }

    public static PhotoOrderAuthorizeResponse Jn(M m10, a aVar, PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(photoOrderAuthorizeResponse);
        if (oVar != null) {
            return (PhotoOrderAuthorizeResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PhotoOrderAuthorizeResponse.class), set);
        osObjectBuilder.n1(aVar.f35159e, photoOrderAuthorizeResponse.getResponseContents());
        osObjectBuilder.n1(aVar.f35160f, photoOrderAuthorizeResponse.getSuccessUrl());
        osObjectBuilder.n1(aVar.f35161g, photoOrderAuthorizeResponse.getErrorUrl());
        osObjectBuilder.n1(aVar.f35162h, photoOrderAuthorizeResponse.getCancelUrl());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderauthorizeresponserealmproxyTn = Tn(m10, osObjectBuilder.o1());
        map.put(photoOrderAuthorizeResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderauthorizeresponserealmproxyTn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderauthorizeresponserealmproxyTn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderAuthorizeResponse Kn(M m10, a aVar, PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((photoOrderAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderAuthorizeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderAuthorizeResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return photoOrderAuthorizeResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(photoOrderAuthorizeResponse);
        return z11 != null ? (PhotoOrderAuthorizeResponse) z11 : Jn(m10, aVar, photoOrderAuthorizeResponse, z10, map, set);
    }

    public static a Ln(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderAuthorizeResponse Mn(PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse2;
        if (i10 > i11 || photoOrderAuthorizeResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoOrderAuthorizeResponse);
        if (aVar == null) {
            photoOrderAuthorizeResponse2 = new PhotoOrderAuthorizeResponse();
            map.put(photoOrderAuthorizeResponse, new io.realm.internal.o.a<>(i10, photoOrderAuthorizeResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PhotoOrderAuthorizeResponse) aVar.f34853b;
            }
            PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse3 = (PhotoOrderAuthorizeResponse) aVar.f34853b;
            aVar.f34852a = i10;
            photoOrderAuthorizeResponse2 = photoOrderAuthorizeResponse3;
        }
        photoOrderAuthorizeResponse2.O8(photoOrderAuthorizeResponse.getResponseContents());
        photoOrderAuthorizeResponse2.Sj(photoOrderAuthorizeResponse.getSuccessUrl());
        photoOrderAuthorizeResponse2.Tc(photoOrderAuthorizeResponse.getErrorUrl());
        photoOrderAuthorizeResponse2.fd(photoOrderAuthorizeResponse.getCancelUrl());
        return photoOrderAuthorizeResponse2;
    }

    private static OsObjectSchemaInfo Nn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoOrderAuthorizeResponse", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "responseContents", realmFieldType, false, false, true);
        bVar.b("", "successUrl", realmFieldType, false, false, true);
        bVar.b("", "errorUrl", realmFieldType, false, false, true);
        bVar.b("", "cancelUrl", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo On() {
        return f35156g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse, Map<Z, Long> map) {
        if ((photoOrderAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderAuthorizeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderAuthorizeResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoOrderAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoOrderAuthorizeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderAuthorizeResponse, Long.valueOf(jCreateRow));
        String responseContents = photoOrderAuthorizeResponse.getResponseContents();
        if (responseContents != null) {
            Table.nativeSetString(nativePtr, aVar.f35159e, jCreateRow, responseContents, false);
        }
        String successUrl = photoOrderAuthorizeResponse.getSuccessUrl();
        if (successUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f35160f, jCreateRow, successUrl, false);
        }
        String errorUrl = photoOrderAuthorizeResponse.getErrorUrl();
        if (errorUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f35161g, jCreateRow, errorUrl, false);
        }
        String cancelUrl = photoOrderAuthorizeResponse.getCancelUrl();
        if (cancelUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f35162h, jCreateRow, cancelUrl, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoOrderAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoOrderAuthorizeResponse.class);
        while (it.hasNext()) {
            PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse = (PhotoOrderAuthorizeResponse) it.next();
            if (!map.containsKey(photoOrderAuthorizeResponse)) {
                if ((photoOrderAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderAuthorizeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderAuthorizeResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoOrderAuthorizeResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderAuthorizeResponse, Long.valueOf(jCreateRow));
                String responseContents = photoOrderAuthorizeResponse.getResponseContents();
                if (responseContents != null) {
                    Table.nativeSetString(nativePtr, aVar.f35159e, jCreateRow, responseContents, false);
                }
                String successUrl = photoOrderAuthorizeResponse.getSuccessUrl();
                if (successUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f35160f, jCreateRow, successUrl, false);
                }
                String errorUrl = photoOrderAuthorizeResponse.getErrorUrl();
                if (errorUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f35161g, jCreateRow, errorUrl, false);
                }
                String cancelUrl = photoOrderAuthorizeResponse.getCancelUrl();
                if (cancelUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f35162h, jCreateRow, cancelUrl, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Rn(M m10, PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse, Map<Z, Long> map) {
        if ((photoOrderAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderAuthorizeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderAuthorizeResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoOrderAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoOrderAuthorizeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderAuthorizeResponse, Long.valueOf(jCreateRow));
        String responseContents = photoOrderAuthorizeResponse.getResponseContents();
        if (responseContents != null) {
            Table.nativeSetString(nativePtr, aVar.f35159e, jCreateRow, responseContents, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35159e, jCreateRow, false);
        }
        String successUrl = photoOrderAuthorizeResponse.getSuccessUrl();
        if (successUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f35160f, jCreateRow, successUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35160f, jCreateRow, false);
        }
        String errorUrl = photoOrderAuthorizeResponse.getErrorUrl();
        if (errorUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f35161g, jCreateRow, errorUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35161g, jCreateRow, false);
        }
        String cancelUrl = photoOrderAuthorizeResponse.getCancelUrl();
        if (cancelUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f35162h, jCreateRow, cancelUrl, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35162h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Sn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoOrderAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoOrderAuthorizeResponse.class);
        while (it.hasNext()) {
            PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse = (PhotoOrderAuthorizeResponse) it.next();
            if (!map.containsKey(photoOrderAuthorizeResponse)) {
                if ((photoOrderAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderAuthorizeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderAuthorizeResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoOrderAuthorizeResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderAuthorizeResponse, Long.valueOf(jCreateRow));
                String responseContents = photoOrderAuthorizeResponse.getResponseContents();
                if (responseContents != null) {
                    Table.nativeSetString(nativePtr, aVar.f35159e, jCreateRow, responseContents, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35159e, jCreateRow, false);
                }
                String successUrl = photoOrderAuthorizeResponse.getSuccessUrl();
                if (successUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f35160f, jCreateRow, successUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35160f, jCreateRow, false);
                }
                String errorUrl = photoOrderAuthorizeResponse.getErrorUrl();
                if (errorUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f35161g, jCreateRow, errorUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35161g, jCreateRow, false);
                }
                String cancelUrl = photoOrderAuthorizeResponse.getCancelUrl();
                if (cancelUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f35162h, jCreateRow, cancelUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35162h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy Tn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PhotoOrderAuthorizeResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderauthorizeresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderauthorizeresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    /* JADX INFO: renamed from: Fc */
    public String getSuccessUrl() {
        this.f35158f.e().i();
        return this.f35158f.f().O(this.f35157e.f35160f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    /* JADX INFO: renamed from: Jf */
    public String getCancelUrl() {
        this.f35158f.e().i();
        return this.f35158f.f().O(this.f35157e.f35162h);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35158f;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    public void O8(String str) {
        if (!this.f35158f.g()) {
            this.f35158f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'responseContents' to null.");
            }
            this.f35158f.f().a(this.f35157e.f35159e, str);
            return;
        }
        if (this.f35158f.c()) {
            io.realm.internal.q qVarF = this.f35158f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'responseContents' to null.");
            }
            qVarF.b().O(this.f35157e.f35159e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    public void Sj(String str) {
        if (!this.f35158f.g()) {
            this.f35158f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'successUrl' to null.");
            }
            this.f35158f.f().a(this.f35157e.f35160f, str);
            return;
        }
        if (this.f35158f.c()) {
            io.realm.internal.q qVarF = this.f35158f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'successUrl' to null.");
            }
            qVarF.b().O(this.f35157e.f35160f, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    public void Tc(String str) {
        if (!this.f35158f.g()) {
            this.f35158f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'errorUrl' to null.");
            }
            this.f35158f.f().a(this.f35157e.f35161g, str);
            return;
        }
        if (this.f35158f.c()) {
            io.realm.internal.q qVarF = this.f35158f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'errorUrl' to null.");
            }
            qVarF.b().O(this.f35157e.f35161g, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    /* JADX INFO: renamed from: df */
    public String getResponseContents() {
        this.f35158f.e().i();
        return this.f35158f.f().O(this.f35157e.f35159e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    public void fd(String str) {
        if (!this.f35158f.g()) {
            this.f35158f.e().i();
            if (str == null) {
                this.f35158f.f().n(this.f35157e.f35162h);
                return;
            } else {
                this.f35158f.f().a(this.f35157e.f35162h, str);
                return;
            }
        }
        if (this.f35158f.c()) {
            io.realm.internal.q qVarF = this.f35158f.f();
            if (str == null) {
                qVarF.b().N(this.f35157e.f35162h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35157e.f35162h, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35158f != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35157e = (a) dVar.c();
        J<PhotoOrderAuthorizeResponse> j10 = new J<>(this);
        this.f35158f = j10;
        j10.m(dVar.e());
        this.f35158f.n(dVar.f());
        this.f35158f.j(dVar.b());
        this.f35158f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    /* JADX INFO: renamed from: me */
    public String getErrorUrl() {
        this.f35158f.e().i();
        return this.f35158f.f().O(this.f35157e.f35161g);
    }
}
