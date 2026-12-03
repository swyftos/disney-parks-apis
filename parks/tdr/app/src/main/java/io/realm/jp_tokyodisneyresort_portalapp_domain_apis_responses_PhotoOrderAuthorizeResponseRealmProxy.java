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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy extends PhotoOrderAuthorizeResponse implements io.realm.internal.o, T0 {
    private static final OsObjectSchemaInfo g = hn();
    private a e;
    private J<PhotoOrderAuthorizeResponse> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoOrderAuthorizeResponse");
            this.e = a("responseContents", "responseContents", osObjectSchemaInfoB);
            this.f = a("successUrl", "successUrl", osObjectSchemaInfoB);
            this.g = a("errorUrl", "errorUrl", osObjectSchemaInfoB);
            this.h = a("cancelUrl", "cancelUrl", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy() {
        this.f.k();
    }

    public static PhotoOrderAuthorizeResponse dn(M m, a aVar, PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoOrderAuthorizeResponse);
        if (oVar != null) {
            return (PhotoOrderAuthorizeResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoOrderAuthorizeResponse.class), set);
        osObjectBuilder.n1(aVar.e, photoOrderAuthorizeResponse.getResponseContents());
        osObjectBuilder.n1(aVar.f, photoOrderAuthorizeResponse.getSuccessUrl());
        osObjectBuilder.n1(aVar.g, photoOrderAuthorizeResponse.getErrorUrl());
        osObjectBuilder.n1(aVar.h, photoOrderAuthorizeResponse.getCancelUrl());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderauthorizeresponserealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(photoOrderAuthorizeResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderauthorizeresponserealmproxyNn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderauthorizeresponserealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderAuthorizeResponse en(M m, a aVar, PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoOrderAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderAuthorizeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderAuthorizeResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoOrderAuthorizeResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoOrderAuthorizeResponse);
        return z2 != null ? (PhotoOrderAuthorizeResponse) z2 : dn(m, aVar, photoOrderAuthorizeResponse, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderAuthorizeResponse gn(PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse2;
        if (i > i2 || photoOrderAuthorizeResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoOrderAuthorizeResponse);
        if (aVar == null) {
            photoOrderAuthorizeResponse2 = new PhotoOrderAuthorizeResponse();
            map.put(photoOrderAuthorizeResponse, new io.realm.internal.o.a<>(i, photoOrderAuthorizeResponse2));
        } else {
            if (i >= aVar.a) {
                return (PhotoOrderAuthorizeResponse) aVar.b;
            }
            PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse3 = (PhotoOrderAuthorizeResponse) aVar.b;
            aVar.a = i;
            photoOrderAuthorizeResponse2 = photoOrderAuthorizeResponse3;
        }
        photoOrderAuthorizeResponse2.K8(photoOrderAuthorizeResponse.getResponseContents());
        photoOrderAuthorizeResponse2.sj(photoOrderAuthorizeResponse.getSuccessUrl());
        photoOrderAuthorizeResponse2.Gc(photoOrderAuthorizeResponse.getErrorUrl());
        photoOrderAuthorizeResponse2.Sc(photoOrderAuthorizeResponse.getCancelUrl());
        return photoOrderAuthorizeResponse2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoOrderAuthorizeResponse", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "responseContents", realmFieldType, false, false, true);
        bVar.b("", "successUrl", realmFieldType, false, false, true);
        bVar.b("", "errorUrl", realmFieldType, false, false, true);
        bVar.b("", "cancelUrl", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse, Map<Z, Long> map) {
        if ((photoOrderAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderAuthorizeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderAuthorizeResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderAuthorizeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderAuthorizeResponse, Long.valueOf(jCreateRow));
        String responseContents = photoOrderAuthorizeResponse.getResponseContents();
        if (responseContents != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, responseContents, false);
        }
        String successUrl = photoOrderAuthorizeResponse.getSuccessUrl();
        if (successUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, successUrl, false);
        }
        String errorUrl = photoOrderAuthorizeResponse.getErrorUrl();
        if (errorUrl != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, errorUrl, false);
        }
        String cancelUrl = photoOrderAuthorizeResponse.getCancelUrl();
        if (cancelUrl != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, cancelUrl, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderAuthorizeResponse.class);
        while (it.hasNext()) {
            PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse = (PhotoOrderAuthorizeResponse) it.next();
            if (!map.containsKey(photoOrderAuthorizeResponse)) {
                if ((photoOrderAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderAuthorizeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderAuthorizeResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderAuthorizeResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderAuthorizeResponse, Long.valueOf(jCreateRow));
                String responseContents = photoOrderAuthorizeResponse.getResponseContents();
                if (responseContents != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, responseContents, false);
                }
                String successUrl = photoOrderAuthorizeResponse.getSuccessUrl();
                if (successUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, successUrl, false);
                }
                String errorUrl = photoOrderAuthorizeResponse.getErrorUrl();
                if (errorUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, errorUrl, false);
                }
                String cancelUrl = photoOrderAuthorizeResponse.getCancelUrl();
                if (cancelUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, cancelUrl, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse, Map<Z, Long> map) {
        if ((photoOrderAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderAuthorizeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderAuthorizeResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderAuthorizeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderAuthorizeResponse, Long.valueOf(jCreateRow));
        String responseContents = photoOrderAuthorizeResponse.getResponseContents();
        if (responseContents != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, responseContents, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String successUrl = photoOrderAuthorizeResponse.getSuccessUrl();
        if (successUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, successUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String errorUrl = photoOrderAuthorizeResponse.getErrorUrl();
        if (errorUrl != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, errorUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String cancelUrl = photoOrderAuthorizeResponse.getCancelUrl();
        if (cancelUrl != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, cancelUrl, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderAuthorizeResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderAuthorizeResponse.class);
        while (it.hasNext()) {
            PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse = (PhotoOrderAuthorizeResponse) it.next();
            if (!map.containsKey(photoOrderAuthorizeResponse)) {
                if ((photoOrderAuthorizeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderAuthorizeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderAuthorizeResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderAuthorizeResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderAuthorizeResponse, Long.valueOf(jCreateRow));
                String responseContents = photoOrderAuthorizeResponse.getResponseContents();
                if (responseContents != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, responseContents, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String successUrl = photoOrderAuthorizeResponse.getSuccessUrl();
                if (successUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, successUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String errorUrl = photoOrderAuthorizeResponse.getErrorUrl();
                if (errorUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, errorUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String cancelUrl = photoOrderAuthorizeResponse.getCancelUrl();
                if (cancelUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, cancelUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoOrderAuthorizeResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderauthorizeresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderAuthorizeResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderauthorizeresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    public void Gc(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'errorUrl' to null.");
            }
            this.f.f().a(this.e.g, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'errorUrl' to null.");
            }
            qVarF.b().O(this.e.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    public void K8(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'responseContents' to null.");
            }
            this.f.f().a(this.e.e, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'responseContents' to null.");
            }
            qVarF.b().O(this.e.e, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<PhotoOrderAuthorizeResponse> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    /* JADX INFO: renamed from: Ne */
    public String getResponseContents() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    public void Sc(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.h);
                return;
            } else {
                this.f.f().a(this.e.h, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    /* JADX INFO: renamed from: Yd */
    public String getErrorUrl() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    public void sj(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'successUrl' to null.");
            }
            this.f.f().a(this.e.f, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'successUrl' to null.");
            }
            qVarF.b().O(this.e.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    /* JADX INFO: renamed from: tc */
    public String getSuccessUrl() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse, io.realm.T0
    /* JADX INFO: renamed from: tf */
    public String getCancelUrl() {
        this.f.e().i();
        return this.f.f().O(this.e.h);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
