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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy extends PhotoNewImageResponse implements io.realm.internal.o, S0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35152d = Ln();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f35153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J<PhotoNewImageResponse> f35154c;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35155e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.f35155e = a("exists", "exists", osSchemaInfo.b("PhotoNewImageResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).f35155e = ((a) cVar).f35155e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy() {
        this.f35154c.k();
    }

    public static PhotoNewImageResponse Hn(M m10, a aVar, PhotoNewImageResponse photoNewImageResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(photoNewImageResponse);
        if (oVar != null) {
            return (PhotoNewImageResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PhotoNewImageResponse.class), set);
        osObjectBuilder.b1(aVar.f35155e, photoNewImageResponse.getExists());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photonewimageresponserealmproxyRn = Rn(m10, osObjectBuilder.o1());
        map.put(photoNewImageResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photonewimageresponserealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photonewimageresponserealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoNewImageResponse In(M m10, a aVar, PhotoNewImageResponse photoNewImageResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((photoNewImageResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoNewImageResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoNewImageResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return photoNewImageResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(photoNewImageResponse);
        return z11 != null ? (PhotoNewImageResponse) z11 : Hn(m10, aVar, photoNewImageResponse, z10, map, set);
    }

    public static a Jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoNewImageResponse Kn(PhotoNewImageResponse photoNewImageResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoNewImageResponse photoNewImageResponse2;
        if (i10 > i11 || photoNewImageResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoNewImageResponse);
        if (aVar == null) {
            photoNewImageResponse2 = new PhotoNewImageResponse();
            map.put(photoNewImageResponse, new io.realm.internal.o.a<>(i10, photoNewImageResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PhotoNewImageResponse) aVar.f34853b;
            }
            PhotoNewImageResponse photoNewImageResponse3 = (PhotoNewImageResponse) aVar.f34853b;
            aVar.f34852a = i10;
            photoNewImageResponse2 = photoNewImageResponse3;
        }
        photoNewImageResponse2.Xj(photoNewImageResponse.getExists());
        return photoNewImageResponse2;
    }

    private static OsObjectSchemaInfo Ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoNewImageResponse", false, 1, 0);
        bVar.b("", "exists", RealmFieldType.BOOLEAN, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Mn() {
        return f35152d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Nn(M m10, PhotoNewImageResponse photoNewImageResponse, Map<Z, Long> map) {
        if ((photoNewImageResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoNewImageResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoNewImageResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoNewImageResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoNewImageResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoNewImageResponse, Long.valueOf(jCreateRow));
        Boolean exists = photoNewImageResponse.getExists();
        if (exists != null) {
            Table.nativeSetBoolean(nativePtr, aVar.f35155e, jCreateRow, exists.booleanValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void On(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoNewImageResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoNewImageResponse.class);
        while (it.hasNext()) {
            PhotoNewImageResponse photoNewImageResponse = (PhotoNewImageResponse) it.next();
            if (!map.containsKey(photoNewImageResponse)) {
                if ((photoNewImageResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoNewImageResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoNewImageResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoNewImageResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoNewImageResponse, Long.valueOf(jCreateRow));
                Boolean exists = photoNewImageResponse.getExists();
                if (exists != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.f35155e, jCreateRow, exists.booleanValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, PhotoNewImageResponse photoNewImageResponse, Map<Z, Long> map) {
        if ((photoNewImageResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoNewImageResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoNewImageResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoNewImageResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoNewImageResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoNewImageResponse, Long.valueOf(jCreateRow));
        Boolean exists = photoNewImageResponse.getExists();
        if (exists != null) {
            Table.nativeSetBoolean(nativePtr, aVar.f35155e, jCreateRow, exists.booleanValue(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35155e, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoNewImageResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoNewImageResponse.class);
        while (it.hasNext()) {
            PhotoNewImageResponse photoNewImageResponse = (PhotoNewImageResponse) it.next();
            if (!map.containsKey(photoNewImageResponse)) {
                if ((photoNewImageResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoNewImageResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoNewImageResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoNewImageResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoNewImageResponse, Long.valueOf(jCreateRow));
                Boolean exists = photoNewImageResponse.getExists();
                if (exists != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.f35155e, jCreateRow, exists.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35155e, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy Rn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PhotoNewImageResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photonewimageresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photonewimageresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse, io.realm.S0
    /* JADX INFO: renamed from: C8 */
    public Boolean getExists() {
        this.f35154c.e().i();
        if (this.f35154c.f().k(this.f35153b.f35155e)) {
            return null;
        }
        return Boolean.valueOf(this.f35154c.f().D(this.f35153b.f35155e));
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35154c;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse, io.realm.S0
    public void Xj(Boolean bool) {
        if (!this.f35154c.g()) {
            this.f35154c.e().i();
            if (bool == null) {
                this.f35154c.f().n(this.f35153b.f35155e);
                return;
            } else {
                this.f35154c.f().x(this.f35153b.f35155e, bool.booleanValue());
                return;
            }
        }
        if (this.f35154c.c()) {
            io.realm.internal.q qVarF = this.f35154c.f();
            if (bool == null) {
                qVarF.b().N(this.f35153b.f35155e, qVarF.S(), true);
            } else {
                qVarF.b().I(this.f35153b.f35155e, qVarF.S(), bool.booleanValue(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35154c != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35153b = (a) dVar.c();
        J<PhotoNewImageResponse> j10 = new J<>(this);
        this.f35154c = j10;
        j10.m(dVar.e());
        this.f35154c.n(dVar.f());
        this.f35154c.j(dVar.b());
        this.f35154c.l(dVar.d());
    }
}
